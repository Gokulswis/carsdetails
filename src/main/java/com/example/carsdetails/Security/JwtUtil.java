package com.example.carsdetails.Security;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final String secret="full stack java course  with postman integration for api testing";
    private final long expiry=1000*60*60*24;
    private final Key signedkey= Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));


    public String generateToken(String email)
    {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+expiry))
                .signWith(signedkey, SignatureAlgorithm.HS256)
                .compact();
    }


    public boolean validateToken(String token)
    {
        try
        {
            Jwts.parserBuilder()
                    .setSigningKey(signedkey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody().getSubject();
            return true;

        }
        catch (Exception e)
        {
            return false;
        }
    }

    public String extractEmail(String token)
    {
        return Jwts.parserBuilder()
                .setSigningKey(signedkey)
                .build()
                .parseClaimsJws(token)
                .getBody().getSubject();
    }



}
