
package com.plotnestin.project.presentation.dto;

import com.plotnestin.project.domain.model.ProjectCategory;
import com.plotnestin.project.domain.model.ProjectStatus;
import java.util.List;

public record AdminProjectResponse(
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
