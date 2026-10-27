package com.plotnestin.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank(message = "Please enter your name")
    @Size(min = 2, max = 60, message = "Name must be 2 to 60 characters")
    private String name;

    @NotBlank(message = "Please enter your email")
    @Email(message = "Enter a valid email")
    @Size(max = 255, message = "Email is too long")
    private String email;

    // Mobile optional hai, lekin dena ho to sahi hona chahiye
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10-digit mobile number")
    private String mobile;

    @NotBlank(message = "Please enter a password")
    @Size(min = 8, max = 64, message = "Password must be 8 to 64 characters")
    private String password;
}
