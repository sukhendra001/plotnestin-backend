
package com.plotnestin.project.infrastructure.persistence.adapter;

import com.plotnestin.project.domain.exception.ResourceNotFoundException;
import com.plotnestin.project.domain.model.Testimonial;
import com.plotnestin.project.domain.repository.TestimonialRepository;
import com.plotnestin.project.infrastructure.persistence.entity.TestimonialEntity;
import com.plotnestin.project.infrastructure.persistence.jpa.TestimonialJpaRepository;
import com.plotnestin.project.infrastructure.persistence.mapper.TestimonialEntityMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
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
        return toTestimonials(jpaRepository.findByActiveTrueOrderByIdAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Testimonial> findAll() {
        return toTestimonials(jpaRepository.findAllByOrderByIdAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Testimonial> findById(Long id) {
        return jpaRepository.findById(id).map(TestimonialEntityMapper::toDomain);
    }

    @Override
    @Transactional
    public Testimonial save(Testimonial testimonial) {
        TestimonialEntity entity;
        if (testimonial.id() == null) {
            entity = new TestimonialEntity();
        } else {
            entity = jpaRepository.findById(testimonial.id())
                    .orElseThrow(() -> new ResourceNotFoundException("Testimonial not found"));
        }

        TestimonialEntityMapper.copyToEntity(testimonial, entity);
        return TestimonialEntityMapper.toDomain(jpaRepository.save(entity));
    }

    private List<Testimonial> toTestimonials(List<TestimonialEntity> entities) {
        List<Testimonial> testimonials = new ArrayList<>();
        for (TestimonialEntity entity : entities) {
            testimonials.add(TestimonialEntityMapper.toDomain(entity));
        }
        return testimonials;
    }
}
