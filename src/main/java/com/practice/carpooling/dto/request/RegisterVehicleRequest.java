package com.practice.carpooling.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterVehicleRequest {
    @NotNull(message = "driver id cannot be null")
    private Long driverUserId;

    @NotBlank
    @Size(min = 5, max = 8, message = "Invalid license plate")
    @Pattern(regexp = "^[A-Z]{2}[-]{1}[0-9]{5}$", message = "Invalid license plate")
    private String licensePlate;

    @NotNull(message = "seat capacity cannot be null")
    @Min(value = 2, message = "seatcap should be between 2 and 6")
    @Max(value = 6, message = "seatcap should be between 2 and 6")
    private Integer seatCapacity;
}
