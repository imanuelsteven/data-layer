package com.fif.datalayer.common.Exception;

import org.springframework.stereotype.Component;

import com.fif.datalayer.dto.customer.CustomerResponse;
import com.fif.datalayer.dto.vehicle.VehicleResponse;
import com.fif.datalayer.entity.Customer;
import com.fif.datalayer.entity.Vehicle;

@Component
public class Utils {

    public CustomerResponse toResponseCustomer(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .build();

    }

    public VehicleResponse toResponseVehicle(Vehicle vehicle) {
        return VehicleResponse.builder()
                .id(vehicle.getId())
                .plateNumber(vehicle.getPlateNumber())
                .brand(vehicle.getBrand())
                .model(vehicle.getModel())
                .manufacturingYear(vehicle.getManufacturingYear())
                .createdAt(vehicle.getCreatedAt())
                .build();
    }

}
