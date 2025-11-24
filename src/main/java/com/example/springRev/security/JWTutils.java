package com.example.springRev.security;

import com.example.springRev.DTOs.LoginDTO;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JWTutils {

    private String secret_key = "dcfvbhjkjnbvcxsdfghjkhgfdsedfghjkiujyhgtfdsewsaqawsaedxfghnjkmklkmnbvcxdfgh";
    private SecretKey my_secret_key = Keys.hmacShaKeyFor(secret_key.getBytes(StandardCharsets.UTF_8));
    public String buildToken(LoginDTO loginDTO){
        return Jwts.builder().signWith(my_secret_key).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).setSubject(loginDTO.getEmail()).compact();
    }

    public boolean validateToken(String token){
        Date date = Jwts.parserBuilder().setSigningKey(my_secret_key).build().parseClaimsJws(token).getBody().getExpiration();
        if(date.after(new Date(System.currentTimeMillis()))){
            return true;
        }
        return false;
    }

    public String getEmail(String token){
        String email = Jwts.parserBuilder().setSigningKey(my_secret_key).build().parseClaimsJws(token).getBody().getSubject();
        return email;
    }
}
