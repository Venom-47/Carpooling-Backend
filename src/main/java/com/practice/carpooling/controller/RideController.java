package com.practice.carpooling.controller;

import com.practice.carpooling.dto.request.RequestRideRequest;
import com.practice.carpooling.dto.response.BookingResponse;
import com.practice.carpooling.dto.response.RideActionResponse;
import com.practice.carpooling.service.RideService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rides")
@RequiredArgsConstructor
public class RideController {
    private final RideService rideService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse requestRide(@Valid @RequestBody RequestRideRequest request){
        return rideService.requestRide(request);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BookingResponse getBookingById(@PathVariable Long id){
        return rideService.getBookingById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BookingResponse> getAllBookings(){
        return rideService.getAllBookings();
    }

    @PostMapping("/{id}/complete")
    @ResponseStatus(HttpStatus.OK)
    public RideActionResponse completeRide(@PathVariable Long id) {
        return rideService.completeRide(id);
    }

    @PostMapping("/{id}/cancel")
    @ResponseStatus(HttpStatus.OK)
    public RideActionResponse cancelRide(@PathVariable Long id) {
        return rideService.cancelRide(id);
    }
}
