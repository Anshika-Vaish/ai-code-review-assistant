package com.code.review.config;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix="app")
public record AppProperties(Llm llm, Github github) {
 public record Llm(String baseUrl, String apiKey, String model) {}
 public record Github(String token, String apiUrl) {}
}