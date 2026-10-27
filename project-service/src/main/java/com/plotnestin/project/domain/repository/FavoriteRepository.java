
package com.plotnestin.project.domain.repository;

import java.util.List;

public interface FavoriteRepository {

    boolean exists(Long userId, Long projectId);

    void add(Long userId, Long projectId);

    void remove(Long userId, Long projectId);

    // Sabse naya favorite sabse pehle
    List<Long> findProjectIdsByUser(Long userId);
}
