package com.smruti.model;

import lombok.Builder;

@Builder
public class Gate extends BaseModel {
    private String GateNumber;
    private Operator operator;
    private GateType gateType;

    public String getGateNumber() {
        return GateNumber;
    }

    public void setGateNumber(String gateNumber) {
        GateNumber = gateNumber;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public GateType getGateType() {
        return gateType;
    }

    public void setGateType(GateType gateType) {
        this.gateType = gateType;
    }
}
