package org.pm.stack.authservice.util;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.SignatureException;
import java.util.Base64;
import java.util.Date;

/*This utility class help us generate Token*/
@Component//It is used to register this class as Java Bean
public class JwtUtil {

    private final Key secretKey;

    /*Hiding secret key using Environment variables(jwt.secret)*/
    public JwtUtil(@Value("${jwt.secret}") String secret){ //secret = jwt.secret
        byte[] keyBytes = Base64.getDecoder().decode(secret.getBytes(
                StandardCharsets.UTF_8));//convert string -> byte
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);//Keys from jsonwebtoken
    }

    public String generateToken(String email, String role){
       return Jwts.builder()
               .subject(email)//subject is used to login
               .claim("role", role)
               .issuedAt(new Date())//It is used check the token valid or not
               .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))//((60min=1hr)*(60sec=1min)=1hr*10)*1000milli
               .signWith(secretKey) // Data with signature
               .compact();
    }

    public void validateToken(String token){
       try {
          Jwts.parser()
                  .verifyWith((SecretKey) secretKey) //down-casting to SecretKey
                  .build()
                  .parseSignedClaims(token);
       } catch (JwtException e){
             throw new JwtException("Invalid JWT signature");
       }
    }

}
