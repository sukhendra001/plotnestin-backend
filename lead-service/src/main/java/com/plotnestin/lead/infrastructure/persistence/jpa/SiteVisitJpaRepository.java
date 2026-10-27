
package com.plotnestin.lead.infrastructure.persistence.jpa;

import com.plotnestin.lead.domain.model.SiteVisitStatus;
import com.plotnestin.lead.infrastructure.persistence.entity.SiteVisitEntity;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SiteVisitJpaRepository extends JpaRepository<SiteVisitEntity, Long> {

    List<SiteVisitEntity> findByUserIdOrderByVisitDateDescVisitTimeDesc(Long userId);

    Optional<SiteVisitEntity> findByIdAndUserId(Long id, Long userId);

    boolean existsByUserIdAndProjectIdAndVisitDateAndStatusNot(
            Long userId, Long projectId, LocalDate visitDate, SiteVisitStatus status);

    Page<SiteVisitEntity> findAllByOrderByIdDesc(Pageable pageable);

    Page<SiteVisitEntity> findByStatusOrderByIdDesc(SiteVisitStatus status, Pageable pageable);
}
