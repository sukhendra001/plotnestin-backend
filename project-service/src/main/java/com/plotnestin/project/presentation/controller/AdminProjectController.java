
package com.plotnestin.project.presentation.controller;

import com.plotnestin.project.application.service.AdminProjectService;
import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.presentation.dto.ActiveRequest;
import com.plotnestin.project.presentation.dto.AdminProjectResponse;
import com.plotnestin.project.presentation.dto.SaveProjectRequest;
import com.plotnestin.project.presentation.mapper.AdminProjectApiMapper;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Sirf ADMIN (SecurityConfig ka /api/admin/** rule)
@RestController
@RequestMapping("/api/admin/projects")
public class AdminProjectController {

    private final AdminProjectService adminProjectService;

    public AdminProjectController(AdminProjectService adminProjectService) {
        this.adminProjectService = adminProjectService;
    }

    @GetMapping
    public List<AdminProjectResponse> getAll() {
        List<AdminProjectResponse> responses = new ArrayList<>();
        for (Project project : adminProjectService.getAll()) {
            responses.add(AdminProjectApiMapper.toResponse(project));
        }
        return responses;
    }

    @GetMapping("/{id}")
    public AdminProjectResponse getById(@PathVariable("id") Long id) {
        return AdminProjectApiMapper.toResponse(adminProjectService.getById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdminProjectResponse create(@Valid @RequestBody SaveProjectRequest request) {
        Project project = adminProjectService.create(AdminProjectApiMapper.toCommand(request));
        return AdminProjectApiMapper.toResponse(project);
    }

    @PutMapping("/{id}")
    public AdminProjectResponse update(@PathVariable("id") Long id, @Valid @RequestBody SaveProjectRequest request) {
        Project project = adminProjectService.update(id, AdminProjectApiMapper.toCommand(request));
        return AdminProjectApiMapper.toResponse(project);
    }

    // active = false karne par project website se hat jaata hai (delete nahi hota)
    @PatchMapping("/{id}/active")
    public AdminProjectResponse setActive(@PathVariable("id") Long id, @Valid @RequestBody ActiveRequest request) {
        Project project = adminProjectService.setActive(id, request.active());
        return AdminProjectApiMapper.toResponse(project);
    }
}
