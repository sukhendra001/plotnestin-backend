
package com.plotnestin.project.presentation.controller;

import com.plotnestin.project.application.service.TestimonialService;
import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.presentation.dto.TestimonialResponse;
import com.plotnestin.project.presentation.mapper.TestimonialApiMapper;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/testimonials")
public class TestimonialController {

    private final TestimonialService testimonialService;

    public TestimonialController(TestimonialService testimonialService) {
        this.testimonialService = testimonialService;
    }

    @GetMapping
    public List<TestimonialResponse> getTestimonials() {
        List<TestimonialResponse> responses = new ArrayList<>();
        for (Testimonial testimonial : testimonialService.getActiveTestimonials()) {
            responses.add(TestimonialApiMapper.toResponse(testimonial));
        }
        return responses;
    }
}
