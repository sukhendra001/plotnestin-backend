
package com.plotnestin.project.presentation.mapper;

import com.plotnestin.project.application.command.SaveProjectCommand;
import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.presentation.dto.AdminProjectResponse;
import com.plotnestin.project.presentation.dto.SaveProjectRequest;

public class AdminProjectApiMapper {

    public static SaveProjectCommand toCommand(SaveProjectRequest request) {
        return new SaveProjectCommand(
                request.name(),
                request.slug(),
                request.status(),
                request.pricePerSqYd(),
                request.area(),
                request.location(),
                request.category(),
                request.badge(),
                request.featured(),
                request.tagline(),
                request.description(),
                request.heroImage(),
                request.images(),
                request.securityInfo(),
                request.titleInfo());
    }

    public static AdminProjectResponse toResponse(Project project) {
        return new AdminProjectResponse(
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
                project.titleInfo(),
                project.active());
    }
}
