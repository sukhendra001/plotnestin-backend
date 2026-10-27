
package com.plotnestin.lead.presentation.dto;

import com.plotnestin.lead.domain.model.LeadSource;
import com.plotnestin.lead.domain.model.LeadStatus;
import java.time.Instant;

public record MyLeadResponse(
        Long id,
        Long projectId,
        String projectName,
        String message,
        LeadSource source,
        LeadStatus status,
        Instant createdAt) {
}
