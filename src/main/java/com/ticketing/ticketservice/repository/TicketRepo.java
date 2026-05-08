package com.ticketing.ticketservice.repository;

import com.ticketing.ticketservice.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepo extends JpaRepository <TicketEntity, Long>{
    void deleteByProjectId(Long projectId);
}
