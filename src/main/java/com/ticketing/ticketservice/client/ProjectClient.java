package com.ticketing.ticketservice.client;

import com.ticketing.ticketservice.dto.ProjectClientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "project-service")
public interface ProjectClient {

    @GetMapping("/project/internal/projects/{projectId}")
    ProjectClientDTO getProjectById(@PathVariable("projectId") Long projectId);

}