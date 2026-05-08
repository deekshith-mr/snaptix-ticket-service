package com.ticketing.ticketservice.entity;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "status")
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class StatusEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "status_id", nullable = false)
    private Long statusId;

    @Column(name = "status_name", nullable = false)
    private String statusName;

    @OneToMany(mappedBy = "statusEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TicketEntity> ticketEntities;
}
