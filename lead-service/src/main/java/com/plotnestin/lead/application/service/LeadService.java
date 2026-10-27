
package com.plotnestin.lead.application.service;

import com.plotnestin.lead.application.command.CreateLeadCommand;
import com.plotnestin.lead.application.port.LeadNotificationSender;
import com.plotnestin.lead.application.port.ProjectCatalogClient;
import com.plotnestin.lead.application.port.ProjectInfo;
import com.plotnestin.lead.domain.exception.BadRequestException;
import com.plotnestin.lead.domain.exception.ServiceUnavailableException;
import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.domain.repository.LeadRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LeadService {

    private static final Logger log = LoggerFactory.getLogger(LeadService.class);

    private final LeadRepository leadRepository;
    private final LeadNotificationSender notificationSender;
    private final ProjectCatalogClient projectCatalogClient;

    public LeadService(
            LeadRepository leadRepository,
            LeadNotificationSender notificationSender,
            ProjectCatalogClient projectCatalogClient) {
        this.leadRepository = leadRepository;
        this.notificationSender = notificationSender;
        this.projectCatalogClient = projectCatalogClient;
    }

    @Transactional
    public Lead createLead(CreateLeadCommand command) {
        String projectName = findProjectName(command.projectId());

        Lead lead = Lead.createNew(
                command.name(),
                command.mobile(),
                command.email(),
                command.message(),
                command.projectId(),
                projectName,
                command.userId(),
                command.source());

        Lead savedLead = leadRepository.save(lead);
        notificationSender.sendNewLeadNotification(savedLead);
        return savedLead;
    }

    @Transactional(readOnly = true)
    public List<Lead> getMyLeads(Long userId) {
        return leadRepository.findByUserId(userId);
    }

    // projectId na ho to null. Galat ho to 400.
    private String findProjectName(Long projectId) {
        if (projectId == null) {
            return null;
        }

        try {
            ProjectInfo project = projectCatalogClient.findById(projectId)
                    .orElseThrow(() -> new BadRequestException("Selected project does not exist"));
            return project.name();
        } catch (ServiceUnavailableException e) {
            // Project service band ho to bhi lead save karte hain, taaki public form kharab na ho
            log.warn("Project service not available, saving lead without project name");
            return null;
        }
    }
}
