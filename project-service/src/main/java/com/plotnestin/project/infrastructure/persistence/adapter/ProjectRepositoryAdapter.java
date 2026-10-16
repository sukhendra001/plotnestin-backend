
package com.plotnestin.project.infrastructure.persistence.adapter;

import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.domain.model.ProjectStatus;
import com.plotnestin.project.domain.repository.ProjectRepository;
import com.plotnestin.project.infrastructure.persistence.entity.ProjectEntity;
import com.plotnestin.project.infrastructure.persistence.jpa.ProjectJpaRepository;
import com.plotnestin.project.infrastructure.persistence.mapper.ProjectEntityMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class ProjectRepositoryAdapter implements ProjectRepository {

    private final ProjectJpaRepository jpaRepository;

    public ProjectRepositoryAdapter(ProjectJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Project> findActive(ProjectStatus status, Boolean featured) {
        List<ProjectEntity> entities;

        if (status != null && featured != null) {
            entities = jpaRepository.findByActiveTrueAndStatusAndFeaturedOrderByIdAsc(status, featured);
        } else if (status != null) {
            entities = jpaRepository.findByActiveTrueAndStatusOrderByIdAsc(status);
        } else if (featured != null) {
            entities = jpaRepository.findByActiveTrueAndFeaturedOrderByIdAsc(featured);
        } else {
            entities = jpaRepository.findByActiveTrueOrderByIdAsc();
        }

        List<Project> projects = new ArrayList<>();
        for (ProjectEntity entity : entities) {
            projects.add(ProjectEntityMapper.toDomain(entity));
        }
        return projects;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Project> findActiveBySlug(String slug) {
        return jpaRepository.findBySlugAndActiveTrue(slug).map(ProjectEntityMapper::toDomain);
    }
}
