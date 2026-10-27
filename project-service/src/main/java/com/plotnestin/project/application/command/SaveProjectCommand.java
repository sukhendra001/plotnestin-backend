
package com.plotnestin.project.application.command;

import com.plotnestin.project.domain.model.ProjectCategory;
import com.plotnestin.project.domain.model.ProjectStatus;
import java.util.List;

public record SaveProjectCommand(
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
        String titleInfo) {
}
