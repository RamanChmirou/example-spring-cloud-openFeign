package com.kanapa4.example_spring_cloud_openFeign.dto;

import lombok.Data;

@Data
public class CommentDto {
    private Long id;
    private Long postId;
    private String name;
    private String email;
    private String body;
}
