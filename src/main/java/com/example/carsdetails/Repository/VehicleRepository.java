package com.example.carsdetails.Repository;

import com.example.carsdetails.Model.vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<vehicle,Integer> {

}
