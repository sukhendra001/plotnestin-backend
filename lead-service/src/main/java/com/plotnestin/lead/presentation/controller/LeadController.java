
package com.plotnestin.lead.presentation.controller;

import com.plotnestin.lead.application.service.LeadService;
import com.plotnestin.lead.presentation.dto.CreateLeadRequest;
import com.plotnestin.lead.presentation.dto.LeadResponse;
import com.plotnestin.lead.presentation.mapper.LeadApiMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeadResponse createLead(
            @Valid @RequestBody CreateLeadRequest request
    ) {
        return LeadApiMapper.toResponse(
                leadService.createLead(LeadApiMapper.toCommand(request))
        );
    }
}
