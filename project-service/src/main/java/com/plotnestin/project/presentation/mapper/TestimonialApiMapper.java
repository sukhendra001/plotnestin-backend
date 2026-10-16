
package com.plotnestin.project.presentation.mapper;

import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.presentation.dto.TestimonialResponse;

public class TestimonialApiMapper {

    public static TestimonialResponse toResponse(Testimonial testimonial) {
        return new TestimonialResponse(
                testimonial.id(), testimonial.name(), testimonial.location(), testimonial.text());
    }
}
