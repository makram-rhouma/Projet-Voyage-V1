package com.voyages.entreprise.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/entreprises")
public class EntrepriseController {

  @GetMapping("/{id}")
  public ResponseEntity<?> get(@PathVariable String id){
    return ResponseEntity.ok(Map.of("id", id, "raisonSociale", "Alpha Consulting"));
  }

  @PutMapping("/{id}")
  public ResponseEntity<?> update(@PathVariable String id, @RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("id", id, "updated", true));
  }

  @PostMapping("/{id}/invitations")
  public ResponseEntity<?> invite(@PathVariable String id, @RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("status","sent"));
  }
}
