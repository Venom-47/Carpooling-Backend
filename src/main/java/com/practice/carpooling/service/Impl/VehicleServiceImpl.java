package com.practice.carpooling.service.Impl;

import com.practice.carpooling.config.CarpoolingProperties;
import com.practice.carpooling.dto.request.RegisterVehicleRequest;
import com.practice.carpooling.dto.response.VehicleResponse;
import com.practice.carpooling.exception.BadRequestException;
import com.practice.carpooling.exception.ConflictException;
import com.practice.carpooling.exception.ResourceNotFoundException;
import com.practice.carpooling.model.User;
import com.practice.carpooling.model.Vehicle;
import com.practice.carpooling.repositories.UserRepo;
import com.practice.carpooling.repositories.VehicleRepo;
import com.practice.carpooling.service.VehicleService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    
    
    
    private final VehicleRepo vehicleRepo;
    private final UserRepo userRepo;
    private final CarpoolingProperties properties;

    @Override
    public VehicleResponse registerVehicle(RegisterVehicleRequest request){
        
        Long driverId = request.getDriverUserId();

        User user = userRepo.findById(driverId).orElseThrow(() -> new ResourceNotFoundException("no user exists with driver id"));

        if(user.getAge() <= 18) throw new BadRequestException("Driver age must be greater than 18");

        String licensePlate = request.getLicensePlate().strip().toUpperCase();

        if(vehicleRepo.existsByLicensePlate(licensePlate)) throw new ConflictException("vehicle is already registered with this license plate");

        Vehicle vehicle = Vehicle.builder()
                        .driverUserId(driverId)
                        .licensePlate(licensePlate)
                        .seatCapacity(request.getSeatCapacity())
                        .currentPosition(0)
                        .segmentOccupancy(new int[properties.getRouteLength()])
                        .build();

        Vehicle savedVehicle = vehicleRepo.save(vehicle);

        return mapVehicleToVehicleResponse(savedVehicle);
    }

    @Override
    public VehicleResponse getVehicleById(Long id) {
        
        Vehicle vehicle = vehicleRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("no vehicle find with id: " + id));
        
        return mapVehicleToVehicleResponse(vehicle);
    }

    @Override
    public List<VehicleResponse> getAllVehicles() {
        
        return vehicleRepo.findAll().stream()
                .map(this::mapVehicleToVehicleResponse)
                .toList();
    }

    private VehicleResponse mapVehicleToVehicleResponse(Vehicle vehicle){
        return VehicleResponse.builder()
                .id(vehicle.getId())
                .driverUserId(vehicle.getDriverUserId())
                .driverName(userRepo.findById(vehicle.getDriverUserId()).map(u -> u.getName()).orElse(null))
                .licensePlate(vehicle.getLicensePlate())
                .seatCapacity(vehicle.getSeatCapacity())
                .currentPosition(vehicle.getCurrentPosition())
                .build();
    }
    
}
