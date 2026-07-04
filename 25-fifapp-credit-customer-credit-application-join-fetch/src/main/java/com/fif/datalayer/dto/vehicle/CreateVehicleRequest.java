package com.fif.datalayer.dto.vehicle;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateVehicleRequest {

    private String plateNumber;
    private String brand;
    private String model;
    private Integer manufacturingYear;

}
