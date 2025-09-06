package com.smruti.Repository;

import com.smruti.model.Ticket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

public class TicketRepository {
    HashMap<String,Ticket> tickets = new HashMap<>();
    public Ticket saveTicket(Ticket ticket) {
        tickets.put(ticket.getTicketNumber(), ticket);
        return ticket;
    }
    public Ticket findTicket(String ticketNumber) {
        return tickets.get(ticketNumber);
    }
}
