
package com.plotnestin.lead.presentation.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalTime;

public record CreateSiteVisitRequest(

        @NotNull(message = "Please select a project")
        Long projectId,

        @NotNull(message = "Please choose a visit date")
        LocalDate visitDate,

        @NotNull(message = "Please choose a visit time")
        LocalTime visitTime,

        @Size(max = 500, message = "Note must be 500 characters or less")
        String note) {
}
