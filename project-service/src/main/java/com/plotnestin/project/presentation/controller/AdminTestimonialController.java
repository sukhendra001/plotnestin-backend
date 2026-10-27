
package com.plotnestin.project.presentation.controller;

import com.plotnestin.project.application.service.AdminTestimonialService;
import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.presentation.dto.ActiveRequest;
import com.plotnestin.project.presentation.dto.AdminTestimonialResponse;
import com.plotnestin.project.presentation.dto.SaveTestimonialRequest;
import com.plotnestin.project.presentation.mapper.AdminTestimonialApiMapper;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/testimonials")
public class AdminTestimonialController {

    private final AdminTestimonialService adminTestimonialService;

    public AdminTestimonialController(AdminTestimonialService adminTestimonialService) {
        this.adminTestimonialService = adminTestimonialService;
    }

    @GetMapping
    public List<AdminTestimonialResponse> getAll() {
        List<AdminTestimonialResponse> responses = new ArrayList<>();
        for (Testimonial testimonial : adminTestimonialService.getAll()) {
            responses.add(AdminTestimonialApiMapper.toResponse(testimonial));
        }
        return responses;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AdminTestimonialResponse create(@Valid @RequestBody SaveTestimonialRequest request) {
        Testimonial testimonial = adminTestimonialService.create(AdminTestimonialApiMapper.toCommand(request));
        return AdminTestimonialApiMapper.toResponse(testimonial);
    }

    @PutMapping("/{id}")
    public AdminTestimonialResponse update(
            @PathVariable("id") Long id, @Valid @RequestBody SaveTestimonialRequest request) {
        Testimonial testimonial = adminTestimonialService.update(id, AdminTestimonialApiMapper.toCommand(request));
        return AdminTestimonialApiMapper.toResponse(testimonial);
    }

    @PatchMapping("/{id}/active")
    public AdminTestimonialResponse setActive(
            @PathVariable("id") Long id, @Valid @RequestBody ActiveRequest request) {
        Testimonial testimonial = adminTestimonialService.setActive(id, request.active());
        return AdminTestimonialApiMapper.toResponse(testimonial);
    }
}
