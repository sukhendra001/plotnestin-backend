
package com.plotnestin.lead;

import com.plotnestin.lead.application.port.ProjectCatalogClient;
import com.plotnestin.lead.infrastructure.persistence.jpa.LeadJpaRepository;
import com.plotnestin.lead.infrastructure.persistence.jpa.SiteVisitJpaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

// Is test ko database, Config Server, Eureka ya project-service ki zarurat nahi
@SpringBootTest(properties = {
        "spring.autoconfigure.exclude=org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration",
        "spring.cloud.config.enabled=false",
        "spring.config.import=optional:configserver:",
        "eureka.client.enabled=false",
        "app.jwt.secret=cGxvdG5lc3Rpbi10ZXN0LXNlY3JldC1rZXktYXQtbGVhc3QtMzItYnl0ZXMtbG9uZw=="
})
class LeadServiceApplicationTests {

    @MockitoBean
    private LeadJpaRepository leadJpaRepository;

    @MockitoBean
    private SiteVisitJpaRepository siteVisitJpaRepository;

    @MockitoBean
    private ProjectCatalogClient projectCatalogClient;

    @Test
    void contextLoads() {
    }
}
