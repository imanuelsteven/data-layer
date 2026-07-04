package com.fif.datalayer.common.Exception;

public class VehicleNotFoundException extends RuntimeException {

    public VehicleNotFoundException(Long id) {
        super("Customer not found with id : " + id);
    }

    public VehicleNotFoundException(String message) {
        super(message);
    }

}
