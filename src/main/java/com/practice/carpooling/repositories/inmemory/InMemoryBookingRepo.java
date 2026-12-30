package com.practice.carpooling.repositories.inmemory;

import com.practice.carpooling.model.Booking;
import com.practice.carpooling.model.BookingStatus;
import com.practice.carpooling.repositories.BookingRepo;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryBookingRepo implements BookingRepo {
    private final ConcurrentHashMap<Long, Booking> bookings = new ConcurrentHashMap<>();

    private final AtomicLong bid = new AtomicLong(0);

    @Override
    public Booking save(Booking booking) {
        
        if(booking.getId() == null) booking.setId(bid.incrementAndGet());

        bookings.put(booking.getId(), copy(booking));

        return booking;
    }

    @Override
    public Optional<Booking> findById(Long id) {
        
        Booking booking = bookings.get(id);

        if(booking != null) booking = copy(booking);

        return Optional.ofNullable(booking);
    }

    @Override
    public List<Booking> findAll() {
        
        return bookings.values().stream()
                .map(this::copy)
                .sorted(Comparator.comparingLong(b -> b.getRequestOrder()))
                .toList();
    }

    @Override
    public List<Booking> findByStatusOrderByRequestOrderAsc(BookingStatus status) {
        
        return bookings.values().stream()
                .filter(b -> b.getStatus() == status)
                .map(this::copy)
                .sorted(Comparator.comparingLong(b -> b.getRequestOrder()))
                .toList();
    }

    private Booking copy(Booking b){
        return Booking.builder()
                .id(b.getId())
                .riderUserId(b.getRiderUserId())
                .pickupPosition(b.getPickupPosition())
                .dropPosition(b.getDropPosition())
                .seatsNeeded(b.getSeatsNeeded())
                .status(b.getStatus())
                .assignedVehicleId(b.getAssignedVehicleId())
                .requestOrder(b.getRequestOrder())
                .build();
    }
}
