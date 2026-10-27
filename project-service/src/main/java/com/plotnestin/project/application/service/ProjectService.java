
package com.plotnestin.project.application.service;

import com.plotnestin.project.domain.exception.ResourceNotFoundException;
import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.domain.model.ProjectStatus;
import com.plotnestin.project.domain.repository.ProjectRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> getProjects(ProjectStatus status, Boolean featured) {
        return projectRepository.findActive(status, featured);
    }

    public Project getProjectBySlug(String slug) {
        return projectRepository.findActiveBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
    }

    public Project getProjectById(Long id) {
        return projectRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
    }
}
