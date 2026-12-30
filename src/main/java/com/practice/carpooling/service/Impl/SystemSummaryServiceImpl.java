package com.practice.carpooling.service.Impl;

import com.practice.carpooling.config.CarpoolingProperties;
import com.practice.carpooling.dto.response.BookingResponse;
import com.practice.carpooling.dto.response.SystemSummaryResponse;
import com.practice.carpooling.dto.response.VehicleSummaryResponse;
import com.practice.carpooling.model.Booking;
import com.practice.carpooling.model.BookingStatus;
import com.practice.carpooling.model.Vehicle;
import com.practice.carpooling.repositories.BookingRepo;
import com.practice.carpooling.repositories.VehicleRepo;
import com.practice.carpooling.service.SystemSummaryService;
import lombok.RequiredArgsConstructor;

import java.util.Comparator;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SystemSummaryServiceImpl implements SystemSummaryService {
    private final VehicleRepo vehicleRepo;
    private final BookingRepo bookingRepo;
    private final CarpoolingProperties properties;

    @Override
    public SystemSummaryResponse getSystemSummary() {

        return SystemSummaryResponse.builder()
                .routeLength(properties.getRouteLength())
                .vehicles(
                    vehicleRepo.findAll().stream()
                    .map(this::mapVehicleToVehicleSummaryResponse)
                    .toList()
                )
                .activeBookings(
                    bookingRepo.findAll().stream()
                    .filter(b -> b.getStatus() == BookingStatus.ASSIGNED || b.getStatus() == BookingStatus.WAITLISTED)
                    .sorted(Comparator.comparingLong(b -> b.getRequestOrder()))
                    .map(this::mapBookingToBookingResponse)
                    .toList()
                )
                .build();
    }

    private VehicleSummaryResponse mapVehicleToVehicleSummaryResponse(Vehicle v){
        return VehicleSummaryResponse.builder()
                .vehicleId(v.getId())
                .driverUserId(v.getDriverUserId())
                .licensePlate(v.getLicensePlate())
                .currentPosition(v.getCurrentPosition())
                .seatCapacity(v.getSeatCapacity())
                .segmentOccupancy(v.getSegmentOccupancy().clone())
                .build();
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
