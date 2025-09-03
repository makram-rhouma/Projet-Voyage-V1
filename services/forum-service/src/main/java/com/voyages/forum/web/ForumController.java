package com.voyages.forum.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping
public class ForumController {

  @PostMapping("/posts")
  public ResponseEntity<?> createPost(@RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("id", UUID.randomUUID().toString()));
  }

  @GetMapping("/posts")
  public ResponseEntity<?> listPosts(){
    return ResponseEntity.ok(List.of(Map.of("id","p1","author","Demo","content","Bienvenue","likes",1,"dislikes",0)));
  }

  @PostMapping("/posts/{id}/comments")
  public ResponseEntity<?> addComment(@PathVariable String id, @RequestBody Map<String,Object> body){
    return ResponseEntity.ok(Map.of("postId", id, "commentId", UUID.randomUUID().toString()));
  }

  @PostMapping("/posts/{id}/react")
  public ResponseEntity<?> react(@PathVariable String id, @RequestParam String type){
    return ResponseEntity.ok(Map.of("postId", id, "type", type));
  }

  @PostMapping("/posts/{id}/like")
  public ResponseEntity<?> like(@PathVariable String id){
    return ResponseEntity.ok(Map.of("postId", id, "type", "like"));
  }

  @PostMapping("/posts/{id}/dislike")
  public ResponseEntity<?> dislike(@PathVariable String id){
    return ResponseEntity.ok(Map.of("postId", id, "type", "dislike"));
  }
}
