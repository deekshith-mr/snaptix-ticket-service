package com.ticketing.ticketservice.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.config.TopicBuilder;
// KafkaTopicConfig.java
@Configuration
public class KafkaTopicConfig {

    public static final String PROJECT_CREATED   = "project.created";
    public static final String TICKET_CREATED    = "ticket.created";
    public static final String PAYMENT_COMPLETED = "payment.completed";
    public static final String PAYMENT_FAILED    = "payment.failed";
    public static final String TICKET_CANCELLED  = "ticket.cancelled";

    @Bean
    public NewTopic projectCreatedTopic() {
        return TopicBuilder.name(PROJECT_CREATED).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic ticketCreatedTopic() {
        return TopicBuilder.name(TICKET_CREATED).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic paymentCompletedTopic() {
        return TopicBuilder.name(PAYMENT_COMPLETED).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic paymentFailedTopic() {
        return TopicBuilder.name(PAYMENT_FAILED).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic ticketCancelledTopic() {
        return TopicBuilder.name(TICKET_CANCELLED).partitions(1).replicas(1).build();
    }
}