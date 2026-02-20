package com.example.carsdetails.Service;

import com.example.carsdetails.Repository.VehicleRepository;
import com.example.carsdetails.Model.vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VehicleService {


    @Autowired
    VehicleRepository vehicleRepository;


    public List<vehicle> getAll() {

        return vehicleRepository.findAll();
    }

    public vehicle addVehicle(vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public vehicle updateVehicle(vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public String deleteVehicle(int id) {
        vehicle data=vehicleRepository.findById(id).orElse(null);
        if(data==null)
        {
            return "Vehicle id not found";
        }
        else
        {
            vehicleRepository.deleteById(id);
            return "Vehicle deleted";
        }
    }

    public vehicle getById(int id) {
        vehicle data=vehicleRepository.findById(id).orElse(null);
        if(data==null)
        {
            return new vehicle(-1,null,-1,null);
        }
        else
        {
            return data;
        }

    }
}
