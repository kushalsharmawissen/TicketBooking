package com.example.ticketbooking.service;

import com.example.ticketbooking.dto.TicketRequest;
import com.example.ticketbooking.dto.TicketResponse;
import com.example.ticketbooking.exception.TicketNotFoundException;
import com.example.ticketbooking.model.Ticket;
import com.example.ticketbooking.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public TicketResponse create(TicketRequest request) {
        Ticket ticket = new Ticket();
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setStatus(request.getStatus());
        return TicketResponse.from(ticketRepository.save(ticket));
    }

    public TicketResponse getById(Long id, String name) {
        if (name != null && !name.isBlank()) {
            return TicketResponse.from(
                    ticketRepository.findByIdAndTitle(id, name)
                            .orElseThrow(() -> new TicketNotFoundException(id, name))
            );
        }
        return TicketResponse.from(findOrThrow(id));
    }

    public List<TicketResponse> getAll() {
        return ticketRepository.findAll().stream()
                .map(TicketResponse::from)
                .toList();
    }

    public TicketResponse update(Long id, TicketRequest request) {
        Ticket ticket = findOrThrow(id);
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        if (request.getStatus() != null) {
            ticket.setStatus(request.getStatus());
        }
        return TicketResponse.from(ticketRepository.save(ticket));
    }

    private Ticket findOrThrow(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
    }
}
