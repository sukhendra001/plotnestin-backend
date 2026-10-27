
package com.plotnestin.lead.presentation.controller;

import com.plotnestin.lead.application.security.LoggedInUser;
import com.plotnestin.lead.application.service.SiteVisitService;
import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.presentation.dto.CreateSiteVisitRequest;
import com.plotnestin.lead.presentation.dto.SiteVisitResponse;
import com.plotnestin.lead.presentation.mapper.SiteVisitApiMapper;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Ye saari APIs login ke bina nahi chalti (SecurityConfig ka anyRequest().authenticated())
@RestController
public class SiteVisitController {

    private final SiteVisitService siteVisitService;

    public SiteVisitController(SiteVisitService siteVisitService) {
        this.siteVisitService = siteVisitService;
    }

    @PostMapping("/api/site-visits")
    @ResponseStatus(HttpStatus.CREATED)
    public SiteVisitResponse bookVisit(
            @Valid @RequestBody CreateSiteVisitRequest request,
            @AuthenticationPrincipal LoggedInUser user) {
        SiteVisit visit = siteVisitService.book(SiteVisitApiMapper.toCommand(request, user));
        return SiteVisitApiMapper.toResponse(visit);
    }

    @GetMapping("/api/me/site-visits")
    public List<SiteVisitResponse> getMyVisits(@AuthenticationPrincipal LoggedInUser user) {
        List<SiteVisitResponse> responses = new ArrayList<>();
        for (SiteVisit visit : siteVisitService.getMyVisits(user.id())) {
            responses.add(SiteVisitApiMapper.toResponse(visit));
        }
        return responses;
    }

    @PatchMapping("/api/me/site-visits/{id}/cancel")
    public SiteVisitResponse cancelVisit(
            @PathVariable("id") Long id,
            @AuthenticationPrincipal LoggedInUser user) {
        return SiteVisitApiMapper.toResponse(siteVisitService.cancel(user.id(), id));
    }
}
