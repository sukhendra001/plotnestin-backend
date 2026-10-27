
package com.plotnestin.lead.application.service;

import com.plotnestin.lead.domain.exception.BadRequestException;
import com.plotnestin.lead.domain.exception.ResourceNotFoundException;
import com.plotnestin.lead.domain.model.PageResult;
import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.domain.model.SiteVisitStatus;
import com.plotnestin.lead.domain.repository.SiteVisitRepository;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminSiteVisitService {

    private static final int MAX_PAGE_SIZE = 50;

    private final SiteVisitRepository siteVisitRepository;

    public AdminSiteVisitService(SiteVisitRepository siteVisitRepository) {
        this.siteVisitRepository = siteVisitRepository;
    }

    @Transactional(readOnly = true)
    public PageResult<SiteVisit> getVisits(SiteVisitStatus status, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), MAX_PAGE_SIZE);
        return siteVisitRepository.findPage(status, safePage, safeSize);
    }

    @Transactional
    public SiteVisit changeStatus(Long id, SiteVisitStatus newStatus) {
        SiteVisit visit = siteVisitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Site visit not found"));

        SiteVisit updated;
        if (newStatus == SiteVisitStatus.CONFIRMED) {
            updated = visit.confirm(LocalDate.now());
        } else if (newStatus == SiteVisitStatus.CANCELLED) {
            updated = visit.cancel(LocalDate.now());
        } else {
            throw new BadRequestException("Status can be changed to CONFIRMED or CANCELLED only");
        }

        return siteVisitRepository.save(updated);
    }
}
