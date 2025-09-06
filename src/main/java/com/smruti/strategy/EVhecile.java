package com.smruti.strategy;

import com.smruti.model.VehicleType;

public class EVhecile implements  AmountClaculationStrategy {
    @Override
    public int calculate() {
        return 20;
    }
}
