
package com.plotnestin.project.domain.model;

import com.plotnestin.project.domain.exception.BadRequestException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public record Project(
        Long id,
        String name,
        String slug,
        ProjectStatus status,
        int pricePerSqYd,
        String area,
        String location,
        ProjectCategory category,
        String badge,
        boolean featured,
        String tagline,
        String description,
        String heroImage,
        List<String> images,
        String securityInfo,
        String titleInfo,
        boolean active) {

    private static final Pattern SLUG_PATTERN = Pattern.compile("^[a-z0-9]+(-[a-z0-9]+)*$");

    // Admin ke form se naya ya badla hua project banata hai. Business rules yahin check hote hain.
    public static Project create(
            Long id,
            String name,
            String slug,
            ProjectStatus status,
            Integer pricePerSqYd,
            String area,
            String location,
            ProjectCategory category,
            String badge,
            Boolean featured,
            String tagline,
            String description,
            String heroImage,
            List<String> images,
            String securityInfo,
            String titleInfo,
            boolean active) {

        String cleanName = clean(name);
        if (cleanName == null || cleanName.length() < 2) {
            throw new BadRequestException("Project name must be at least 2 characters");
        }
        if (status == null) {
            throw new BadRequestException("Project status is required");
        }
        if (pricePerSqYd == null || pricePerSqYd <= 0) {
            throw new BadRequestException("Price must be greater than 0");
        }

        // Slug na diya ho to naam se bana lo
        String cleanSlug = clean(slug);
        if (cleanSlug == null) {
            cleanSlug = slugFrom(cleanName);
        }
        cleanSlug = cleanSlug.toLowerCase();
        if (!SLUG_PATTERN.matcher(cleanSlug).matches()) {
            throw new BadRequestException("Slug can have only small letters, numbers and hyphens");
        }

        String cleanHero = clean(heroImage);
        List<String> cleanImages = new ArrayList<>();
        if (images != null) {
            for (String image : images) {
                String cleanImage = clean(image);
                if (cleanImage != null) {
                    cleanImages.add(cleanImage);
                }
            }
        }
        // Gallery khaali ho to hero image ko hi gallery ki pehli image bana do
        if (cleanImages.isEmpty() && cleanHero != null) {
            cleanImages.add(cleanHero);
        }

        return new Project(
                id, cleanName, cleanSlug, status, pricePerSqYd,
                clean(area), clean(location), category, clean(badge), featured != null && featured,
                clean(tagline), clean(description), cleanHero, cleanImages,
                clean(securityInfo), clean(titleInfo), active);
    }

    public Project withActive(boolean newActive) {
        return new Project(
                id, name, slug, status, pricePerSqYd, area, location, category, badge, featured,
                tagline, description, heroImage, images, securityInfo, titleInfo, newActive);
    }

    // "Sunrise Meadows Phase 1" -> "sunrise-meadows-phase-1"
    public static String slugFrom(String name) {
        String slug = name.toLowerCase().replaceAll("[^a-z0-9]+", "-");
        return slug.replaceAll("^-+|-+$", "");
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
