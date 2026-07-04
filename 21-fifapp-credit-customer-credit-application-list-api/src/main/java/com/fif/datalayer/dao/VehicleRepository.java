package com.fif.datalayer.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fif.datalayer.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

}
