
package com.plotnestin.lead.application.service;

import com.plotnestin.lead.domain.exception.ResourceNotFoundException;
import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.domain.model.LeadStatus;
import com.plotnestin.lead.domain.model.PageResult;
import com.plotnestin.lead.domain.repository.LeadRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminLeadService {

    private static final int MAX_PAGE_SIZE = 50;

    private final LeadRepository leadRepository;

    public AdminLeadService(LeadRepository leadRepository) {
        this.leadRepository = leadRepository;
    }

    @Transactional(readOnly = true)
    public PageResult<Lead> getLeads(LeadStatus status, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.min(Math.max(size, 1), MAX_PAGE_SIZE);
        return leadRepository.findPage(status, safePage, safeSize);
    }

    @Transactional
    public Lead changeStatus(Long id, LeadStatus newStatus) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead not found"));

        return leadRepository.save(lead.changeStatus(newStatus));
    }
}
