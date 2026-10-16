
package com.plotnestin.lead.application.service;

import com.plotnestin.lead.application.command.CreateLeadCommand;
import com.plotnestin.lead.application.port.LeadNotificationSender;
import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.domain.repository.LeadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LeadService {

    private final LeadRepository leadRepository;
    private final LeadNotificationSender notificationSender;

    public LeadService(
            LeadRepository leadRepository,
            LeadNotificationSender notificationSender
    ) {
        this.leadRepository = leadRepository;
        this.notificationSender = notificationSender;
    }

    @Transactional
    public Lead createLead(CreateLeadCommand command) {
        Lead lead = Lead.createNew(
                command.name(),
                command.mobile(),
                command.email(),
                command.message(),
                command.projectId(),
                command.userId(),
                command.source()
        );

        Lead savedLead = leadRepository.save(lead);
        notificationSender.sendNewLeadNotification(savedLead);

        return savedLead;
    }
}
