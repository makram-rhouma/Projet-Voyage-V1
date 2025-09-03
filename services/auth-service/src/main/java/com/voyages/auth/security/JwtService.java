package com.voyages.auth.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class JwtService {
  private final SecretKey key;
  private final long accessTtlSeconds;
  private final long refreshTtlSeconds;

  public JwtService(
      @Value("${JWT_SECRET:dev-secret-replace}") String secret,
      @Value("${JWT_ACCESS_TTL_SECONDS:900}") long accessTtlSeconds,
      @Value("${JWT_REFRESH_TTL_SECONDS:604800}") long refreshTtlSeconds
  ){
    byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
    if (bytes.length < 32) {
      bytes = Arrays.copyOf(bytes, 32);
    }
    this.key = Keys.hmacShaKeyFor(bytes);
    this.accessTtlSeconds = accessTtlSeconds;
    this.refreshTtlSeconds = refreshTtlSeconds;
  }

  public String generateAccessToken(String subject, List<String> roles, Map<String,Object> extraClaims){
    return generate(subject, roles, extraClaims, accessTtlSeconds, "access");
  }

  public String generateRefreshToken(String subject, List<String> roles){
    return generate(subject, roles, Map.of(), refreshTtlSeconds, "refresh");
  }

  private String generate(String subject, List<String> roles, Map<String,Object> extra, long ttlSeconds, String type){
    Instant now = Instant.now();
    return Jwts.builder()
        .setSubject(subject)
        .setIssuedAt(Date.from(now))
        .setExpiration(Date.from(now.plusSeconds(ttlSeconds)))
        .addClaims(extra)
        .claim("roles", roles)
        .claim("typ", type)
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public Jws<Claims> parse(String token){
    return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
  }

  public boolean isRefreshToken(Jws<Claims> jws){
    Object t = jws.getBody().get("typ");
    return t != null && t.toString().equals("refresh");
  }
}
