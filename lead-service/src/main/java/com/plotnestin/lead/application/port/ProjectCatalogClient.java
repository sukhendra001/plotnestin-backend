
package com.plotnestin.lead.application.port;

import java.util.Optional;

public interface ProjectCatalogClient {

    // Project mile to Optional mein, na mile to empty.
    // Project service band ho to ServiceUnavailableException.
    Optional<ProjectInfo> findById(Long projectId);
}
