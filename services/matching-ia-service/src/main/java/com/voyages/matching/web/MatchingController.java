package com.voyages.matching.web;

import com.voyages.matching.ai.AiClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/matching")
public class MatchingController {
  private final AiClient aiClient;

  public MatchingController(AiClient aiClient) {
    this.aiClient = aiClient;
  }

  @PostMapping("/reindex")
  public ResponseEntity<?> reindex(){
    return ResponseEntity.accepted().body(aiClient.reindex());
  }

  @GetMapping("/voyages/{id}")
  public ResponseEntity<?> getMatches(@PathVariable String id){
    return ResponseEntity.ok(aiClient.matchVoyage(id));
  }

  @PostMapping("/chat")
  public ResponseEntity<?> chat(@RequestBody java.util.Map<String,Object> body){
    String prompt = (String) body.getOrDefault("prompt", "");
    return ResponseEntity.ok(aiClient.chat(prompt));
  }
}

