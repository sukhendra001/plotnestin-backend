
package com.plotnestin.project.infrastructure.persistence.adapter;

import com.plotnestin.project.domain.repository.FavoriteRepository;
import com.plotnestin.project.infrastructure.persistence.entity.FavoriteEntity;
import com.plotnestin.project.infrastructure.persistence.jpa.FavoriteJpaRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class FavoriteRepositoryAdapter implements FavoriteRepository {

    private final FavoriteJpaRepository jpaRepository;

    public FavoriteRepositoryAdapter(FavoriteJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(Long userId, Long projectId) {
        return jpaRepository.existsByUserIdAndProjectId(userId, projectId);
    }

    @Override
    @Transactional
    public void add(Long userId, Long projectId) {
        FavoriteEntity entity = new FavoriteEntity();
        entity.setUserId(userId);
        entity.setProjectId(projectId);
        jpaRepository.save(entity);
    }

    @Override
    @Transactional
    public void remove(Long userId, Long projectId) {
        jpaRepository.deleteByUserIdAndProjectId(userId, projectId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Long> findProjectIdsByUser(Long userId) {
        List<Long> projectIds = new ArrayList<>();
        for (FavoriteEntity entity : jpaRepository.findByUserIdOrderByCreatedAtDesc(userId)) {
            projectIds.add(entity.getProjectId());
        }
        return projectIds;
    }
}
