package com.smruti.DTOs;

import com.smruti.model.Ticket;

import java.util.Date;

public class ResponseTicket {
   private Ticket ticket;
   private String Status;

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }
}
