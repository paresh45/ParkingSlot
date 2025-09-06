package com.smruti.strategy;

import com.smruti.model.VehicleType;

public class VhecileFactory {
    public static AmountClaculationStrategy getCalculator(VehicleType vehicleType){
        AmountClaculationStrategy strategy = null;
        switch (vehicleType){
            case SUV ->  strategy = new SUV();
            case EV -> strategy = new EVhecile();
            case SEDAN -> strategy = new Bike();
        }
        return strategy;
    }
}
