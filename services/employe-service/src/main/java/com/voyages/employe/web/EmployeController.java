package com.voyages.employe.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/employes")
public class EmployeController {

  @GetMapping("/me")
  public ResponseEntity<?> me(){
    return ResponseEntity.ok(Map.of("email","demo@example","tags", new String[]{"data","cloud"}));
  }

  @PutMapping("/me")
  public ResponseEntity<?> update(@RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("updated", true));
  }
}
