package com.practice.carpooling.repositories;

import com.practice.carpooling.model.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleRepo {
    Vehicle save(Vehicle vehicle);
    Optional<Vehicle> findById(Long id);
    List<Vehicle> findAll();
    boolean existsByLicensePlate(String licensePlate);
}
