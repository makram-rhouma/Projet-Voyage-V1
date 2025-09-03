package com.voyages.voyage.web;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/voyages")
public class VoyageController {
  private final RabbitTemplate rabbitTemplate;
  public VoyageController(RabbitTemplate rabbitTemplate) { this.rabbitTemplate = rabbitTemplate; }

  @PostMapping
  public ResponseEntity<?> create(@RequestBody Map<String,Object> body){
    String id = UUID.randomUUID().toString();
    Map<String,Object> evt = new HashMap<>(body);
    evt.put("id", id);
    rabbitTemplate.convertAndSend(com.voyages.voyage.config.RabbitConfig.EXCHANGE, com.voyages.voyage.config.RabbitConfig.ROUTING_VOYAGE_CREATED, evt);
    return ResponseEntity.ok(Map.of("id", id));
  }

  @GetMapping
  public ResponseEntity<?> search(@RequestParam Optional<String> destination,
                                  @RequestParam Optional<String> from,
                                  @RequestParam Optional<String> to){
    return ResponseEntity.ok(List.of(Map.of("id","demo","destination", destination.orElse("FR"))));
  }

  @PutMapping("/{id}")
  public ResponseEntity<?> update(@PathVariable String id, @RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("id", id, "updated", true));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> delete(@PathVariable String id){
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/{id}/matches")
  public ResponseEntity<?> matches(@PathVariable String id){
    return ResponseEntity.ok(List.of(Map.of("voyageIdCible","200000..2","score",0.82)));
  }
}
