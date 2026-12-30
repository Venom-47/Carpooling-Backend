package com.practice.carpooling.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class RideActionResponse {
    private BookingResponse booking;
    private List<BookingResponse> dispatchedFromWaitlist;
}
