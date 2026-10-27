
package com.plotnestin.project.infrastructure.persistence.jpa;

import com.plotnestin.project.infrastructure.persistence.entity.FavoriteEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoriteJpaRepository extends JpaRepository<FavoriteEntity, Long> {

    boolean existsByUserIdAndProjectId(Long userId, Long projectId);

    List<FavoriteEntity> findByUserIdOrderByCreatedAtDesc(Long userId);

    void deleteByUserIdAndProjectId(Long userId, Long projectId);
}
