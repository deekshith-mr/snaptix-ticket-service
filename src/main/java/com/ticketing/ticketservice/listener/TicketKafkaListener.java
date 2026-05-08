package com.ticketing.ticketservice.listener;

import com.ticketing.ticketservice.config.KafkaTopicConfig;
import com.ticketing.ticketservice.entity.TicketEntity;
import com.ticketing.ticketservice.events.PaymentEvent;
import com.ticketing.ticketservice.events.ProjectCreatedEvent;
import com.ticketing.ticketservice.events.TicketCreatedEvent;
import com.ticketing.ticketservice.repository.TicketRepo;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketKafkaListener {

    private final TicketRepo ticketRepository;
    @Autowired
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = KafkaTopicConfig.PROJECT_CREATED, groupId = "ticket-service")
    public void onProjectCreated(ProjectCreatedEvent event) {
        try {

            TicketEntity ticket = new TicketEntity();

            ticket.setProjectId(event.getProjectId());
            ticket.setTicketCode(event.getProjectCode() + "-001");
            ticket.setSummary("Initial setup ticket for " + event.getProjectName());
            ticket.setIssueType("TASK");
            ticket.setPriority("High");
            ticket.setReporter("system");

            TicketEntity saved = ticketRepository.save(ticket);
            TicketCreatedEvent ticketEvent = new TicketCreatedEvent();

            ticketEvent.setTicketId(saved.getId());
            ticketEvent.setProjectId(event.getProjectId());
            ticketEvent.setTicketCode(saved.getTicketCode());
            ticketEvent.setSummary(saved.getSummary());
            ticketEvent.setPriority(saved.getPriority());

//            kafkaTemplate.send(KafkaTopicConfig.TICKET_CREATED, String.valueOf(saved.getId()), ticketEvent);

            System.out.println("SAGA STEP 2 DONE → ticket.created published for: " + saved.getId());

        } catch (Exception e) {
            System.out.println("SAGA FAILED in Ticket Service: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @KafkaListener(topics = KafkaTopicConfig.PAYMENT_FAILED, groupId = "ticket-service")
    public void onPaymentFailed(PaymentEvent event) {
        try {
            ticketRepository.deleteByProjectId(event.getProjectId());
            System.out.println("ROLLBACK → ticket deleted for project: "
                    + event.getProjectId());

            kafkaTemplate.send(KafkaTopicConfig.TICKET_CANCELLED, event);
            System.out.println("ROLLBACK → ticket.rollback published for project: "
                    + event.getProjectId());

        } catch (Exception e) {
            System.out.println("ROLLBACK ERROR in Ticket Service: " + e.getMessage());
            e.printStackTrace();
        }
    }
}