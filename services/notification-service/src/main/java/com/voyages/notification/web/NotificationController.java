package com.voyages.notification.web;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

  @GetMapping
  public ResponseEntity<?> list(){
    return ResponseEntity.ok(List.of(Map.of("id","n1","type","match.found","read",false)));
  }

  @PostMapping("/{id}/read")
  public ResponseEntity<?> markRead(@PathVariable String id){
    return ResponseEntity.ok(Map.of("id", id, "read", true));
  }

  @GetMapping(path = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
  public SseEmitter stream(){
    SseEmitter emitter = new SseEmitter(0L);
    new Thread(() -> {
      try {
        for (int i=0;i<5;i++){
          emitter.send(SseEmitter.event().name("ping").data("ping"+i));
          Thread.sleep(5000);
        }
        emitter.complete();
      } catch (IOException | InterruptedException e) {
        emitter.completeWithError(e);
      }
    }).start();
    return emitter;
  }
}
