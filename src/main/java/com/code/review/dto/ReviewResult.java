package com.code.review.dto;
import java.util.List;
public record ReviewResult(String summary, List<ReviewFinding> findings, String optimizedCode, String generatedTests, String explanation) {}