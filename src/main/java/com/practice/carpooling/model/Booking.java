package com.practice.carpooling.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {
    private Long id;
    private Long riderUserId;
    private int pickupPosition;
    private int dropPosition;
    private int seatsNeeded;
    private BookingStatus status;
    private Long assignedVehicleId;
    private long requestOrder;
}
