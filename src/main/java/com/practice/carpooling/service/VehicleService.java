package com.practice.carpooling.service;

import com.practice.carpooling.dto.request.RegisterVehicleRequest;
import com.practice.carpooling.dto.response.VehicleResponse;

import java.util.List;

public interface VehicleService {
    VehicleResponse registerVehicle(RegisterVehicleRequest request);
    VehicleResponse getVehicleById(Long id);
    List<VehicleResponse> getAllVehicles();
}
