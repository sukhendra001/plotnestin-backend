
package com.plotnestin.lead.presentation.dto;

import com.plotnestin.lead.domain.model.LeadSource;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateLeadRequest(

        @NotBlank
        @Size(min = 2, max = 60)
        String name,

        @NotNull
        @Pattern(regexp = "^[6-9]\\d{9}$")
        String mobile,

        @Email
        @Size(max = 255)
        String email,

        @Size(max = 500)
        String message,

        Long projectId,

        @NotNull
        LeadSource source
) {
}
