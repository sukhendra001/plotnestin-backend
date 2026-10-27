
package com.plotnestin.project.domain.model;

import com.plotnestin.project.domain.exception.BadRequestException;

public record Testimonial(Long id, String name, String location, String text, boolean active) {

    public static Testimonial create(Long id, String name, String location, String text, boolean active) {
        String cleanName = clean(name);
        String cleanText = clean(text);

        if (cleanName == null || cleanName.length() < 2) {
            throw new BadRequestException("Name must be at least 2 characters");
        }
        if (cleanText == null || cleanText.length() < 10) {
            throw new BadRequestException("Testimonial text must be at least 10 characters");
        }

        return new Testimonial(id, cleanName, clean(location), cleanText, active);
    }

    public Testimonial withActive(boolean newActive) {
        return new Testimonial(id, name, location, text, newActive);
    }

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
