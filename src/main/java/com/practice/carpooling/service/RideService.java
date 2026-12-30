package com.practice.carpooling.service;

import com.practice.carpooling.dto.request.RequestRideRequest;
import com.practice.carpooling.dto.response.BookingResponse;
import com.practice.carpooling.dto.response.RideActionResponse;

import java.util.List;

public interface RideService {
    BookingResponse requestRide(RequestRideRequest request);
    BookingResponse getBookingById(Long id);
    List<BookingResponse> getAllBookings();
    RideActionResponse completeRide(Long bookingId);
    RideActionResponse cancelRide(Long bookingId);
}
