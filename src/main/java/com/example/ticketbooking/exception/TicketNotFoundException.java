package com.example.ticketbooking.exception;

public class TicketNotFoundException extends RuntimeException {

    public TicketNotFoundException(Long id) {
        super("Ticket not found with id: " + id);
    }

    public TicketNotFoundException(Long id, String name) {
        super("Ticket not found with id: " + id + " and name: " + name);
    }
}
