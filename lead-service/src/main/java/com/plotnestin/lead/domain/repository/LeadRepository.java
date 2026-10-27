
package com.plotnestin.lead.domain.repository;

import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.domain.model.LeadStatus;
import com.plotnestin.lead.domain.model.PageResult;
import java.util.List;
import java.util.Optional;

public interface LeadRepository {

    // id null ho to nayi lead, warna purani update hoti hai
    Lead save(Lead lead);

    // Sabse nayi enquiry sabse pehle
    List<Lead> findByUserId(Long userId);

    // Admin ke liye: status null ho to saari leads. page 0 se shuru.
    PageResult<Lead> findPage(LeadStatus status, int page, int size);

    Optional<Lead> findById(Long id);
}
