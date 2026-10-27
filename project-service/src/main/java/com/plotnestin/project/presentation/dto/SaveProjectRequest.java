
package com.plotnestin.project.presentation.dto;

import com.plotnestin.project.domain.model.ProjectCategory;
import com.plotnestin.project.domain.model.ProjectStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;

public record SaveProjectRequest(

        @NotBlank(message = "Please enter the project name")
        @Size(min = 2, max = 150, message = "Name must be 2 to 150 characters")
        String name,

        // Khaali chhodo to naam se apne aap ban jaayega
        @Size(max = 160, message = "Slug is too long")
        @Pattern(regexp = "^$|^[a-z0-9]+(-[a-z0-9]+)*$", message = "Slug can have only small letters, numbers and hyphens")
        String slug,

        @NotNull(message = "Please select the status")
        ProjectStatus status,

        @NotNull(message = "Please enter the price")
        @Min(value = 1, message = "Price must be greater than 0")
        Integer pricePerSqYd,

        @Size(max = 100, message = "Area is too long")
        String area,

        @Size(max = 255, message = "Location is too long")
        String location,

        ProjectCategory category,

        @Size(max = 40, message = "Badge is too long")
        String badge,

        Boolean featured,

        @Size(max = 255, message = "Tagline is too long")
        String tagline,

        @Size(max = 5000, message = "Description is too long")
        String description,

        @Size(max = 255, message = "Hero image path is too long")
        String heroImage,

        List<@Size(max = 255, message = "Image path is too long") String> images,

        @Size(max = 255, message = "Security info is too long")
        String securityInfo,

        @Size(max = 255, message = "Title info is too long")
        String titleInfo) {
}
