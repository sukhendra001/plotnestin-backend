
package com.plotnestin.lead.application.command;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateSiteVisitCommand(
        Long userId,
        String visitorName,
        String visitorEmail,
        String visitorMobile,
        Long projectId,
        LocalDate visitDate,
        LocalTime visitTime,
        String note) {
}
