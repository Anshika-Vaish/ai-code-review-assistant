package com.code.review.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
public record GithubPrRequest(@NotBlank String owner, @NotBlank String repo, @Positive int pullNumber) {}