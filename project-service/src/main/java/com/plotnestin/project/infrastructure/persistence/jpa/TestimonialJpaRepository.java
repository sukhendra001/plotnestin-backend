
package com.plotnestin.project.infrastructure.persistence.jpa;

import com.plotnestin.project.infrastructure.persistence.entity.TestimonialEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestimonialJpaRepository extends JpaRepository<TestimonialEntity, Long> {

    List<TestimonialEntity> findByActiveTrueOrderByIdAsc();

    List<TestimonialEntity> findAllByOrderByIdAsc();
}
