package com.example.carsdetails.Controller;

import com.example.carsdetails.Service.VehicleService;
import com.example.carsdetails.Model.vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VehicleController {

    @Autowired
    VehicleService vehicleService;


    @GetMapping("/getall")
        public List<vehicle> getAll(){

        return vehicleService.getAll();

        }

        @GetMapping("/getbyid/{id}")
        public vehicle getById(@PathVariable("id") int id){
        return vehicleService.getById(id);
        }

        @PostMapping("/addvehicle")
    public String addVehicle(@RequestBody vehicle vehicle){
        vehicleService.addVehicle(vehicle);
        return "vehicle added";
        }

        @PutMapping("/updatevehicle")
     public String updateVehicle(@RequestBody vehicle vehicle){
          vehicleService.updateVehicle(vehicle);
         return "vehicle updated";
     }

     @DeleteMapping("/deletevehicle/{id}")
    public String deleteVehicle(@PathVariable int id){
        return vehicleService.deleteVehicle(id);
     }



}
