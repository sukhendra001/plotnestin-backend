
package com.plotnestin.lead.domain.model;

import com.plotnestin.lead.domain.exception.BadRequestException;
import java.time.Instant;
import java.util.regex.Pattern;

public record Lead(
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

    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[6-9]\\d{9}$");

    // Nayi lead banane ka ek hi tareeka. Business rules yahin check hote hain.
    public static Lead createNew(
            String name,
            String mobile,
            String email,
            String message,
            Long projectId,
            String projectName,
            Long userId,
            LeadSource source) {

        String cleanName = clean(name);
        String cleanMobile = clean(mobile);
        String cleanEmail = clean(email);

        if (cleanName == null || cleanName.length() < 2) {
            throw new BadRequestException("Name must be at least 2 characters");
        }
        if (cleanMobile == null || !MOBILE_PATTERN.matcher(cleanMobile).matches()) {
            throw new BadRequestException("Enter a valid 10-digit mobile number");
        }
        if (source == null) {
            throw new BadRequestException("Lead source is required");
        }
        if (cleanEmail != null) {
            cleanEmail = cleanEmail.toLowerCase();
        }

        return new Lead(
                null, cleanName, cleanMobile, cleanEmail, clean(message),
                projectId, projectName, userId, source, LeadStatus.NEW, null);
    }

    // Admin lead ka status badalta hai. NEW par wapas nahi jaa sakte.
    public Lead changeStatus(LeadStatus newStatus) {
        if (newStatus == null) {
            throw new BadRequestException("Status is required");
        }
        if (newStatus == LeadStatus.NEW) {
            throw new BadRequestException("A lead cannot be moved back to NEW");
        }
        return new Lead(
                id, name, mobile, email, message, projectId, projectName, userId, source, newStatus, createdAt);
    }

    // Space hatao, khaali text ko null bana do
    private static String clean(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty()) {
            return null;
        }
        return trimmed;
    }
}
