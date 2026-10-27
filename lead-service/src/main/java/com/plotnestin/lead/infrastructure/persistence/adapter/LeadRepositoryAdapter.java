package com.plotnestin.lead.infrastructure.persistence.adapter;

import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.domain.model.LeadStatus;
import com.plotnestin.lead.domain.model.PageResult;
import com.plotnestin.lead.domain.repository.LeadRepository;
import com.plotnestin.lead.infrastructure.persistence.entity.LeadEntity;
import com.plotnestin.lead.infrastructure.persistence.jpa.LeadJpaRepository;
import com.plotnestin.lead.infrastructure.persistence.mapper.LeadEntityMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class LeadRepositoryAdapter implements LeadRepository {

    private final LeadJpaRepository jpaRepository;

    public LeadRepositoryAdapter(LeadJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Lead save(Lead lead) {
        LeadEntity entity = LeadEntityMapper.toEntity(lead);
        LeadEntity savedEntity = jpaRepository.save(entity);
        return LeadEntityMapper.toDomain(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Lead> findByUserId(Long userId) {
        return toLeads(jpaRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<Lead> findPage(LeadStatus status, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);

        Page<LeadEntity> result;
        if (status == null) {
            result = jpaRepository.findAllByOrderByCreatedAtDesc(pageRequest);
        } else {
            result = jpaRepository.findByStatusOrderByCreatedAtDesc(status, pageRequest);
        }

        return new PageResult<>(
                toLeads(result.getContent()), page, size, result.getTotalElements(), result.getTotalPages());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Lead> findById(Long id) {
        return jpaRepository.findById(id).map(LeadEntityMapper::toDomain);
    }

    private List<Lead> toLeads(List<LeadEntity> entities) {
        List<Lead> leads = new ArrayList<>();
        for (LeadEntity entity : entities) {
            leads.add(LeadEntityMapper.toDomain(entity));
        }
        return leads;
    }
}