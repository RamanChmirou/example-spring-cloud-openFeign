package com.kanapa4.example_spring_cloud_openFeign.service;

import com.kanapa4.example_spring_cloud_openFeign.client.JsonPlaceholderClient;
import com.kanapa4.example_spring_cloud_openFeign.dto.CommentDto;
import com.kanapa4.example_spring_cloud_openFeign.dto.PostDto;
import com.kanapa4.example_spring_cloud_openFeign.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JsonPlaceholderService {
    private final JsonPlaceholderClient jsonPlaceholderClient;

    public List<PostDto> getAllPosts() {
        return jsonPlaceholderClient.getAllPosts();
    }

    public PostDto getPostById(Long id) {
        return jsonPlaceholderClient.getPostById(id);
    }

    public List<PostDto> getPostsByUser(Long userId) {
        return jsonPlaceholderClient.getPostsByUser(userId);
    }

    public PostDto createPost(PostDto post) {
        return jsonPlaceholderClient.createPost(post);
    }

    public PostDto updatePost(Long id, PostDto post) {
        return jsonPlaceholderClient.updatePost(id, post);
    }

    public void deletePost(Long id) {
        jsonPlaceholderClient.deletePost(id);
    }


    public List<CommentDto> getAllComments() {
        return jsonPlaceholderClient.getAllComments();
    }

    public List<CommentDto> getCommentsByPost(Long postId) {
        return jsonPlaceholderClient.getCommentsByPost(postId);
    }


    public List<UserDto> getAllUsers() {
        return jsonPlaceholderClient.getAllUsers();
    }

    public UserDto getUserById(Long id) {
        return jsonPlaceholderClient.getUserById(id);
    }
}
