
package com.plotnestin.lead.infrastructure.client;

import com.plotnestin.lead.application.port.ProjectCatalogClient;
import com.plotnestin.lead.application.port.ProjectInfo;
import com.plotnestin.lead.domain.exception.ServiceUnavailableException;
import feign.FeignException;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class FeignProjectCatalogClient implements ProjectCatalogClient {

    private final ProjectFeignClient projectFeignClient;

    public FeignProjectCatalogClient(ProjectFeignClient projectFeignClient) {
        this.projectFeignClient = projectFeignClient;
    }

    @Override
    public Optional<ProjectInfo> findById(Long projectId) {
        try {
            ProjectSummaryResponse response = projectFeignClient.getProjectById(projectId);
            return Optional.of(new ProjectInfo(response.id(), response.name(), response.slug()));
        } catch (FeignException.NotFound e) {
            // Project service ne bola "project nahi mila"
            return Optional.empty();
        } catch (Exception e) {
            // Service band, timeout, ya koi aur dikkat
            throw new ServiceUnavailableException("Project service is not available right now. Please try again.");
        }
    }
}
