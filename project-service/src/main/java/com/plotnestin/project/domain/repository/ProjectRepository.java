package com.plotnestin.project.domain.repository;

import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.domain.model.ProjectStatus;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository {

    // Website ke liye (sirf active projects)
    List<Project> findActive(ProjectStatus status, Boolean featured);

    Optional<Project> findActiveBySlug(String slug);

    Optional<Project> findActiveById(Long id);

    List<Project> findActiveByIds(List<Long> ids);

    // Admin ke liye (active aur inactive dono)
    List<Project> findAll();

    Optional<Project> findById(Long id);

    // ignoreId: update karte waqt apni hi id chhod ke dekhna hai. Naye project ke liye null.
    boolean slugExists(String slug, Long ignoreId);

    // id null ho to naya banta hai, warna purana update hota hai
    Project save(Project project);
}