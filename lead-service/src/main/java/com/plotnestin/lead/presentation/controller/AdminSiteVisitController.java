
package com.plotnestin.lead.presentation.controller;

import com.plotnestin.lead.application.service.AdminSiteVisitService;
import com.plotnestin.lead.domain.model.PageResult;
import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.domain.model.SiteVisitStatus;
import com.plotnestin.lead.presentation.dto.AdminSiteVisitResponse;
import com.plotnestin.lead.presentation.dto.PageResponse;
import com.plotnestin.lead.presentation.dto.UpdateSiteVisitStatusRequest;
import com.plotnestin.lead.presentation.mapper.SiteVisitApiMapper;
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
@RequestMapping("/api/admin/site-visits")
public class AdminSiteVisitController {

    private final AdminSiteVisitService adminSiteVisitService;

    public AdminSiteVisitController(AdminSiteVisitService adminSiteVisitService) {
        this.adminSiteVisitService = adminSiteVisitService;
    }

    @GetMapping
    public PageResponse<AdminSiteVisitResponse> getVisits(
            @RequestParam(name = "status", required = false) SiteVisitStatus status,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size) {

        PageResult<SiteVisit> result = adminSiteVisitService.getVisits(status, page, size);

        List<AdminSiteVisitResponse> items = new ArrayList<>();
        for (SiteVisit visit : result.items()) {
            items.add(SiteVisitApiMapper.toAdminResponse(visit));
        }
        return new PageResponse<>(items, result.page(), result.size(), result.totalItems(), result.totalPages());
    }

    @PatchMapping("/{id}/status")
    public AdminSiteVisitResponse changeStatus(
            @PathVariable("id") Long id, @Valid @RequestBody UpdateSiteVisitStatusRequest request) {
        SiteVisit visit = adminSiteVisitService.changeStatus(id, request.status());
        return SiteVisitApiMapper.toAdminResponse(visit);
    }
}
