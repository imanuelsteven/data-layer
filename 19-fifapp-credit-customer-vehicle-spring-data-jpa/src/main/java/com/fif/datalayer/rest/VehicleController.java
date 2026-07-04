package com.fif.datalayer.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.dto.vehicle.CreateVehicleRequest;
import com.fif.datalayer.dto.vehicle.VehicleResponse;
import com.fif.datalayer.service.vehicle.VehicleService;

import lombok.RequiredArgsConstructor;

@RequestMapping("/api/vehicles")
@RestController
@RequiredArgsConstructor

public class VehicleController {

    private final VehicleService vehicleService;

    @GetMapping("/{id}")
    public VehicleResponse findVehicleById(@PathVariable Long id) {
        return vehicleService.findVehicleById(id);
    }

    @PostMapping
    public VehicleResponse createVehicle(@RequestBody CreateVehicleRequest request) {
        return vehicleService.createVehicle(request);

    }

}
