package com.smruti.Factory;

import com.smruti.model.Vehicle;
import com.smruti.strategy.ReandomStrategy;
import com.smruti.strategy.ShortestDistance;
import com.smruti.strategy.SpotBookingStrategy;

import java.util.Optional;

public class SpotAssignMentFactory {

    public static SpotBookingStrategy getStrategy(String strategy) {
        if (strategy.equals("Random")) {
            return new ReandomStrategy();
        }else if (strategy.equals("Shortest")) {
            return new ShortestDistance();
        }
        return null;
    }

}