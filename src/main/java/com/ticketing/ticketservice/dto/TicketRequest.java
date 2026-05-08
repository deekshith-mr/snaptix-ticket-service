package com.ticketing.ticketservice.dto;
import lombok.*;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class TicketRequest {
    private Long projectId;
    private String issueType;
    private String summary;
    private String description;
    private String priority;
    private String attachments;
    private Long qAId;
    private String reporter;
    private Long sprintId;
    private String dueDate;
}
