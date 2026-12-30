package com.practice.carpooling.repositories;

import com.practice.carpooling.model.Booking;
import com.practice.carpooling.model.BookingStatus;

import java.util.List;
import java.util.Optional;

public interface BookingRepo {
    Booking save(Booking booking);
    Optional<Booking> findById(Long id);
    List<Booking> findAll();
    List<Booking> findByStatusOrderByRequestOrderAsc(BookingStatus status);
}
