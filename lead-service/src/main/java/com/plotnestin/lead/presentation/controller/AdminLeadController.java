
package com.plotnestin.lead.presentation.controller;

import com.plotnestin.lead.application.service.AdminLeadService;
import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.domain.model.LeadStatus;
import com.plotnestin.lead.domain.model.PageResult;
import com.plotnestin.lead.presentation.dto.AdminLeadResponse;
import com.plotnestin.lead.presentation.dto.PageResponse;
import com.plotnestin.lead.presentation.dto.UpdateLeadStatusRequest;
import com.plotnestin.lead.presentation.mapper.LeadApiMapper;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Sirf ADMIN (SecurityConfig ka /api/admin/** rule)
@RestController
@RequestMapping("/api/admin/leads")
public class AdminLeadController {

    private final AdminLeadService adminLeadService;

    public AdminLeadController(AdminLeadService adminLeadService) {
        this.adminLeadService = adminLeadService;
    }

    @GetMapping
    public PageResponse<AdminLeadResponse> getLeads(
            @RequestParam(name = "status", required = false) LeadStatus status,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        PageResult<Lead> result = adminLeadService.getLeads(status, page, size);

        List<AdminLeadResponse> items = new ArrayList<>();
        for (Lead lead : result.items()) {
            items.add(LeadApiMapper.toAdminResponse(lead));
        }
        return new PageResponse<>(items, result.page(), result.size(), result.totalItems(), result.totalPages());
    }

    @PatchMapping("/{id}/status")
    public AdminLeadResponse changeStatus(
            @PathVariable("id") Long id, @Valid @RequestBody UpdateLeadStatusRequest request) {
        Lead lead = adminLeadService.changeStatus(id, request.status());
        return LeadApiMapper.toAdminResponse(lead);
    }
}
