
package com.plotnestin.lead.infrastructure.persistence.mapper;

import com.plotnestin.lead.domain.model.Lead;
import com.plotnestin.lead.infrastructure.persistence.entity.LeadEntity;

public class LeadEntityMapper {

    public static LeadEntity toEntity(Lead lead) {
        LeadEntity entity = new LeadEntity();
        entity.setId(lead.id());
        entity.setName(lead.name());
        entity.setMobile(lead.mobile());
        entity.setEmail(lead.email());
        entity.setMessage(lead.message());
        entity.setProjectId(lead.projectId());
        entity.setProjectName(lead.projectName());
        entity.setUserId(lead.userId());
        entity.setSource(lead.source());
        entity.setStatus(lead.status());
        entity.setCreatedAt(lead.createdAt());
        return entity;
    }

    public static Lead toDomain(LeadEntity entity) {
        return new Lead(
                entity.getId(),
                entity.getName(),
                entity.getMobile(),
                entity.getEmail(),
                entity.getMessage(),
                entity.getProjectId(),
                entity.getProjectName(),
                entity.getUserId(),
                entity.getSource(),
                entity.getStatus(),
                entity.getCreatedAt());
    }
}
