
package com.plotnestin.lead.domain.repository;

import com.plotnestin.lead.domain.model.PageResult;
import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.domain.model.SiteVisitStatus;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SiteVisitRepository {

    SiteVisit save(SiteVisit visit);

    // Nayi date pehle
    List<SiteVisit> findByUserId(Long userId);

    Optional<SiteVisit> findByIdAndUserId(Long id, Long userId);

    // Is user ki, is project ki, is date par cancelled ke alawa koi visit hai?
    boolean existsActive(Long userId, Long projectId, LocalDate visitDate);

    // Admin ke liye: status null ho to saari visits. Nayi booking pehle.
    PageResult<SiteVisit> findPage(SiteVisitStatus status, int page, int size);

    Optional<SiteVisit> findById(Long id);
}
