
package com.plotnestin.project.presentation.mapper;

import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.presentation.dto.ProjectResponse;

public class ProjectApiMapper {

    public static ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.id(),
                project.name(),
                project.slug(),
                project.status(),
                project.pricePerSqYd(),
                project.area(),
                project.location(),
                project.category(),
                project.badge(),
                project.featured(),
                project.tagline(),
                project.description(),
                project.heroImage(),
                project.images(),
                project.securityInfo(),
                project.titleInfo());
    }
}
