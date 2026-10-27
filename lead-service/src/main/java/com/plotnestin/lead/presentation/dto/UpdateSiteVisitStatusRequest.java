
package com.plotnestin.lead.presentation.dto;

import com.plotnestin.lead.domain.model.SiteVisitStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateSiteVisitStatusRequest(@NotNull(message = "Status is required") SiteVisitStatus status) {
}
