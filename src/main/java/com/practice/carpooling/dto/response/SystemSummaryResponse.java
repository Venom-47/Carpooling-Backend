package com.practice.carpooling.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SystemSummaryResponse {
    private Integer routeLength;
    private List<VehicleSummaryResponse> vehicles;
    private List<BookingResponse> activeBookings;
}
