package com.smruti.model;

import lombok.Builder;

@Builder
public class ParkingSlot extends BaseModel {
     private String ParkingSpotName;
     private ParkingSlotStatus slotStatus;
     private VehicleType vehicle;

    public String getParkingSpotName() {
        return ParkingSpotName;
    }

    public void setParkingSpotName(String parkingSpotName) {
        ParkingSpotName = parkingSpotName;
    }

    public ParkingSlotStatus getSlotStatus() {
        return slotStatus;
    }

    public void setSlotStatus(ParkingSlotStatus slotStatus) {
        this.slotStatus = slotStatus;
    }

    public VehicleType getVehicle() {
        return vehicle;
    }

    public void setVehicle(VehicleType vehicle) {
        this.vehicle = vehicle;
    }
}
