package com.kanapa4.example_spring_cloud_openFeign.controller;

import com.kanapa4.example_spring_cloud_openFeign.dto.CommentDto;
import com.kanapa4.example_spring_cloud_openFeign.dto.PostDto;
import com.kanapa4.example_spring_cloud_openFeign.dto.UserDto;
import com.kanapa4.example_spring_cloud_openFeign.service.JsonPlaceholderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class JsonPlaceholderController {
    private final JsonPlaceholderService jsonPlaceholderService;


    @GetMapping("/posts")
    public ResponseEntity<List<PostDto>> getAllPosts(
            @RequestParam(value = "userId", required = false) Long userId) {
        if (userId != null) {
            return ResponseEntity.ok(jsonPlaceholderService.getPostsByUser(userId));
        }
        return ResponseEntity.ok(jsonPlaceholderService.getAllPosts());
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(jsonPlaceholderService.getPostById(id));
    }

    @PostMapping("/posts")
    public ResponseEntity<PostDto> createPost(@RequestBody PostDto post) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jsonPlaceholderService.createPost(post));
    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<PostDto> updatePost(@PathVariable Long id, @RequestBody PostDto post) {
        return ResponseEntity.ok(jsonPlaceholderService.updatePost(id, post));
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        jsonPlaceholderService.deletePost(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/comments")
    public ResponseEntity<List<CommentDto>> getAllComments() {
        return ResponseEntity.ok(jsonPlaceholderService.getAllComments());
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommentDto>> getCommentsByPost(@PathVariable Long postId) {
        return ResponseEntity.ok(jsonPlaceholderService.getCommentsByPost(postId));
    }


    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        return ResponseEntity.ok(jsonPlaceholderService.getAllUsers());
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(jsonPlaceholderService.getUserById(id));
    }
}
