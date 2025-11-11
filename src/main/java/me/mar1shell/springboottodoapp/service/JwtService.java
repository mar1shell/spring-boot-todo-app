package me.mar1shell.springboottodoapp.service;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

public interface JwtService {
    Key getSigningKey();
    long getExpirationTime();

    String extractUsername(String token);
    Date extractExpiration(String token);
    <T> T extractClaim(String token, Function<Claims, T> claimsResolver);
    Claims extractAllClaims(String token);

    String generateToken(UserDetails userDetails);
    String generateToken(UserDetails userDetails, Map<String, Object> claims);
    String buildToken(UserDetails userDetails, Map<String, Object> claims, long expiration);

    boolean isTokenValid(String token, UserDetails userDetails);
    boolean isTokenExpired(String token);
}
