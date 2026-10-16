
package com.plotnestin.project.domain.repository;

import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.domain.model.ProjectStatus;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository {

    List<Project> findActive(ProjectStatus status, Boolean featured);

    Optional<Project> findActiveBySlug(String slug);
}
