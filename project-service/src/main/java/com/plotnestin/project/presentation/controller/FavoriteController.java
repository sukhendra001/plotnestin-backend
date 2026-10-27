
package com.plotnestin.project.presentation.controller;

import com.plotnestin.project.application.security.LoggedInUser;
import com.plotnestin.project.application.service.FavoriteService;
import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.presentation.dto.ProjectResponse;
import com.plotnestin.project.presentation.mapper.ProjectApiMapper;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Ye saari APIs login ke bina nahi chalti (SecurityConfig ka anyRequest().authenticated())
@RestController
@RequestMapping("/api/me/favorites")
public class FavoriteController {

    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @GetMapping
    public List<ProjectResponse> getMyFavorites(@AuthenticationPrincipal LoggedInUser user) {
        List<ProjectResponse> responses = new ArrayList<>();
        for (Project project : favoriteService.getFavoriteProjects(user.id())) {
            responses.add(ProjectApiMapper.toResponse(project));
        }
        return responses;
    }

    @PostMapping("/{projectId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void addFavorite(@PathVariable("projectId") Long projectId, @AuthenticationPrincipal LoggedInUser user) {
        favoriteService.addFavorite(user.id(), projectId);
    }

    @DeleteMapping("/{projectId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeFavorite(@PathVariable("projectId") Long projectId, @AuthenticationPrincipal LoggedInUser user) {
        favoriteService.removeFavorite(user.id(), projectId);
    }
}
