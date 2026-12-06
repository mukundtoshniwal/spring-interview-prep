package com.example.practiceBoot.model;

public record ValidationError(
        String field,
        String message
) {}
