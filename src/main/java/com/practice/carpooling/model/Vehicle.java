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
public class Vehicle {
    private Long id;
    private Long driverUserId;
    private String licensePlate;
    private int seatCapacity;
    private int currentPosition;
    private int[] segmentOccupancy;
}
