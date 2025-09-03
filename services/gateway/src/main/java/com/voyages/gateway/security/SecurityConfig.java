package com.voyages.gateway.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsConfigurationSource;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@Configuration
public class SecurityConfig {

  @Bean
  public ReactiveJwtDecoder reactiveJwtDecoder(@Value("${JWT_SECRET:dev-secret-replace}") String secret){
    byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
    SecretKey key = new SecretKeySpec(bytes, 0, bytes.length, "HmacSHA256");
    return NimbusReactiveJwtDecoder.withSecretKey(key).build();
  }

  @Bean
  public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
    JwtGrantedAuthoritiesConverter gac = new JwtGrantedAuthoritiesConverter();
    gac.setAuthorityPrefix("ROLE_");
    gac.setAuthoritiesClaimName("roles");
    JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
    converter.setJwtGrantedAuthoritiesConverter(gac);

    http
      .csrf(ServerHttpSecurity.CsrfSpec::disable)
      .cors(cors -> {})
      .authorizeExchange(auth -> auth
        .pathMatchers("/actuator/**").permitAll()
        .pathMatchers(HttpMethod.OPTIONS, "/**").permitAll()
        .pathMatchers("/auth/**", "/v3/api-docs/**", "/swagger-ui/**").permitAll()
        .pathMatchers("/entreprises/**").hasAnyRole("ENTREPRISE_ADMIN","SUPER_ADMIN")
        .pathMatchers("/audit/**").hasRole("SUPER_ADMIN")
        .pathMatchers("/voyages/**", "/employes/**", "/matching/**", "/invitations-voyage/**").hasAnyRole("EMPLOYE","ENTREPRISE_ADMIN","SUPER_ADMIN")
        .pathMatchers("/posts/**", "/forum/**", "/notifications/**").authenticated()
        .anyExchange().authenticated()
      )
      .oauth2ResourceServer(oauth -> oauth
        .jwt(jwt -> jwt.jwtAuthenticationConverter(new ReactiveJwtAuthenticationConverterAdapter(converter)))
      );
    return http.build();
  }

  @Bean
  public CorsConfigurationSource corsConfigurationSource(@Value("${CORS_ALLOWED_ORIGINS:http://localhost:4200}") String origins){
    CorsConfiguration cfg = new CorsConfiguration();
    cfg.setAllowedOrigins(List.of(origins.split(",")));
    cfg.setAllowedHeaders(List.of("*"));
    cfg.setAllowedMethods(List.of("GET","POST","PUT","DELETE","PATCH","OPTIONS"));
    cfg.setAllowCredentials(true);
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", cfg);
    return source;
  }
}
