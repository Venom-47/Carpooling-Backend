package com.practice.carpooling.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VehicleSummaryResponse {
    private Long vehicleId;
    private Long driverUserId;
    private String licensePlate;
    private Integer seatCapacity;
    private Integer currentPosition;
    private int[] segmentOccupancy;
}
