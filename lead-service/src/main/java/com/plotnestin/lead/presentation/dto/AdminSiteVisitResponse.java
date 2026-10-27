
package com.plotnestin.lead.presentation.dto;

import com.plotnestin.lead.domain.model.SiteVisitStatus;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

public record AdminSiteVisitResponse(
        Long id,
        Long userId,
        String visitorName,
        String visitorEmail,
        String visitorMobile,
        Long projectId,
        String projectName,
        String projectSlug,
        LocalDate visitDate,
        LocalTime visitTime,
        String note,
        SiteVisitStatus status,
        Instant createdAt) {
}
