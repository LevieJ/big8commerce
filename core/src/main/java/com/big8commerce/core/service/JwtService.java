package com.big8commerce.core.service;

import com.big8commerce.model.entity.User;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public interface JwtService {

     String extractUsername(String token);

     <T> T extractClaim(String token, Function<Claims, T> claimsResolver);

     String generateToken(User user, long jwtExpiration);

     String generateToken(Map<String, Object> extraClaims, User user, long jwtExpiration);

     boolean isTokenValid(String token, User user);

}