package com.oopproject.taxiservice.repository;

import com.oopproject.taxiservice.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    // This allows you to manage Vehicle services as per project objectives
}
