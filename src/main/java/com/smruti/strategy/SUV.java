package com.smruti.strategy;

import com.smruti.model.VehicleType;

public class SUV implements  AmountClaculationStrategy {
    @Override
    public int calculate() {
        return 10;
    }
}
