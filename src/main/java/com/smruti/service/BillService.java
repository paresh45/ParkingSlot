package com.smruti.service;

import com.smruti.DTOs.PaymentType;
import com.smruti.DTOs.RequestBillDTO;
import com.smruti.Repository.GateRepository;
import com.smruti.Repository.TicketRepository;
import com.smruti.model.*;
import com.smruti.strategy.AmountClaculationStrategy;
import com.smruti.strategy.PayMentFactory;
import com.smruti.strategy.PayMentStrategy;
import com.smruti.strategy.VhecileFactory;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public class BillService {

    TicketRepository ticketRepository;
    GateRepository gateRepository;
    public BillService(TicketRepository ticketRepository, GateRepository gateRepository) {
        this.ticketRepository = ticketRepository;
        this.gateRepository = gateRepository;
    }

    public Bill generateBill(RequestBillDTO  requestBillDTO) {
        Bill bill = new Bill();

        Ticket findTicket = ticketRepository.findTicket(requestBillDTO.getTicketNumber());
        Optional<Gate> gate = gateRepository.getGate(requestBillDTO.getGateNumber());
        bill.setGate(gate.orElseGet(() -> Gate.builder().GateNumber(requestBillDTO.getGateNumber())
                .gateType(GateType.EXIT).operator(null)
                .build()));
        AmountClaculationStrategy amountClaculationStrategy =
                VhecileFactory.getCalculator(VehicleType.SUV);
        int amount = amountClaculationStrategy.calculate();

        Date exitTime = new Date(findTicket.getEntryTime().getTime() + 2 * 60 * 60 * 1000);

        long diffInMillis = exitTime.getTime() - findTicket.getEntryTime().getTime();
        long diffInHours = diffInMillis / (1000 * 60 * 60);

        int totalAmount = Math.toIntExact(diffInHours * amount);

        PayMentStrategy payMentStrategy = PayMentFactory.findPaymentMethod(PaymentType.PARTIAL);
        List<Payments> paymentsList = payMentStrategy.payMent(
                requestBillDTO.getTypeOFPayment()
                ,requestBillDTO.getOffline(),
                requestBillDTO.getOnline());
        bill.setAmount(totalAmount);
        bill.setPayment(paymentsList);
        bill.setExitTime(new Date(new Date().getTime() + 2 * 60 * 60 * 1000));
        bill.setInvoiceNumber(findTicket.getTicketNumber());
        return bill;
    }
}
