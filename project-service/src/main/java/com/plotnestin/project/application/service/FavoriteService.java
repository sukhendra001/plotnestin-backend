
package com.plotnestin.project.application.service;

import com.plotnestin.project.domain.exception.ResourceNotFoundException;
import com.plotnestin.project.domain.model.Project;
import com.plotnestin.project.domain.repository.FavoriteRepository;
import com.plotnestin.project.domain.repository.ProjectRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final ProjectRepository projectRepository;

    public FavoriteService(FavoriteRepository favoriteRepository, ProjectRepository projectRepository) {
        this.favoriteRepository = favoriteRepository;
        this.projectRepository = projectRepository;
    }

    @Transactional(readOnly = true)
    public List<Project> getFavoriteProjects(Long userId) {
        List<Long> projectIds = favoriteRepository.findProjectIdsByUser(userId);
        List<Project> result = new ArrayList<>();
        if (projectIds.isEmpty()) {
            return result;
        }

        Map<Long, Project> projectById = new HashMap<>();
        for (Project project : projectRepository.findActiveByIds(projectIds)) {
            projectById.put(project.id(), project);
        }

        // Favorite jis order mein jode the, usi order mein wapas do
        for (Long projectId : projectIds) {
            Project project = projectById.get(projectId);
            if (project != null) {
                result.add(project);
            }
        }
        return result;
    }

    @Transactional
    public void addFavorite(Long userId, Long projectId) {
        projectRepository.findActiveById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        // Pehle se favorite ho to kuch nahi karna (dobara dabane par error nahi aana chahiye)
        if (!favoriteRepository.exists(userId, projectId)) {
            favoriteRepository.add(userId, projectId);
        }
    }

    @Transactional
    public void removeFavorite(Long userId, Long projectId) {
        favoriteRepository.remove(userId, projectId);
    }
}
