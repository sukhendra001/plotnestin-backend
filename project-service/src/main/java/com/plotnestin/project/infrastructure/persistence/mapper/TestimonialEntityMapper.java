
package com.plotnestin.project.infrastructure.persistence.mapper;

import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.infrastructure.persistence.entity.TestimonialEntity;

public class TestimonialEntityMapper {

    public static Testimonial toDomain(TestimonialEntity entity) {
        return new Testimonial(entity.getId(), entity.getName(), entity.getLocation(), entity.getText());
    }
}
