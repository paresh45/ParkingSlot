package com.smruti.model;

import java.util.List;

public class ParkingLots extends BaseModel{
    String Name;
    List<ParkingFloors> listOfFLoors;
    List<Gate> listOfGates;
    List<VehicleType> listofSupportedVehicles;
    ParkingLotsStatus Status;

    public List<Gate> getListOfGates() {
        return listOfGates;
    }

    public void setListOfGates(List<Gate> listOfGates) {
        this.listOfGates = listOfGates;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public List<ParkingFloors> getListOfFLoors() {
        return listOfFLoors;
    }

    public void setListOfFLoors(List<ParkingFloors> listOfFLoors) {
        this.listOfFLoors = listOfFLoors;
    }
    public List<VehicleType> getListofSupportedVehicles() {
        return listofSupportedVehicles;
    }

    public void setListofSupportedVehicles(List<VehicleType> listofSupportedVehicles) {
        this.listofSupportedVehicles = listofSupportedVehicles;
    }

    public ParkingLotsStatus getStatus() {
        return Status;
    }

    public void setStatus(ParkingLotsStatus status) {
        Status = status;
    }
}
