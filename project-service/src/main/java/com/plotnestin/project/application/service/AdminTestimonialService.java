
package com.plotnestin.project.application.service;

import com.plotnestin.project.application.command.SaveTestimonialCommand;
import com.plotnestin.project.domain.exception.ResourceNotFoundException;
import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.domain.repository.TestimonialRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminTestimonialService {

    private final TestimonialRepository testimonialRepository;

    public AdminTestimonialService(TestimonialRepository testimonialRepository) {
        this.testimonialRepository = testimonialRepository;
    }

    @Transactional(readOnly = true)
    public List<Testimonial> getAll() {
        return testimonialRepository.findAll();
    }

    @Transactional
    public Testimonial create(SaveTestimonialCommand command) {
        Testimonial testimonial = Testimonial.create(
                null, command.name(), command.location(), command.text(), true);
        return testimonialRepository.save(testimonial);
    }

    @Transactional
    public Testimonial update(Long id, SaveTestimonialCommand command) {
        Testimonial existing = findOrThrow(id);
        Testimonial updated = Testimonial.create(
                id, command.name(), command.location(), command.text(), existing.active());
        return testimonialRepository.save(updated);
    }

    @Transactional
    public Testimonial setActive(Long id, boolean active) {
        Testimonial existing = findOrThrow(id);
        return testimonialRepository.save(existing.withActive(active));
    }

    private Testimonial findOrThrow(Long id) {
        return testimonialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Testimonial not found"));
    }
}
