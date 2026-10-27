package com.plotnestin.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @NotBlank(message = "Please enter your email")
    private String email;

    @NotBlank(message = "Please enter your password")
    private String password;
}
