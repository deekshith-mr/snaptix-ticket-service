package com.ticketing.ticketservice.controller;

import com.ticketing.ticketservice.dto.TicketRequest;
import com.ticketing.ticketservice.entity.TicketEntity;
import com.ticketing.ticketservice.enums.ApiResponseMessage;
import com.ticketing.ticketservice.model.ApiResponse;
import com.ticketing.ticketservice.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ticket")
public class TicketController {
    private final TicketService ticketService;

    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping("/createTicket")
    public ResponseEntity<ApiResponse<Object>> createTicket(@RequestBody TicketRequest ticketRequest) {
        TicketEntity ticket = ticketService.createTicket(ticketRequest);
        return ResponseEntity.ok(new ApiResponse<>(true, ApiResponseMessage.TICKET_CREATED_SUCCESS.getMessage(),
                ticket, ApiResponseMessage.TICKET_CREATED_SUCCESS.getStatus()));
    }
}