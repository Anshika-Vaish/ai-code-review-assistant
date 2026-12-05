package com.code.review.service;
import com.code.review.config.AppProperties;
import com.code.review.dto.*;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
@Service
public class GithubService {
 private final RestClient github; private final ReviewService reviews;
 public GithubService(RestClient.Builder builder, AppProperties props, ReviewService reviews) {
  this.reviews=reviews; this.github=builder.baseUrl(props.github().apiUrl()).defaultHeader(HttpHeaders.AUTHORIZATION,"Bearer "+props.github().token()).defaultHeader("Accept","application/vnd.github+json").defaultHeader("X-GitHub-Api-Version","2022-11-28").build();
 }
 public ReviewResult analyze(GithubPrRequest req) {
  JsonNode files=github.get().uri("/repos/{owner}/{repo}/pulls/{number}/files",req.owner(),req.repo(),req.pullNumber()).retrieve().body(JsonNode.class);
  if(files==null || !files.isArray() || files.isEmpty()) throw new IllegalArgumentException("No readable changed files in pull request");
  StringBuilder diff=new StringBuilder();
  for(JsonNode f:files) { String patch=f.path("patch").asText(""); if(!patch.isBlank()) diff.append("\nFILE: ").append(f.path("filename").asText()).append("\n").append(patch).append("\n"); }
  if(diff.isEmpty()) throw new IllegalArgumentException("GitHub did not return textual patches");
  if(diff.length()>45000) diff.setLength(45000);
  return reviews.review(new CodeRequest("java","GitHub PR #"+req.pullNumber(),diff.toString()));
 }
}