package com.plotnestin.project.application.security;

// Token se nikli hui user ki jaankari. Controller mein @AuthenticationPrincipal se milti hai.
public record LoggedInUser(Long id, String email, String role) {
}
