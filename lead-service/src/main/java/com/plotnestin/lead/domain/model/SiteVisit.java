package com.plotnestin.lead.domain.model;

import com.plotnestin.lead.domain.exception.BadRequestException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

public record SiteVisit(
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

    private static final LocalTime FIRST_SLOT = LocalTime.of(9, 0);
    private static final LocalTime LAST_SLOT = LocalTime.of(18, 0);
    private static final int MAX_DAYS_AHEAD = 60;

    // today bahar se aata hai (service LocalDate.now() deti hai), taaki domain simple rahe
    public static SiteVisit createNew(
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
            LocalDate today) {

        if (userId == null) {
            throw new BadRequestException("User is required");
        }
        if (visitDate == null || visitTime == null) {
            throw new BadRequestException("Visit date and time are required");
        }
        if (!visitDate.isAfter(today)) {
            throw new BadRequestException("Please choose a date from tomorrow onwards");
        }
        if (visitDate.isAfter(today.plusDays(MAX_DAYS_AHEAD))) {
            throw new BadRequestException("Please choose a date within the next 60 days");
        }
        if (visitTime.isBefore(FIRST_SLOT) || visitTime.isAfter(LAST_SLOT)) {
            throw new BadRequestException("Site visits are available between 9:00 AM and 6:00 PM");
        }

        String cleanNote = null;
        if (note != null && !note.isBlank()) {
            cleanNote = note.trim();
        }

        return new SiteVisit(
                null, userId, visitorName, visitorEmail, visitorMobile, projectId, projectName, projectSlug,
                visitDate, visitTime, cleanNote, SiteVisitStatus.PENDING, null);
    }

    // Admin visit confirm karta hai: sirf PENDING aur aaj ya aage ki date
    public SiteVisit confirm(LocalDate today) {
        if (status != SiteVisitStatus.PENDING) {
            throw new BadRequestException("Only a pending visit can be confirmed");
        }
        if (visitDate.isBefore(today)) {
            throw new BadRequestException("A past visit cannot be confirmed");
        }
        return withStatus(SiteVisitStatus.CONFIRMED);
    }

    public SiteVisit cancel(LocalDate today) {
        if (status == SiteVisitStatus.CANCELLED) {
            throw new BadRequestException("This visit is already cancelled");
        }
        if (visitDate.isBefore(today)) {
            throw new BadRequestException("A past visit cannot be cancelled");
        }
        return withStatus(SiteVisitStatus.CANCELLED);
    }

    private SiteVisit withStatus(SiteVisitStatus newStatus) {
        return new SiteVisit(
                id, userId, visitorName, visitorEmail, visitorMobile, projectId, projectName, projectSlug,
                visitDate, visitTime, note, newStatus, createdAt);
    }
}