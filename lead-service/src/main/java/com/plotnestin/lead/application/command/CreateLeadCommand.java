
package com.plotnestin.lead.application.command;

import com.plotnestin.lead.domain.model.LeadSource;

public record CreateLeadCommand(
        String name,
        String mobile,
        String email,
        String message,
        Long projectId,
        Long userId,
        LeadSource source
) {
}
