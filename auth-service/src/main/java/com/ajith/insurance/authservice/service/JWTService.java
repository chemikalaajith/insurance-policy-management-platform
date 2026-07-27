package com.ajith.insurance.authservice.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Service
public class JWTService {

    public static final String JWT_SECRET = "mySuperSecretKeyForInsurancePolicyManagementApplication2026";

    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email).issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(getSignInKey()).compact();
    }

    private Key getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(Encoders.BASE64.encode(JWT_SECRET.getBytes()));
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
