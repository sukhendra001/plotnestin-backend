
package com.plotnestin.lead.application.service;

import com.plotnestin.lead.application.command.CreateSiteVisitCommand;
import com.plotnestin.lead.application.port.ProjectCatalogClient;
import com.plotnestin.lead.application.port.ProjectInfo;
import com.plotnestin.lead.domain.exception.BadRequestException;
import com.plotnestin.lead.domain.exception.ConflictException;
import com.plotnestin.lead.domain.exception.ResourceNotFoundException;
import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.domain.repository.SiteVisitRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SiteVisitService {

    private final SiteVisitRepository siteVisitRepository;
    private final ProjectCatalogClient projectCatalogClient;

    public SiteVisitService(SiteVisitRepository siteVisitRepository, ProjectCatalogClient projectCatalogClient) {
        this.siteVisitRepository = siteVisitRepository;
        this.projectCatalogClient = projectCatalogClient;
    }

    @Transactional
    public SiteVisit book(CreateSiteVisitCommand command) {
        // Project service band ho to yahan ServiceUnavailableException aati hai (503)
        ProjectInfo project = projectCatalogClient.findById(command.projectId())
                .orElseThrow(() -> new BadRequestException("Selected project does not exist"));

        SiteVisit visit = SiteVisit.createNew(
                command.userId(),
                command.visitorName(),
                command.visitorEmail(),
                command.visitorMobile(),
                project.id(),
                project.name(),
                project.slug(),
                command.visitDate(),
                command.visitTime(),
                command.note(),
                LocalDate.now());

        if (siteVisitRepository.existsActive(visit.userId(), visit.projectId(), visit.visitDate())) {
            throw new ConflictException("You already have a visit booked for this project on this date");
        }

        return siteVisitRepository.save(visit);
    }

    @Transactional(readOnly = true)
    public List<SiteVisit> getMyVisits(Long userId) {
        return siteVisitRepository.findByUserId(userId);
    }

    @Transactional
    public SiteVisit cancel(Long userId, Long visitId) {
        // Dusre user ki visit ho to "not found" hi dikhate hain
        SiteVisit visit = siteVisitRepository.findByIdAndUserId(visitId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Site visit not found"));

        return siteVisitRepository.save(visit.cancel(LocalDate.now()));
    }
}
