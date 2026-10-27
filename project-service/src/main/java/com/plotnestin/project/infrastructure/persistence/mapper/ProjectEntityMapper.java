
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

    // Domain project ki saari values entity mein bhar deta hai (naye aur purane dono ke liye)
    public static void copyToEntity(Project project, ProjectEntity entity) {
        entity.setName(project.name());
        entity.setSlug(project.slug());
        entity.setStatus(project.status());
        entity.setPricePerSqYd(project.pricePerSqYd());
        entity.setArea(project.area());
        entity.setLocation(project.location());
        entity.setCategory(project.category());
        entity.setBadge(project.badge());
        entity.setFeatured(project.featured());
        entity.setTagline(project.tagline());
        entity.setDescription(project.description());
        entity.setHeroImage(project.heroImage());
        entity.setSecurityInfo(project.securityInfo());
        entity.setTitleInfo(project.titleInfo());
        entity.setActive(project.active());

        // Images: purani hatao, nayi jodo
        entity.getImages().clear();
        int order = 0;
        for (String imageKey : project.images()) {
            ProjectImageEntity image = new ProjectImageEntity();
            image.setProject(entity);
            image.setImageKey(imageKey);
            image.setSortOrder(order);
            entity.getImages().add(image);
            order++;
        }
    }
}
