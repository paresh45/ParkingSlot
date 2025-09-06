package com.smruti.Repository;

import com.smruti.model.Gate;
import com.smruti.model.Vehicle;

import java.util.HashMap;
import java.util.Optional;

public class VehicleRepository {
    HashMap<String, Vehicle> vehicleHashMap = new HashMap<String, Vehicle>();

    public HashMap<String,Vehicle> saveVehicle(Vehicle vehicle) {
        if(!vehicleHashMap.containsKey(vehicle.getVehicleNumber())){
            vehicleHashMap.put(vehicle.getVehicleNumber(),vehicle);
        }
        return vehicleHashMap;
    }
    public Optional<Vehicle> findVehicle(String vehicleNumber) {
        if (vehicleHashMap.containsKey(vehicleNumber)) {
            return Optional.of(vehicleHashMap.get(vehicleNumber));
        }
        return Optional.empty();
    }
}
