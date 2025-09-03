package com.voyages.auth.web;

import com.voyages.auth.security.JwtService;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.beans.factory.annotation.Autowired;

@RestControllerAdvice
public class AuthControllerAdvice {
  @Autowired
  JwtService jwtService;
}
