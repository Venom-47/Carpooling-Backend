package com.practice.carpooling.dto.response;

import com.practice.carpooling.model.BookingStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingResponse {
    private Long id;
    private Long riderUserId;
    private Integer pickupPosition;
    private Integer dropPosition;
    private Integer seatsNeeded;
    private BookingStatus status;
    private Long assignedVehicleId;

}
