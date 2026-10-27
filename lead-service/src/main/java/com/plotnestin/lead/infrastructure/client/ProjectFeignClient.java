
package com.plotnestin.lead.infrastructure.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// "project-service" naam se Eureka address dhundhta hai
@FeignClient(name = "project-service")
public interface ProjectFeignClient {

    @GetMapping("/api/projects/by-id/{id}")
    ProjectSummaryResponse getProjectById(@PathVariable("id") Long id);
}
