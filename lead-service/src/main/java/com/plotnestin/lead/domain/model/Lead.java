
package com.plotnestin.lead.domain.model;

import com.plotnestin.lead.domain.exception.BadRequestException;

import java.time.Instant;

public record Lead(
        Long id,
        String name,
        String mobile,
        String email,
        String message,
        Long projectId,
        Long userId,
        LeadSource source,
        LeadStatus status,
        Instant createdAt
) {

    public static Lead createNew(
            String name,
            String mobile,
            String email,
            String message,
            Long projectId,
            Long userId,
            LeadSource source
    ) {
        String cleanedName = clean(name);
        String cleanedMobile = clean(mobile);
        String cleanedEmail = clean(email);
        String cleanedMessage = clean(message);

        if (cleanedName == null || cleanedName.length() < 2) {
            throw new BadRequestException("Name must contain at least 2 characters");
        }

        if (cleanedMobile == null || !cleanedMobile.matches("^[6-9]\\d{9}$")) {
            throw new BadRequestException("Mobile number must be a valid 10-digit Indian mobile number");
        }

        if (source == null) {
            throw new BadRequestException("Lead source is required");
        }

        if (cleanedEmail != null) {
            cleanedEmail = cleanedEmail.toLowerCase();
        }

        return new Lead(
                null,
                cleanedName,
                cleanedMobile,
                cleanedEmail,
                cleanedMessage,
                projectId,
                userId,
                source,
                LeadStatus.NEW,
                null
        );
    }

    private static String clean(String value) {
        if (value == null) {
            return null;
        }

        String cleaned = value.trim();
        return cleaned.isEmpty() ? null : cleaned;
    }
}
