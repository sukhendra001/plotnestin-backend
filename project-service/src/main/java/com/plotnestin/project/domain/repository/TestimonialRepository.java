
package com.plotnestin.project.domain.repository;

import com.plotnestin.project.domain.model.Testimonial;
import java.util.List;
import java.util.Optional;

public interface TestimonialRepository {

    List<Testimonial> findAllActive();

    // Admin ke liye
    List<Testimonial> findAll();

    Optional<Testimonial> findById(Long id);

    Testimonial save(Testimonial testimonial);
}
