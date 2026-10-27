
package com.plotnestin.project.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SaveTestimonialRequest(

        @NotBlank(message = "Please enter the name")
        @Size(min = 2, max = 100, message = "Name must be 2 to 100 characters")
        String name,

        @Size(max = 100, message = "Location is too long")
        String location,

        @NotBlank(message = "Please enter the testimonial")
        @Size(min = 10, max = 2000, message = "Testimonial must be 10 to 2000 characters")
        String text) {
}
