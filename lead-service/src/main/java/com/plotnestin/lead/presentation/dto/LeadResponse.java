
package com.plotnestin.lead.presentation.dto;

import com.plotnestin.lead.domain.model.LeadStatus;

import java.time.Instant;

public record LeadResponse(
        Long id,
        LeadStatus status,
        Instant createdAt
) {
}
