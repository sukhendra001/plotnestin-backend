
package com.plotnestin.lead.presentation.mapper;

import com.plotnestin.lead.application.command.CreateLeadCommand;
import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.presentation.dto.AdminLeadResponse;
import com.plotnestin.lead.presentation.dto.CreateLeadRequest;
import com.plotnestin.lead.presentation.dto.LeadResponse;
import com.plotnestin.lead.presentation.dto.MyLeadResponse;

public class LeadApiMapper {

    // userId token se aati hai (login hone par). Bina login ke null rehti hai.
    public static CreateLeadCommand toCommand(CreateLeadRequest request, Long userId) {
        return new CreateLeadCommand(
                request.name(),
                request.mobile(),
                request.email(),
                request.message(),
                request.projectId(),
                userId,
                request.source());
    }

    public static LeadResponse toResponse(Lead lead) {
        return new LeadResponse(lead.id(), lead.status(), lead.createdAt());
    }

    public static MyLeadResponse toMyLeadResponse(Lead lead) {
        return new MyLeadResponse(
                lead.id(),
                lead.projectId(),
                lead.projectName(),
                lead.message(),
                lead.source(),
                lead.status(),
                lead.createdAt());
    }

    public static AdminLeadResponse toAdminResponse(Lead lead) {
        return new AdminLeadResponse(
                lead.id(),
                lead.name(),
                lead.mobile(),
                lead.email(),
                lead.message(),
                lead.projectId(),
                lead.projectName(),
                lead.userId(),
                lead.source(),
                lead.status(),
                lead.createdAt());
    }
}
