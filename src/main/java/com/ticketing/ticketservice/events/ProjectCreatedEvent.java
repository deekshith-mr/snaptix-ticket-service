package com.ticketing.ticketservice.events;

import lombok.Data;
import lombok.ToString;

import java.util.List;
@Data
@ToString
public class ProjectCreatedEvent {
    private Long projectId;
    private String projectCode;
    private String projectName;
    private String status;
    private List<Long> memberIds;
}
