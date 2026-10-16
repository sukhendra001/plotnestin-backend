
package com.plotnestin.project.infrastructure.persistence.mapper;

import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.infrastructure.persistence.entity.ProjectEntity;
import com.plotnestin.project.infrastructure.persistence.entity.ProjectImageEntity;
import java.util.ArrayList;
import java.util.List;

public class ProjectEntityMapper {

    public static Project toDomain(ProjectEntity entity) {
        List<String> images = new ArrayList<>();
        for (ProjectImageEntity image : entity.getImages()) {
            images.add(image.getImageKey());
        }

        return new Project(
                entity.getId(),
                entity.getName(),
                entity.getSlug(),
                entity.getStatus(),
                entity.getPricePerSqYd(),
                entity.getArea(),
                entity.getLocation(),
                entity.getCategory(),
                entity.getBadge(),
                entity.isFeatured(),
                entity.getTagline(),
                entity.getDescription(),
                entity.getHeroImage(),
                images,
                entity.getSecurityInfo(),
                entity.getTitleInfo(),
                entity.isActive());
    }
}
