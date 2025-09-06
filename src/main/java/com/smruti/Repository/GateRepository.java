package com.smruti.Repository;

import com.smruti.model.Gate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GateRepository {
    HashMap<String, Gate> gates = new HashMap<>();

    public HashMap<String, Gate> SaveGate(Gate gate) {
        if (gates.containsKey(gate.getGateNumber())) {
            throw new RuntimeException("Gate already exists");
        } else {
            gates.put(gate.getGateNumber(), gate);
            return gates;
        }
    }
    public Optional<Gate> getGate(String gateNumber) {
        if(gates.containsKey(gateNumber)){
            return Optional.of(gates.get(gateNumber));
        }
        return Optional.empty();
    }
}
