package com.practice.carpooling.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VehicleResponse {
    private Long id;
    private Long driverUserId;
    private String driverName;
    private String licensePlate;
    private Integer seatCapacity;
    private Integer currentPosition;
}
