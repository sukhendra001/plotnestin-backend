
package com.plotnestin.lead.presentation.dto;

import com.plotnestin.lead.domain.model.LeadStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateLeadStatusRequest(@NotNull(message = "Status is required") LeadStatus status) {
}
