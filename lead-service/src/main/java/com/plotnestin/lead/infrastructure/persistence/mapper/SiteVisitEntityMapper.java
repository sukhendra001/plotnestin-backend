package com.plotnestin.lead.infrastructure.persistence.mapper;

import com.plotnestin.lead.domain.model.SiteVisit;
import com.plotnestin.lead.infrastructure.persistence.entity.SiteVisitEntity;

public class SiteVisitEntityMapper {

    public static SiteVisitEntity toEntity(SiteVisit visit) {
        SiteVisitEntity entity = new SiteVisitEntity();
        entity.setId(visit.id());
        entity.setUserId(visit.userId());
        entity.setVisitorName(visit.visitorName());
        entity.setVisitorEmail(visit.visitorEmail());
        entity.setVisitorMobile(visit.visitorMobile());
        entity.setProjectId(visit.projectId());
        entity.setProjectName(visit.projectName());
        entity.setProjectSlug(visit.projectSlug());
        entity.setVisitDate(visit.visitDate());
        entity.setVisitTime(visit.visitTime());
        entity.setNote(visit.note());
        entity.setStatus(visit.status());
        entity.setCreatedAt(visit.createdAt());
        return entity;
    }

    public static SiteVisit toDomain(SiteVisitEntity entity) {
        return new SiteVisit(
                entity.getId(),
                entity.getUserId(),
                entity.getVisitorName(),
                entity.getVisitorEmail(),
                entity.getVisitorMobile(),
                entity.getProjectId(),
                entity.getProjectName(),
                entity.getProjectSlug(),
                entity.getVisitDate(),
                entity.getVisitTime(),
                entity.getNote(),
                entity.getStatus(),
                entity.getCreatedAt());
    }
}