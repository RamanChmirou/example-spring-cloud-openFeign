package com.kanapa4.example_spring_cloud_openFeign.dto;

import lombok.Data;

@Data
public class PostDto {
    private Long id;
    private Long userId;
    private String title;
    private String body;
}
