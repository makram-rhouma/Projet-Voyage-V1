package com.voyages.auth.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
  private final com.voyages.auth.security.JwtService jwtService;
  public AuthController(com.voyages.auth.security.JwtService jwtService) { this.jwtService = jwtService; }

  @GetMapping("/login")
  public ResponseEntity<?> loginInfo(){
    return ResponseEntity.ok(Map.of(
      "hint","Use POST /auth/login with JSON {email, role}",
      "roles", new String[]{"EMPLOYE","ENTREPRISE_ADMIN","SUPER_ADMIN"}
    ));
  }

  @PostMapping("/register-entreprise")
  public ResponseEntity<?> registerEntreprise(@RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("status","registered","entrepriseId","00000000-0000-0000-0000-000000000001"));
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody Map<String,Object> body){
    String email = (String) body.getOrDefault("email", "user@example");
    String role = (String) body.getOrDefault("role", "EMPLOYE");
    java.util.List<String> roles = java.util.List.of(role);
    String jwt = jwtService.generateAccessToken(email, roles, Map.of("entrepriseId", body.getOrDefault("entrepriseId","00000000-0000-0000-0000-000000000001")));
    String refresh = jwtService.generateRefreshToken(email, roles);
    return ResponseEntity.ok(Map.of(
      "accessToken", jwt,
      "refreshToken", refresh
    ));
  }

  @PostMapping("/invite-employe")
  public ResponseEntity<?> inviteEmploye(@RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("status","invited"));
  }

  @PostMapping("/register-employe")
  public ResponseEntity<?> registerEmploye(@RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("status","registered"));
  }

  @PostMapping("/refresh")
  public ResponseEntity<?> refresh(@RequestBody Map<String,Object> body){
    String refreshToken = (String) body.get("refreshToken");
    if (refreshToken == null) {
      return ResponseEntity.badRequest().body(Map.of("error","refreshToken required"));
    }
    try {
      io.jsonwebtoken.Jws<io.jsonwebtoken.Claims> jws = jwtService.parse(refreshToken);
      if (!jwtService.isRefreshToken(jws)) {
        return ResponseEntity.status(401).body(Map.of("error","invalid token type"));
      }
      String subject = jws.getBody().getSubject();
      @SuppressWarnings("unchecked")
      java.util.List<String> roles = (java.util.List<String>) jws.getBody().getOrDefault("roles", java.util.List.of("EMPLOYE"));
      String access = jwtService.generateAccessToken(subject, roles, Map.of());
      return ResponseEntity.ok(Map.of("accessToken", access));
    } catch (Exception e){
      return ResponseEntity.status(401).body(Map.of("error","invalid refresh token"));
    }
  }
}

