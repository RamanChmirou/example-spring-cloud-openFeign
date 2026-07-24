package com.kanapa4.example_spring_cloud_openFeign.client;

import com.kanapa4.example_spring_cloud_openFeign.dto.CommentDto;
import com.kanapa4.example_spring_cloud_openFeign.dto.PostDto;
import com.kanapa4.example_spring_cloud_openFeign.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "jsonplaceholder", url = "${jsonplaceholder.base-url}")
public interface JsonPlaceholderClient {
    @GetMapping("/posts")
    List<PostDto> getAllPosts();

    @GetMapping("/posts/{id}")
    PostDto getPostById(@PathVariable Long id);

    @GetMapping("/posts")
    List<PostDto> getPostsByUser(@RequestParam("userId") Long userId);

    @PostMapping("/posts")
    PostDto createPost(@RequestBody PostDto post);

    @PutMapping("/posts/{id}")
    PostDto updatePost(@PathVariable Long id, @RequestBody PostDto post);

    @DeleteMapping("/posts/{id}")
    void deletePost(@PathVariable Long id);


    @GetMapping("/comments")
    List<CommentDto> getAllComments();

    @GetMapping("/posts/{postId}/comments")
    List<CommentDto> getCommentsByPost(@PathVariable Long postId);


    @GetMapping("/users")
    List<UserDto> getAllUsers();

    @GetMapping("/users/{id}")
    UserDto getUserById(@PathVariable Long id);
}
