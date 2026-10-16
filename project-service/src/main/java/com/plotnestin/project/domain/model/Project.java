
package com.plotnestin.project.domain.model;

import java.util.List;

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
}
