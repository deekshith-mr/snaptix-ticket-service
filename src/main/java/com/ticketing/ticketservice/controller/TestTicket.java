package com.ticketing.ticketservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tickets")
public class TestTicket {

    @GetMapping("/test")
    public String testTicketService() {
        return "Ticket Service is running successfully";
    }
    @GetMapping("/project/{projectId}")
    public List<Object> getTicketsByProjectId(@PathVariable Long projectId) {

        List<Object> tickets = new ArrayList<>();

        Map<String, Object> ticket1 = new HashMap<>();
        ticket1.put("ticketId", 1L);
        ticket1.put("title", "Login issue");
        ticket1.put("projectId", projectId);

        Map<String, Object> ticket2 = new HashMap<>();
        ticket2.put("ticketId", 2L);
        ticket2.put("title", "Payment bug");
        ticket2.put("projectId", projectId);

        tickets.add(ticket1);
        tickets.add(ticket2);

        return tickets;
    }
}
