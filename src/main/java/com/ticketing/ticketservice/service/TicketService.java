package com.ticketing.ticketservice.service;

import com.ticketing.ticketservice.dto.TicketRequest;
import com.ticketing.ticketservice.entity.TicketEntity;
import org.springframework.data.domain.Page;

public interface TicketService {
    public TicketEntity createTicket(TicketRequest ticketRequest);
//    public TicketEntity getTicket(Long ticketId);
//    public Page<TicketEntity> getTicketByPage(int page, int count);
//    public String deleteTicketById(Long id);
}
