package com.fif.datalayer.service.vehicle;

import com.fif.datalayer.dto.vehicle.CreateVehicleRequest;
import com.fif.datalayer.dto.vehicle.VehicleResponse;

public interface VehicleService {

    public VehicleResponse createVehicle(CreateVehicleRequest request);

    public VehicleResponse findVehicleById (Long Id);

}
