
package com.plotnestin.project;

import com.plotnestin.project.infrastructure.persistence.jpa.FavoriteJpaRepository;
import com.plotnestin.project.infrastructure.persistence.jpa.ProjectJpaRepository;
import com.plotnestin.project.infrastructure.persistence.jpa.TestimonialJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

// Is test ko database, Config Server ya Eureka ki zarurat nahi
@SpringBootTest(properties = {
		"spring.autoconfigure.exclude=org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration",
		"spring.cloud.config.enabled=false",
		"spring.config.import=optional:configserver:",
		"eureka.client.enabled=false",
		"app.jwt.secret=cGxvdG5lc3Rpbi10ZXN0LXNlY3JldC1rZXktYXQtbGVhc3QtMzItYnl0ZXMtbG9uZw=="
})
class ProjectServiceApplicationTests {

	@MockitoBean
	private ProjectJpaRepository projectJpaRepository;

	@MockitoBean
	private TestimonialJpaRepository testimonialJpaRepository;

	@MockitoBean
	private FavoriteJpaRepository favoriteJpaRepository;

	@Test
	void contextLoads() {
	}
}
