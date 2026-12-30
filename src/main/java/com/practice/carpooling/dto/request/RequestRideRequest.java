package com.practice.carpooling.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RequestRideRequest {
    @NotNull
    private Long riderUserId;

    @NotNull
    @Min(value = 0)
    private Integer pickupPosition;
    
    @NotNull
    @Min(value = 1)
    private Integer dropPosition;

    @NotNull
    @Min(value = 1)
    private Integer seatsNeeded;
}
