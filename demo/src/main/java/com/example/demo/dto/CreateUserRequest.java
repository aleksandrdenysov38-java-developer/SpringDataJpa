package com.example.demo.dto;


public record CreateUserRequest(
        String name,
        String email,
        String postTitle,
        String postContent
) {}
