
package com.plotnestin.lead.infrastructure.persistence.adapter;

import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.domain.repository.LeadRepository;
import com.plotnestin.lead.infrastructure.persistence.jpa.LeadJpaRepository;
import com.plotnestin.lead.infrastructure.persistence.mapper.LeadEntityMapper;
import org.springframework.stereotype.Repository;

@Repository
public class LeadRepositoryAdapter implements LeadRepository {

    private final LeadJpaRepository leadJpaRepository;

    public LeadRepositoryAdapter(LeadJpaRepository leadJpaRepository) {
        this.leadJpaRepository = leadJpaRepository;
    }

    @Override
    public Lead save(Lead lead) {
        var entity = LeadEntityMapper.toEntity(lead);
        var savedEntity = leadJpaRepository.save(entity);
        return LeadEntityMapper.toDomain(savedEntity);
    }
}
