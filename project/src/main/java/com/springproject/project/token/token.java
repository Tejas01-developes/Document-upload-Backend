package com.springproject.project.token;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class token {
   private final String secret="KEY";

   public String token(String username){
       return Jwts.builder()
               .setSubject(username)
               .signWith(SignatureAlgorithm.HS256,secret.getBytes())
               .setIssuedAt(new Date())
               .setExpiration(new Date(System.currentTimeMillis()+86400000))
               .compact();
   }




    public boolean verify(String token){
       Jwts.parser()
               .setSigningKey(secret.getBytes())
               .parseClaimsJws(token);
       return true;


    }

    public String extractusername(String token){
        Claims claims=Jwts.parser()
                .setSigningKey(secret.getBytes())
                .parseClaimsJws(token)
                .getBody();
      return   claims.getSubject();



    }






}
