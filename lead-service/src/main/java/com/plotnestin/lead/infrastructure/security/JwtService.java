
package com.plotnestin.lead.infrastructure.security;

import com.plotnestin.lead.application.security.LoggedInUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

// Ye service sirf token padhti hai (token auth-service banata hai).
// Secret wahi hona chahiye jo auth-service aur gateway mein hai.
@Service
public class JwtService {

    private final SecretKey signingKey;

    public JwtService(@Value("${app.jwt.secret}") String secret) {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        if (keyBytes.length < 32) {
            throw new IllegalStateException("JWT_SECRET must be at least 32 bytes (Base64 encoded)");
        }
        this.signingKey = Keys.hmacShaKeyFor(keyBytes);
    }

    // Signature galat ya token expire ho to exception aati hai
    public LoggedInUser readToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        Long userId = claims.get("userId", Number.class).longValue();
        String role = claims.get("role", String.class);
        String name = claims.get("name", String.class);
        String mobile = claims.get("mobile", String.class);
        return new LoggedInUser(userId, claims.getSubject(), role, name, mobile);
    }
}
