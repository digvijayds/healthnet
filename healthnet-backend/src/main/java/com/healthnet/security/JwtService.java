package com.healthnet.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;
@Service
public class JwtService {
  @Value("${app.jwt.secret}") private String secret;
  @Value("${app.jwt.expiration-ms}") private long expMs;
  private SecretKey key(){ return Keys.hmacShaKeyFor(secret.getBytes()); }
  public String generate(String email, String role){
    return Jwts.builder().subject(email).claims(Map.of("role",role))
      .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+expMs))
      .signWith(key()).compact();
  }
  public Jws<Claims> parse(String token){ return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token); }
  public String extractEmail(String token){ return parse(token).getPayload().getSubject(); }
}
