package com.smruti.DTOs;

import java.util.Date;

public class TicketDto {
    private String VehicleNumber;
    private String GateNumber;
    private String VehicleType;
    private String userName;
    private String SpootAsiignStrategyType;

    public String getVehicleNumber() {
        return VehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        VehicleNumber = vehicleNumber;
    }

    public String getGateNumber() {
        return GateNumber;
    }

    public void setGateNumber(String gateNumber) {
        GateNumber = gateNumber;
    }

    public String getVehicleType() {
        return VehicleType;
    }

    public void setVehicleType(String vehicleType) {
        VehicleType = vehicleType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getSpootAsiignStrategyType() {
        return SpootAsiignStrategyType;
    }

    public void setSpootAsiignStrategyType(String spootAsiignStrategyType) {
        SpootAsiignStrategyType = spootAsiignStrategyType;
    }
}
