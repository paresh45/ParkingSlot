package com.smruti.strategy;

import com.smruti.model.VehicleType;

public class Bike  implements AmountClaculationStrategy {
    @Override
    public int calculate() {
        return 5;
    }
}
