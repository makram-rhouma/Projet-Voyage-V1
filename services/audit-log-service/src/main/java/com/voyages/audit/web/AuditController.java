package com.voyages.audit.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/audit")
public class AuditController {

  @PostMapping
  public ResponseEntity<?> log(@RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("status","logged"));
  }

  @GetMapping
  public ResponseEntity<?> list(){
    return ResponseEntity.ok(List.of(Map.of("action","login","user","demo")));
  }
}
