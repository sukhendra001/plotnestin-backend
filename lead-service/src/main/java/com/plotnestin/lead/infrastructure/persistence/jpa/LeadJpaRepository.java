
package com.plotnestin.lead.infrastructure.persistence.jpa;

import com.plotnestin.lead.infrastructure.persistence.entity.LeadEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeadJpaRepository extends JpaRepository<LeadEntity, Long> {
}
