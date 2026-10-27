
package com.plotnestin.lead.presentation.mapper;

import com.plotnestin.lead.application.command.CreateSiteVisitCommand;
import com.plotnestin.lead.application.security.LoggedInUser;
import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.presentation.dto.AdminSiteVisitResponse;
import com.plotnestin.lead.presentation.dto.CreateSiteVisitRequest;
import com.plotnestin.lead.presentation.dto.SiteVisitResponse;

public class SiteVisitApiMapper {

    // Visitor ka naam, email aur mobile token se aate hain
    public static CreateSiteVisitCommand toCommand(CreateSiteVisitRequest request, LoggedInUser user) {
        return new CreateSiteVisitCommand(
                user.id(),
                user.name(),
                user.email(),
                user.mobile(),
                request.projectId(),
                request.visitDate(),
                request.visitTime(),
                request.note());
    }

    public static SiteVisitResponse toResponse(SiteVisit visit) {
        return new SiteVisitResponse(
                visit.id(),
                visit.projectId(),
                visit.projectName(),
                visit.projectSlug(),
                visit.visitDate(),
                visit.visitTime(),
                visit.note(),
                visit.status(),
                visit.createdAt());
    }

    public static AdminSiteVisitResponse toAdminResponse(SiteVisit visit) {
        return new AdminSiteVisitResponse(
                visit.id(),
                visit.userId(),
                visit.visitorName(),
                visit.visitorEmail(),
                visit.visitorMobile(),
                visit.projectId(),
                visit.projectName(),
                visit.projectSlug(),
                visit.visitDate(),
                visit.visitTime(),
                visit.note(),
                visit.status(),
                visit.createdAt());
    }
}
