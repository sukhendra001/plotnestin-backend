
package com.plotnestin.project.domain.repository;

import com.plotnestin.project.domain.model.Testimonial;
import java.util.List;

public interface TestimonialRepository {

    List<Testimonial> findAllActive();
}
