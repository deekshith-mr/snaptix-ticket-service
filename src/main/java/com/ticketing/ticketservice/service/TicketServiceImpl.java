

package com.ticketing.ticketservice.service;

import com.ticketing.ticketservice.client.ProjectClient;
import com.ticketing.ticketservice.dto.ProjectClientDTO;
import com.ticketing.ticketservice.dto.TicketRequest;
import com.ticketing.ticketservice.entity.TicketEntity;
import com.ticketing.ticketservice.enums.ApiResponseMessage;
import com.ticketing.ticketservice.exception.ProjectException;
import com.ticketing.ticketservice.repository.TicketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TicketServiceImpl implements TicketService{

    private TicketRepo ticketRepository;

    @Autowired
    private ProjectClient projectClient;



    @Autowired
    public TicketServiceImpl(TicketRepo ticketRepository){
        this.ticketRepository = ticketRepository;
    }
    @Override
    public TicketEntity createTicket(TicketRequest ticketRequest) {
        TicketEntity ticketEntity = new TicketEntity();
        if(ticketRequest.getProjectId() != null) {
            ProjectClientDTO projectDTO = projectClient.getProjectById(ticketRequest.getProjectId());
            if(projectDTO == null) {
                throw new ProjectException(ApiResponseMessage.PROJECT_NOT_FOUND.getMessage(),
                        ApiResponseMessage.PROJECT_NOT_FOUND.getStatus());
            }
            ticketEntity.setProjectId(projectDTO.getId());
        }
        ticketEntity.setIssueType(ticketRequest.getIssueType());
        ticketEntity.setSummary(ticketRequest.getSummary());
        ticketEntity.setDescription(ticketRequest.getDescription());
        ticketEntity.setPriority(ticketRequest.getPriority());
        ticketEntity.setAttachments(ticketRequest.getAttachments());

        ticketEntity.setReporter(ticketRequest.getReporter());
        // ticketEntity.setSprint(ticketRequest.getSprint());
        ticketEntity.setDueDate(ticketRequest.getDueDate());

        ticketRepository.save(ticketEntity);

        return ticketEntity;
    }

//    @Override
//    public TicketEntity getTicket(Long ticketId) {
//        if (ticketId != null){
//            Optional<TicketEntity> ticketEntityById = ticketRepository.findById(ticketId);
//            if(ticketEntityById.isPresent()){
//                return ticketEntityById.get();
//            }else {
//                throw new ProjectException(ApiResponseMessage.TICKET_NOT_FOUND.getMessage(), ApiResponseMessage.TICKET_NOT_FOUND.getStatus());
//            }
//        }else {
//            throw new ProjectException(ApiResponseMessage.TICKET_NOT_FOUND.getMessage(), ApiResponseMessage.TICKET_NOT_FOUND.getStatus());
//        }
//    }
//
//    @Override
//    public Page<TicketEntity> getTicketByPage(int page, int count) {
//        PageRequest pageRequest = PageRequest.of(page, count);
//        Page<TicketEntity> allPages = ticketRepository.findAll(pageRequest);
//        if(allPages.isEmpty()){
//            throw new ProjectException(ApiResponseMessage.TICKET_NOT_FOUND.getMessage(), ApiResponseMessage.TICKET_NOT_FOUND.getStatus());
//        }
//        return allPages;
//    }
//
//    @Override
//    public String deleteTicketById(Long id) {
//        String ticketName = null;
//        Optional<TicketEntity> byId = ticketRepository.findById(id);
//        if(byId.isEmpty()){
//            throw new ProjectException(ApiResponseMessage.TICKET_NOT_FOUND.getMessage(), ApiResponseMessage.TICKET_NOT_FOUND.getStatus());
//        }
//        ticketName = byId.get().getIssueType();
//        ticketRepository.deleteById(id);
//        return ticketName;
//    }
//
//    // This needs to be reviesed later will be removed
//    public String generateProjectCode(String projectName) {
//        if (projectName == null || projectName.trim().isEmpty()) {
//            throw new IllegalArgumentException("Project name cannot be null or empty");
//        }
//
//        String[] words = projectName.trim().split("\\s+");
//        StringBuilder codeBuilder = new StringBuilder();
//
//        for (String word : words) {
//            if (!word.isEmpty()) {
//                codeBuilder.append(Character.toUpperCase(word.charAt(0)));
//            }
//        }
//        return codeBuilder.toString();
//    }
//    public String generateTickectCode(String projetcCode, int ticketSequence){
//        return String.format("%s-%s", projetcCode, ticketSequence);
//    }
}
