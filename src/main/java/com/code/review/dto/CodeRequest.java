package com.code.review.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record CodeRequest(@NotBlank @Size(max=30) String language, @Size(max=255) String fileName, @NotBlank @Size(max=50000) String code) {}