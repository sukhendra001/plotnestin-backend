
package com.plotnestin.project.presentation.controller;

import com.plotnestin.project.application.service.ProjectService;
import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.domain.model.ProjectStatus;
import com.plotnestin.project.presentation.dto.ProjectResponse;
import com.plotnestin.project.presentation.mapper.ProjectApiMapper;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public List<ProjectResponse> getProjects(
            @RequestParam(name = "status", required = false) ProjectStatus status,
            @RequestParam(name = "featured", required = false) Boolean featured) {
        List<ProjectResponse> responses = new ArrayList<>();
        for (Project project : projectService.getProjects(status, featured)) {
            responses.add(ProjectApiMapper.toResponse(project));
        }
        return responses;
    }

    @GetMapping("/{slug}")
    public ProjectResponse getProjectBySlug(@PathVariable("slug") String slug) {
        return ProjectApiMapper.toResponse(projectService.getProjectBySlug(slug));
    }

    // lead-service ye API Feign se bulati hai (visit book karte waqt project ka naam laane ke liye)
    @GetMapping("/by-id/{id}")
    public ProjectResponse getProjectById(@PathVariable("id") Long id) {
        return ProjectApiMapper.toResponse(projectService.getProjectById(id));
    }
}
