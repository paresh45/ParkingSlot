package com.smruti.service;

import com.smruti.DTOs.TicketDto;
import com.smruti.Factory.SpotAssignMentFactory;
import com.smruti.Repository.GateRepository;
import com.smruti.Repository.TicketRepository;
import com.smruti.Repository.VehicleRepository;
import com.smruti.model.*;
import com.smruti.strategy.SpotBookingStrategy;

import java.util.Date;
import java.util.Optional;
import java.util.Random;

public class TicketService {
    //check gate is there or not
    //if gate is not present return exception
    // check vehicle is present in our data base if it is not present then save it
    // assign parkingslot
    //return ticket
    GateRepository gateRepository;
    VehicleRepository vehicleRepository;
    TicketRepository ticketRepository;
    public TicketService(GateRepository gateRepository,
                         VehicleRepository vehicleRepository,
                         TicketRepository ticketRepository) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.ticketRepository = ticketRepository;
    }

    public Ticket generateTicket(TicketDto ticketDto){
        Optional<Gate> findGate = gateRepository.getGate(ticketDto.getGateNumber());
        if(findGate.isEmpty()){
            throw new NullPointerException("Gate not found");
        }
        Gate gate = findGate.get();
        Optional<Vehicle> findVehicle  = vehicleRepository.findVehicle(ticketDto.getVehicleNumber());
        Vehicle vehicle = Vehicle.builder().VehicleNumber(ticketDto.getVehicleNumber()).build();
        if(findVehicle.isEmpty()){
            vehicleRepository.saveVehicle(vehicle);
        }
        if(findVehicle.isPresent()){
            vehicle = findVehicle.get();
        }
        SpotBookingStrategy spotBookingStrategy = SpotAssignMentFactory.getStrategy("Random");
        ParkingSlot parkingSlot = null;
        if (spotBookingStrategy != null) {
            parkingSlot = spotBookingStrategy.applyStrategy();
        }
        Ticket ticket = Ticket.builder().TicketNumber("11111")
                .EntryTime(new Date())
                .Vehicle(vehicle)
                .gate(gate)
                .parkingSlot(parkingSlot)
                .ticketStatus(TicketStatus.OPEN)
                .build();
        ticketRepository.saveTicket(ticket);
        return ticket;
    }
}
