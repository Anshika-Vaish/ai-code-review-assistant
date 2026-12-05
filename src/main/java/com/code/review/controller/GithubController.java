package com.code.review.controller;
import com.code.review.dto.*;
import com.code.review.service.GithubService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/github")
public class GithubController {
 private final GithubService service;
 public GithubController(GithubService service) {
  this.service=service;
 }

 @PostMapping("/pull-requests/analyze")
 public ReviewResult analyze(@Valid @RequestBody GithubPrRequest req) {
  return service.analyze(req);
 }
}