package com.sairaj.expense.tracker.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.UUID;

/**
 * Validates JWTs issued by the authentication service.
 * Token generation is intentionally not part of this service.
 */
@Component
public class JwtService {

    @Value("${security.jwt.secret}")
    private String SECRET;

    public Key getKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public UUID extractUserId(String token){
        return UUID.fromString(extractAllClaims(token).getSubject());
    }

    public boolean isTokenExpired(String token){
        return extractExpirationDate(token).before(new Date());
    }

    public Date extractExpirationDate(String token){
        return extractAllClaims(token).getExpiration();
    }

    public Claims extractAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean validateToken(String token){
        return !isTokenExpired(token);
    }
}
