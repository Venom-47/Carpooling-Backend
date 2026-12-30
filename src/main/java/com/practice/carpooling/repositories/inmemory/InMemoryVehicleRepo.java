package com.practice.carpooling.repositories.inmemory;

import com.practice.carpooling.model.Vehicle;
import com.practice.carpooling.repositories.VehicleRepo;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryVehicleRepo implements VehicleRepo {
    private final Map<Long,Vehicle> vehicles = new ConcurrentHashMap<>();
    private final Set<String> licensePlates = ConcurrentHashMap.newKeySet();

    private final AtomicLong vid = new AtomicLong(0);

    @Override
    public Optional<Vehicle> findById(Long id) {
        
        Vehicle vehicle = vehicles.get(id);
        
        if(vehicle != null) vehicle = copy(vehicle);

        return Optional.ofNullable(vehicle);
    }

    @Override
    public List<Vehicle> findAll() {
        return vehicles.values().stream().map(this::copy).toList();
    }

    @Override
    public Vehicle save(Vehicle vehicle) {

        if(vehicle.getId() == null){
            vehicle.setId(vid.incrementAndGet());
        }

        vehicles.put(vehicle.getId(), copy(vehicle));
        licensePlates.add(vehicle.getLicensePlate());

        return vehicle;
    }

    @Override
    public boolean existsByLicensePlate(String licensePlate) {
        return licensePlates.contains(licensePlate);
    }

    private Vehicle copy(Vehicle v){

        return Vehicle.builder()
                .id(v.getId())
                .driverUserId(v.getDriverUserId())
                .licensePlate(v.getLicensePlate())
                .seatCapacity(v.getSeatCapacity())
                .segmentOccupancy(v.getSegmentOccupancy().clone())
                .currentPosition(v.getCurrentPosition())
                .build();
    }
}
