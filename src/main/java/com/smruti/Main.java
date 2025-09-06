package com.smruti;

import com.smruti.DTOs.PaymentType;
import com.smruti.DTOs.RequestBillDTO;
import com.smruti.DTOs.TicketDto;
import com.smruti.Repository.GateRepository;
import com.smruti.Repository.TicketRepository;
import com.smruti.Repository.VehicleRepository;
import com.smruti.controller.TicketController;
import com.smruti.model.*;
import com.smruti.service.BillService;
import com.smruti.service.TicketService;
import com.smruti.strategy.ParkingSpotAssignStrategyType;

import java.time.LocalDateTime;
import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TicketDto requestDto = new TicketDto();
        requestDto.setGateNumber("123");
        requestDto.setVehicleNumber("KA01X1234");
        requestDto.setUserName("Abhishek");
        requestDto.setVehicleType("SUV");
        RequestBillDTO requestBillDTO = new RequestBillDTO();

        requestBillDTO.setGateNumber("234");
        requestBillDTO.setVehicleNumber("KA01X1234");
        requestBillDTO.setOperatorEmpID("23456");
        requestBillDTO.setOffline(100);
        requestBillDTO.setOnline(100);
        requestBillDTO.setTypeOFPayment(PaymentType.PARTIAL);

        requestDto.setSpootAsiignStrategyType(ParkingSpotAssignStrategyType.RANDOM);
        GateRepository gateRepository = new GateRepository();
        TicketRepository ticketRepository = new TicketRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        gateRepository.SaveGate(Gate.builder().GateNumber("123").gateType(GateType.ENTRY).operator(null).build());
        TicketService ticketService = new TicketService(
                gateRepository,
                vehicleRepository,
                ticketRepository
        );
        BillService billService = new BillService(
                ticketRepository,
                gateRepository
        );

        TicketController ticketController = new TicketController(ticketService,billService);

        Ticket ticket = ticketController.generateTicket(requestDto).getTicket();
        requestBillDTO.setTicketNumber(ticket.getTicketNumber());
        Bill bill = ticketController.GenerateBill(requestBillDTO).getBill();
        System.out.println("Toal Amount"+bill.getAmount());
        System.out.println("Ticket:-" + ticket.getTicketNumber() +"\n"+ "Vehicle Number:- " + ticket.getVehicle().getVehicleNumber() );
        System.out.println("Time:- "+ ticket.getEntryTime());
        System.out.println( LocalDateTime.now().plusHours(1).getHour() - ticket.getEntryTime().getTime());
    }
}