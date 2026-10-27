
package com.plotnestin.project.application.service;

import com.plotnestin.project.application.command.SaveProjectCommand;
import com.plotnestin.project.domain.exception.ConflictException;
import com.plotnestin.project.domain.exception.ResourceNotFoundException;
import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.domain.repository.ProjectRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminProjectService {

    private final ProjectRepository projectRepository;

    public AdminProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Transactional(readOnly = true)
    public List<Project> getAll() {
        return projectRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Project getById(Long id) {
        return findOrThrow(id);
    }

    @Transactional
    public Project create(SaveProjectCommand command) {
        Project project = buildProject(null, command, true);

        if (projectRepository.slugExists(project.slug(), null)) {
            throw new ConflictException("A project with this slug already exists");
        }
        return projectRepository.save(project);
    }

    @Transactional
    public Project update(Long id, SaveProjectCommand command) {
        Project existing = findOrThrow(id);
        Project updated = buildProject(id, command, existing.active());

        if (projectRepository.slugExists(updated.slug(), id)) {
            throw new ConflictException("A project with this slug already exists");
        }
        return projectRepository.save(updated);
    }

    @Transactional
    public Project setActive(Long id, boolean active) {
        Project existing = findOrThrow(id);
        return projectRepository.save(existing.withActive(active));
    }

    private Project findOrThrow(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
    }

    private Project buildProject(Long id, SaveProjectCommand command, boolean active) {
        return Project.create(
                id,
                command.name(),
                command.slug(),
                command.status(),
                command.pricePerSqYd(),
                command.area(),
                command.location(),
                command.category(),
                command.badge(),
                command.featured(),
                command.tagline(),
                command.description(),
                command.heroImage(),
                command.images(),
                command.securityInfo(),
                command.titleInfo(),
                active);
    }
}
