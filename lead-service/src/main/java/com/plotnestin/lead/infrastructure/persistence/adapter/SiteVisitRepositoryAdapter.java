
package com.plotnestin.lead.infrastructure.persistence.adapter;

import com.plotnestin.lead.domain.model.PageResult;
import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.domain.model.SiteVisitStatus;
import com.plotnestin.lead.domain.repository.SiteVisitRepository;
import com.plotnestin.lead.infrastructure.persistence.entity.SiteVisitEntity;
import com.plotnestin.lead.infrastructure.persistence.jpa.SiteVisitJpaRepository;
import com.plotnestin.lead.infrastructure.persistence.mapper.SiteVisitEntityMapper;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class SiteVisitRepositoryAdapter implements SiteVisitRepository {

    private final SiteVisitJpaRepository jpaRepository;

    public SiteVisitRepositoryAdapter(SiteVisitJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public SiteVisit save(SiteVisit visit) {
        SiteVisitEntity savedEntity = jpaRepository.save(SiteVisitEntityMapper.toEntity(visit));
        return SiteVisitEntityMapper.toDomain(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SiteVisit> findByUserId(Long userId) {
        return toVisits(jpaRepository.findByUserIdOrderByVisitDateDescVisitTimeDesc(userId));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SiteVisit> findByIdAndUserId(Long id, Long userId) {
        return jpaRepository.findByIdAndUserId(id, userId).map(SiteVisitEntityMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsActive(Long userId, Long projectId, LocalDate visitDate) {
        return jpaRepository.existsByUserIdAndProjectIdAndVisitDateAndStatusNot(
                userId, projectId, visitDate, SiteVisitStatus.CANCELLED);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<SiteVisit> findPage(SiteVisitStatus status, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);

        Page<SiteVisitEntity> result;
        if (status == null) {
            result = jpaRepository.findAllByOrderByIdDesc(pageRequest);
        } else {
            result = jpaRepository.findByStatusOrderByIdDesc(status, pageRequest);
        }

        return new PageResult<>(
                toVisits(result.getContent()), page, size, result.getTotalElements(), result.getTotalPages());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SiteVisit> findById(Long id) {
        return jpaRepository.findById(id).map(SiteVisitEntityMapper::toDomain);
    }

    private List<SiteVisit> toVisits(List<SiteVisitEntity> entities) {
        List<SiteVisit> visits = new ArrayList<>();
        for (SiteVisitEntity entity : entities) {
            visits.add(SiteVisitEntityMapper.toDomain(entity));
        }
        return visits;
    }
}
