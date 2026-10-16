
package com.plotnestin.project.infrastructure.persistence.entity;

import com.plotnestin.project.domain.model.ProjectCategory;
import com.plotnestin.project.domain.model.ProjectStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor
public class ProjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String slug;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status;

    @Column(name = "price_per_sq_yd", nullable = false)
    private int pricePerSqYd;

    private String area;

    private String location;

    @Enumerated(EnumType.STRING)
    private ProjectCategory category;

    private String badge;

    @Column(nullable = false)
    private boolean featured;

    private String tagline;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "hero_image")
    private String heroImage;

    @Column(name = "security_info")
    private String securityInfo;

    @Column(name = "title_info")
    private String titleInfo;

    @Column(name = "is_active", nullable = false)
    private boolean active;

    @OneToMany(mappedBy = "project")
    @OrderBy("sortOrder ASC")
    private List<ProjectImageEntity> images = new ArrayList<>();
}
