package com.example.crudOprt.JwtUtil;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SecureRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {
    public static final String secret="egiowh43yt23094ybriuwb87y82gLetsGetReadyToFIGHT";
    private long expirationMs=60000*10;

    public SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
    public String getJwtFromHeader(HttpServletRequest request){
        String token=request.getHeader("Authorization");
        if (token!=null && token.startsWith("Bearer")){
            return token.substring(7);
        }
        return null;
    }

    public String generateToken(String username, String role){
        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .signWith(getSigningKey())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expirationMs))
                .compact();

    }
    public String extractUsername(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload().getSubject();
    }
    public boolean validateToken(String token){
       try {
           Jwts.parser().verifyWith(getSigningKey())
                   .build().parseSignedClaims(token)
                   .getPayload().getSubject();
           return true;
       }catch (Exception e){
           return false;
       }
    }
    public String extractRole(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build().parseSignedClaims(token)
                .getPayload().get("role", String.class);
    }
}
