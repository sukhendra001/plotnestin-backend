
package com.plotnestin.project.infrastructure.persistence.adapter;

import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.domain.repository.TestimonialRepository;
import com.plotnestin.project.infrastructure.persistence.entity.TestimonialEntity;
import com.plotnestin.project.infrastructure.persistence.jpa.TestimonialJpaRepository;
import com.plotnestin.project.infrastructure.persistence.mapper.TestimonialEntityMapper;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class TestimonialRepositoryAdapter implements TestimonialRepository {

    private final TestimonialJpaRepository jpaRepository;

    public TestimonialRepositoryAdapter(TestimonialJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Testimonial> findAllActive() {
        List<Testimonial> testimonials = new ArrayList<>();
        for (TestimonialEntity entity : jpaRepository.findByActiveTrueOrderByIdAsc()) {
            testimonials.add(TestimonialEntityMapper.toDomain(entity));
        }
        return testimonials;
    }
}
