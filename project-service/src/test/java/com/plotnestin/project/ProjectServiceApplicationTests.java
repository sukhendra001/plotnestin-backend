package com.plotnestin.project;

import com.plotnestin.project.infrastructure.persistence.jpa.ProjectJpaRepository;
import com.plotnestin.project.infrastructure.persistence.jpa.TestimonialJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest(properties = {
		"spring.autoconfigure.exclude=org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration",
			"eureka.client.enabled=false"
})
class ProjectServiceApplicationTests {

	@MockitoBean
	private ProjectJpaRepository projectJpaRepository;

	@MockitoBean
	private TestimonialJpaRepository testimonialJpaRepository;

	@Test
	void contextLoads() {
	}

}
