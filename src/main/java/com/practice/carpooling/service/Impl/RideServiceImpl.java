package com.practice.carpooling.service.Impl;

import com.practice.carpooling.config.CarpoolingProperties;
import com.practice.carpooling.dto.request.RequestRideRequest;
import com.practice.carpooling.dto.response.BookingResponse;
import com.practice.carpooling.dto.response.RideActionResponse;
import com.practice.carpooling.exception.BadRequestException;
import com.practice.carpooling.exception.ResourceNotFoundException;
import com.practice.carpooling.model.Booking;
import com.practice.carpooling.model.BookingStatus;
import com.practice.carpooling.model.Vehicle;
import com.practice.carpooling.repositories.BookingRepo;
import com.practice.carpooling.repositories.UserRepo;
import com.practice.carpooling.repositories.VehicleRepo;
import com.practice.carpooling.service.RideService;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RideServiceImpl implements RideService {
    private final BookingRepo bookingRepo;
    private final VehicleRepo vehicleRepo;
    private final UserRepo userRepo;
    private final CarpoolingProperties properties;

    AtomicLong reqOrder = new AtomicLong(0);
   
    private final Object dispatchLock = new Object();
   

    @Override
    public BookingResponse requestRide(RequestRideRequest request) {
        
        userRepo.findById(request.getRiderUserId()).orElseThrow(() -> new ResourceNotFoundException("No user exists with id: " + request.getRiderUserId()));

        if(request.getPickupPosition() >= request.getDropPosition()) throw new BadRequestException("Pickup position cannot be greater than or equal to drop position");

        if(request.getDropPosition() > properties.getRouteLength()) throw new BadRequestException("Drop location cannot be greater than " + properties.getRouteLength());

        if(vehicleRepo.findAll().isEmpty() ||  request.getSeatsNeeded() > 6) throw new BadRequestException("Required Seats cannot be greater than 6.");
        
        synchronized(dispatchLock){

            Vehicle bestAvailableVehilce = findBestVehicle(request.getPickupPosition(), request.getDropPosition(), request.getSeatsNeeded()).orElse(null);

            Booking booking = Booking.builder()
                                .requestOrder(reqOrder.incrementAndGet())
                                .riderUserId(request.getRiderUserId())
                                .assignedVehicleId(null)
                                .pickupPosition(request.getPickupPosition())
                                .dropPosition(request.getDropPosition())
                                .seatsNeeded(request.getSeatsNeeded())
                                .status(BookingStatus.WAITLISTED)
                                .build();

            if(bestAvailableVehilce != null){
                booking.setAssignedVehicleId(bestAvailableVehilce.getId());
                reserveSeats(bestAvailableVehilce, booking.getPickupPosition(), booking.getDropPosition(), booking.getSeatsNeeded());
                vehicleRepo.save(bestAvailableVehilce);
                booking.setStatus(BookingStatus.ASSIGNED);
            }

            Booking b = bookingRepo.save(booking);

            return mapBookingToBookingResponse(b);
        }
    }

    
    @Override
    public BookingResponse getBookingById(Long id) {
        
        if(id == null || id < 1) throw new BadRequestException("Booking should be positive");
        
        Booking booking =  bookingRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("No booking exists with id: " + id));
        
        return mapBookingToBookingResponse(booking);
    }
    
    @Override
    public List<BookingResponse> getAllBookings() {
        
        return bookingRepo.findAll().stream()
        .map(this::mapBookingToBookingResponse)
        .toList();
    }

    @Override
    public RideActionResponse completeRide(Long bookingId) {
        
        synchronized(dispatchLock){
        
            Booking b = bookingRepo.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("No booking exists with id: " + bookingId));

            if(b.getStatus() != BookingStatus.ASSIGNED) throw new BadRequestException("Ride cannot be completed request status is: " + b.getStatus());

            Vehicle v = vehicleRepo.findById(b.getAssignedVehicleId()).orElseThrow(() -> new ResourceNotFoundException("No vehicle found"));
    
            v.setCurrentPosition(Math.max(v.getCurrentPosition(), b.getDropPosition()));
    
            for(int i = b.getPickupPosition(); i < b.getDropPosition(); i++){
                v.getSegmentOccupancy()[i] -= b.getSeatsNeeded();
            }
    
            vehicleRepo.save(v);
    
            b.setStatus(BookingStatus.COMPLETED);

            bookingRepo.save(b);
    
            List<Booking> assignedBookings = new ArrayList<>();
    
            isVehicleAvailableForBooking(assignedBookings);
    
            return RideActionResponse.builder()
                    .booking(mapBookingToBookingResponse(b))
                    .dispatchedFromWaitlist(
                        assignedBookings.stream()
                        .map(this::mapBookingToBookingResponse)
                        .toList()
                    )
                    .build();
        }
    }

    private void isVehicleAvailableForBooking(List<Booking> assignedBookings){

        List<Booking> bookings = bookingRepo.findAll().stream()
                                .filter(b -> b.getStatus() == BookingStatus.WAITLISTED)
                                .sorted(Comparator.comparingLong(b -> b.getRequestOrder()))
                                .toList();
        
        for(Booking booking: bookings){

            Vehicle bestAvailableVehilce = findBestVehicle(booking.getPickupPosition(), booking.getDropPosition(), booking.getSeatsNeeded()).orElse(null);

            if(bestAvailableVehilce != null){
                booking.setAssignedVehicleId(bestAvailableVehilce.getId());
                reserveSeats(bestAvailableVehilce, booking.getPickupPosition(), booking.getDropPosition(), booking.getSeatsNeeded());
                vehicleRepo.save(bestAvailableVehilce);
                booking.setStatus(BookingStatus.ASSIGNED);

                bookingRepo.save(booking);
                assignedBookings.add(booking);
            }
        }
    }

    @Override
    public RideActionResponse cancelRide(Long bookingId) {
        
        synchronized(dispatchLock){
            
            Booking b = bookingRepo.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("No booking exists with id: " + bookingId));
    
            if(b.getStatus() == BookingStatus.COMPLETED){
                throw new BadRequestException("Ride already completed");
            }
    
            if(b.getStatus() == BookingStatus.CANCELLED){
                throw new BadRequestException("Ride already cancelled");
            }
    
            if(b.getStatus() == BookingStatus.WAITLISTED){
                b.setStatus(BookingStatus.CANCELLED);
                bookingRepo.save(b);
    
                return RideActionResponse.builder()
                        .booking(mapBookingToBookingResponse(b))
                        .dispatchedFromWaitlist(new ArrayList<>())
                        .build();
            }
            
            Vehicle v = vehicleRepo.findById(b.getAssignedVehicleId()).orElseThrow(() -> new ResourceNotFoundException("No vehicle found"));
    
            for(int i = b.getPickupPosition(); i < b.getDropPosition(); i++){
                v.getSegmentOccupancy()[i] -= b.getSeatsNeeded();
            }
    
            vehicleRepo.save(v);
    
            b.setStatus(BookingStatus.CANCELLED);

            bookingRepo.save(b);
    
            List<Booking> assignedBookings = new ArrayList<>();
    
            isVehicleAvailableForBooking(assignedBookings);
    
            return RideActionResponse.builder()
                    .booking(mapBookingToBookingResponse(b))
                    .dispatchedFromWaitlist(
                        assignedBookings.stream()
                        .map(this::mapBookingToBookingResponse)
                        .toList()
                    )
                    .build();
        }
    }
    
    private Optional<Vehicle> findBestVehicle(int pickup, int drop, int seatsNeeded){
    
        return vehicleRepo.findAll().stream()
                .filter(v -> v.getCurrentPosition() <= pickup)
                .filter(v -> hasCapacity(v, pickup, drop, seatsNeeded))
                .max(Comparator.comparingInt(v -> v.getCurrentPosition()));
    }

    private void reserveSeats(Vehicle v, int pickup, int drop, int seatsNeeded){

        int[] cap = v.getSegmentOccupancy();

        for(int i = pickup; i < drop; i++){
            cap[i] += seatsNeeded;
        }
    }
            
    private boolean hasCapacity(Vehicle v, int pickup, int drop, int seatsNeeded){
        
        int[] cap = v.getSegmentOccupancy();

        for(int i = pickup; i < drop; i++){
            if(cap[i] + seatsNeeded > v.getSeatCapacity()) return false;
        }

        return true;
    }
    
    private BookingResponse mapBookingToBookingResponse(Booking b){
        
        return BookingResponse.builder()
        .id(b.getId())
        .riderUserId(b.getRiderUserId())
        .pickupPosition(b.getPickupPosition())
        .dropPosition(b.getDropPosition())
        .seatsNeeded(b.getSeatsNeeded())
        .status(b.getStatus())
        .assignedVehicleId(b.getAssignedVehicleId())
        .build();
    }
    
}
