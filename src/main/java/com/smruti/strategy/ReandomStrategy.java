package com.smruti.strategy;

import com.smruti.model.ParkingSlot;
import com.smruti.model.ParkingSlotStatus;
import com.smruti.model.VehicleType;

public class ReandomStrategy implements SpotBookingStrategy {

    @Override
    public ParkingSlot applyStrategy() {
        return ParkingSlot.builder()
                        .ParkingSpotName("Random Spot")
                                .vehicle(VehicleType.HATCHPACK)
                                        .slotStatus(ParkingSlotStatus.AVAILABLE).build();
    }
}
