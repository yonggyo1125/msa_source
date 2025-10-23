package com.codefactory.orderservice.test;

public record TestResponse(
        Long userId,
        Long id,
        String title,
        boolean completed
)
{}
