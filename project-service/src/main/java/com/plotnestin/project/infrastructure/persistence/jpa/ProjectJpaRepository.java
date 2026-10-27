package com.plotnestin.project.infrastructure.persistence.jpa;

import com.plotnestin.project.domain.model.ProjectStatus;
import com.plotnestin.project.infrastructure.persistence.entity.ProjectEntity;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectJpaRepository extends JpaRepository<ProjectEntity, Long> {

    @EntityGraph(attributePaths = "images")
    List<ProjectEntity> findByActiveTrueOrderByIdAsc();

    @EntityGraph(attributePaths = "images")
    List<ProjectEntity> findByActiveTrueAndStatusOrderByIdAsc(ProjectStatus status);

    @EntityGraph(attributePaths = "images")
    List<ProjectEntity> findByActiveTrueAndFeaturedOrderByIdAsc(boolean featured);

    @EntityGraph(attributePaths = "images")
    List<ProjectEntity> findByActiveTrueAndStatusAndFeaturedOrderByIdAsc(ProjectStatus status, boolean featured);

    @EntityGraph(attributePaths = "images")
    Optional<ProjectEntity> findBySlugAndActiveTrue(String slug);

    @EntityGraph(attributePaths = "images")
    Optional<ProjectEntity> findByIdAndActiveTrue(Long id);

    @EntityGraph(attributePaths = "images")
    List<ProjectEntity> findByIdInAndActiveTrue(Collection<Long> ids);

    // Admin ke liye (active aur inactive dono)
    @EntityGraph(attributePaths = "images")
    List<ProjectEntity> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = "images")
    Optional<ProjectEntity> findWithImagesById(Long id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, Long id);
}