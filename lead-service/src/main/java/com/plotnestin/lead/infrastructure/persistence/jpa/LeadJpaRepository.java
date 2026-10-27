
package com.plotnestin.lead.infrastructure.persistence.jpa;

import com.plotnestin.lead.domain.model.LeadStatus;
import com.plotnestin.lead.infrastructure.persistence.entity.LeadEntity;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeadJpaRepository extends JpaRepository<LeadEntity, Long> {

    List<LeadEntity> findByUserIdOrderByCreatedAtDesc(Long userId);

    Page<LeadEntity> findAllByOrderByCreatedAtDesc(Pageable pageable);

    Page<LeadEntity> findByStatusOrderByCreatedAtDesc(LeadStatus status, Pageable pageable);
}
