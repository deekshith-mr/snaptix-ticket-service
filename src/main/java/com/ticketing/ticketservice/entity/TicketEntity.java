package com.ticketing.ticketservice.entity;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "tickets")
public class TicketEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "issue_id")
    private Long id;

    @Column(name = "issue_type")
    private String issueType;
    @Column(name = "issue_code")
    private String ticketCode;

    @Column(name = "issue_summary", nullable = false)
    private String summary;

    @Column(name = "issue_description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "priority_level", nullable = false)
    private String priority = "Medium";

    @Column(name = "attachment_path")
    private String attachments;

    @Column(name = "assigned_to")
    private String assignee;

    @Column(name = "reported_by")
    private String reporter;

    @Column(name = "sprint_name")
    private String sprint;

    @Column(name = "due_date")
    private String dueDate;

    @Column(name = "project_id")
    private Long projectId;

    @ManyToOne
    @JoinColumn(name = "status_id", nullable = true)
    private StatusEntity statusEntity;
}
