package com.ticketing.ticketservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectClientDTO {
    private Long id;
    private String projectCode;
    private String name;
    private String description;
    private String status;
}
