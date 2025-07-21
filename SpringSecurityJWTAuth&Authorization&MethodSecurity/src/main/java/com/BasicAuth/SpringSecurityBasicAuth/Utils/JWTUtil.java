package com.BasicAuth.SpringSecurityBasicAuth.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JWTUtil {
    private String SECRET = "asdfghjklpoiuytrewqzxcvbnmmkoiuyghjjkj";
    private final long EXPIRATION_TIME = 1000*60*60;
    private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
    public String generateToken(String username){
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration( new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

    }
    public String extractUsername( String token ){
        Claims payload = extractClaims(token);
        return payload.getSubject();
    }

    // extracts the details of the token with the key . Verification of the token dones here. If token doesn't match with the secretkey it will throw exception
    private Claims extractClaims(String token) {
        return Jwts
                .parser()
                .verifyWith(key)
                .build()
                .parseClaimsJws(token)
                .getPayload();
    }

    public boolean validateTokenn(String username, UserDetails userDetails, String token) {
        // TODO - check if username is same as userDetails
        // TODO - check if the token is not expired
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before( new Date() );
    }
}
