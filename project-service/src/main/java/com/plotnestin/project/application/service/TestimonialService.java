
package com.plotnestin.project.application.service;

import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.domain.repository.TestimonialRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TestimonialService {

    private final TestimonialRepository testimonialRepository;

    public TestimonialService(TestimonialRepository testimonialRepository) {
        this.testimonialRepository = testimonialRepository;
    }

    public List<Testimonial> getActiveTestimonials() {
        return testimonialRepository.findAllActive();
    }
}
