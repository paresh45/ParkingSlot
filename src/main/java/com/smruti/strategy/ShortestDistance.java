package com.smruti.strategy;

import com.smruti.model.ParkingSlot;
import com.smruti.model.ParkingSlotStatus;
import com.smruti.model.VehicleType;

public class ShortestDistance implements  SpotBookingStrategy {
    @Override
    public ParkingSlot applyStrategy() {
        return ParkingSlot.builder()
                .ParkingSpotName("Shortest Spot")
                .vehicle(VehicleType.SEDAN)
                .slotStatus(ParkingSlotStatus.AVAILABLE).build();
    }
}
