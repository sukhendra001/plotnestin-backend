
package com.plotnestin.project.presentation.mapper;

import com.plotnestin.project.application.command.SaveTestimonialCommand;
import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.presentation.dto.AdminTestimonialResponse;
import com.plotnestin.project.presentation.dto.SaveTestimonialRequest;

public class AdminTestimonialApiMapper {

    public static SaveTestimonialCommand toCommand(SaveTestimonialRequest request) {
        return new SaveTestimonialCommand(request.name(), request.location(), request.text());
    }

    public static AdminTestimonialResponse toResponse(Testimonial testimonial) {
        return new AdminTestimonialResponse(
                testimonial.id(),
                testimonial.name(),
                testimonial.location(),
                testimonial.text(),
                testimonial.active());
    }
}
