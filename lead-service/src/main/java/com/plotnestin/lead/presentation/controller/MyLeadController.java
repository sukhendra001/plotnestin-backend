
package com.plotnestin.lead.presentation.controller;

import com.plotnestin.lead.application.security.LoggedInUser;
import com.plotnestin.lead.application.service.LeadService;
import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.presentation.dto.MyLeadResponse;
import com.plotnestin.lead.presentation.mapper.LeadApiMapper;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/me/leads")
public class MyLeadController {

    private final LeadService leadService;

    public MyLeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @GetMapping
    public List<MyLeadResponse> getMyLeads(@AuthenticationPrincipal LoggedInUser user) {
        List<MyLeadResponse> responses = new ArrayList<>();
        for (Lead lead : leadService.getMyLeads(user.id())) {
            responses.add(LeadApiMapper.toMyLeadResponse(lead));
        }
        return responses;
    }
}
