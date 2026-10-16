
package com.plotnestin.lead.presentation.mapper;

import com.plotnestin.lead.application.command.CreateLeadCommand;
import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.presentation.dto.CreateLeadRequest;
import com.plotnestin.lead.presentation.dto.LeadResponse;

public final class LeadApiMapper {

    private LeadApiMapper() {
    }

    public static CreateLeadCommand toCommand(CreateLeadRequest request) {
        return new CreateLeadCommand(
                request.name(),
                request.mobile(),
                request.email(),
                request.message(),
                request.projectId(),
                null,
                request.source()
        );
    }

    public static LeadResponse toResponse(Lead lead) {
        return new LeadResponse(
                lead.id(),
                lead.status(),
                lead.createdAt()
        );
    }
}
