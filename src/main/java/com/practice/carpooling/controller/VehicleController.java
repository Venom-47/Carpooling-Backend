package com.practice.carpooling.controller;

import com.practice.carpooling.dto.request.RegisterVehicleRequest;
import com.practice.carpooling.dto.response.VehicleResponse;
import com.practice.carpooling.service.VehicleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleResponse registerVehicle(@Valid @RequestBody RegisterVehicleRequest request){

        return service.registerVehicle(request);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)    
    public VehicleResponse getVehicleById(@PathVariable Long id){

        return service.getVehicleById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<VehicleResponse> getAllVehicles(){

        return service.getAllVehicles();
    }
}
