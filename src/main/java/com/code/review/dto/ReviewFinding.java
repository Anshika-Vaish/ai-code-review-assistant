package com.code.review.dto;
public record ReviewFinding(String severity, String category, String title, String description, String fileName, Integer line, String evidence, String recommendation) {}