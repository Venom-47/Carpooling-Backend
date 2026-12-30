package com.practice.carpooling.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterUserRequest {
    @NotBlank(message = "name cannot be blank")
    private String name;

    @NotBlank(message = "phone should not be empty")
    @Size(min = 10,max = 10,message = "phone should be of 10 digits")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Invalid number"
    )
    private String phone;

    @NotNull(message = "age is required")
    @Min(value = 1, message = "age must be positive")
    @Max(value = 120, message = "Invalid age")
    private Integer age;
}
