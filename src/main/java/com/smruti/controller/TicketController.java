package com.smruti.controller;

import com.smruti.DTOs.*;
import com.smruti.model.Bill;
import com.smruti.model.Ticket;
import com.smruti.service.BillService;
import com.smruti.service.TicketService;

public class TicketController {
    TicketService ticketService;
    BillService billService;
    public TicketController(TicketService ticketService,BillService billService){
        this.ticketService = ticketService;
        this.billService = billService;
    }
    public ResponseTicket generateTicket(TicketDto ticketDto){
        Ticket ticket = ticketService.generateTicket(ticketDto);
        ResponseTicket responseTicket = new ResponseTicket();
        responseTicket.setTicket(ticket);
        if(ticket != null){
            responseTicket.setStatus("Success");
        }
        responseTicket.setStatus("Failed");
        return responseTicket;
    }

    public ResponseBillDTO GenerateBill(RequestBillDTO billDto){
        Bill bill = billService.generateBill(billDto);
        return ResponseBillDTO.builder().bill(bill).paymentstatus(PaymentStatus.COMPLETED).build();
    }

}
