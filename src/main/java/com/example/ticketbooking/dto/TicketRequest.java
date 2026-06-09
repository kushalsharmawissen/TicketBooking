package com.example.ticketbooking.dto;

import com.example.ticketbooking.model.TicketStatus;
import jakarta.validation.constraints.NotBlank;

public class TicketRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    private TicketStatus status;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public TicketStatus getStatus() { return status; }
    public void setStatus(TicketStatus status) { this.status = status; }
}
