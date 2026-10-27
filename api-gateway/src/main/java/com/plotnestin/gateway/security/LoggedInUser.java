package com.plotnestin.gateway.security;

// Token se nikli hui user ki jaankari
public record LoggedInUser(Long id, String email, String role) {
}
