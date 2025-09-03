package com.voyages.invitation.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/invitations-voyage")
public class InvitationVoyageController {

  @GetMapping
  public ResponseEntity<?> list(){
    return ResponseEntity.ok(java.util.List.of(
      Map.of("id","i1","email","demo@company.com","voyageId","v1","status","SENT")
    ));
  }

  @PostMapping
  public ResponseEntity<?> create(@RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of(
      "id", java.util.UUID.randomUUID().toString(),
      "email", body.get("email"),
      "voyageId", body.get("voyageId"),
      "status", "SENT"
    ));
  }

  @PostMapping("/{voyageId}/send")
  public ResponseEntity<?> send(@PathVariable String voyageId){
    return ResponseEntity.ok(Map.of("voyageId", voyageId, "status", "sent"));
  }

  @PostMapping("/{id}/respond")
  public ResponseEntity<?> respond(@PathVariable String id, @RequestParam String status){
    return ResponseEntity.ok(Map.of("id", id, "status", status));
  }
}
