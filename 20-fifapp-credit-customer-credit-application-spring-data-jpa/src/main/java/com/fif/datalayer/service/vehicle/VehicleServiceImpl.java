package com.fif.datalayer.service.vehicle;

import org.springframework.stereotype.Service;

import com.fif.datalayer.common.Exception.Utils;
import com.fif.datalayer.common.Exception.VehicleNotFoundException;
import com.fif.datalayer.dao.VehicleRepository;
import com.fif.datalayer.dto.vehicle.CreateVehicleRequest;
import com.fif.datalayer.dto.vehicle.VehicleResponse;
import com.fif.datalayer.entity.Vehicle;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final Utils utils;

    @Transactional
    public VehicleResponse createVehicle(CreateVehicleRequest request) {
        Vehicle savedvehicle = Vehicle.builder()
                .plateNumber(request.getPlateNumber())
                .brand(request.getBrand())
                .model(request.getModel())
                .manufacturingYear(request.getManufacturingYear())
                .build();
        vehicleRepository.save(savedvehicle);
        return utils.toResponseVehicle(savedvehicle);
    }

    public VehicleResponse findVehicleById(Long Id) {
        Vehicle vehicleFound = vehicleRepository.findById(Id).orElseThrow(() -> new VehicleNotFoundException(Id));
        return utils.toResponseVehicle(vehicleFound);
    }

}
