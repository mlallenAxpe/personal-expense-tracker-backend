package com.expensetracker.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {
    private SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();

    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        Long now = System.currentTimeMillis();
        return Jwts.builder().claims(claims).subject(username).issuedAt(new Date(now))
                .expiration(new Date(now + 1000 * 60 * 60 * 10))
                .signWith(SECRET_KEY).compact();
    }
    private Claims extractAllClaims(String token) {
        return Jwts.parser().verifyWith(SECRET_KEY).build().parseSignedClaims(token).getPayload();
    }
    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
    public boolean validateToken(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }

}
