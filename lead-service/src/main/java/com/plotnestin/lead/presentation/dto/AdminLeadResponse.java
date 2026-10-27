
package com.plotnestin.lead.presentation.dto;

import com.plotnestin.lead.domain.model.LeadSource;
import com.plotnestin.lead.domain.model.LeadStatus;
import java.time.Instant;

public record AdminLeadResponse(
        Long id,
        String name,
        String mobile,
        String email,
        String message,
        Long projectId,
        String projectName,
        Long userId,
        LeadSource source,
        LeadStatus status,
        Instant createdAt) {
}
