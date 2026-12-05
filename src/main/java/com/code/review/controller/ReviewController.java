package com.code.review.controller;
import com.code.review.dto.*;
import com.code.review.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/reviews")
public class ReviewController {
 private final ReviewService service;
 public ReviewController(ReviewService service) {
  this.service=service;
 }

 @PostMapping("/code")
 public ReviewResult review(@Valid @RequestBody CodeRequest req) {
  return service.review(req);
 }

 @PostMapping("/explain")
 public String explain(@Valid @RequestBody CodeRequest req) {
  return service.explain(req);
 }

 @PostMapping("/tests")
 public String tests(@Valid @RequestBody CodeRequest req) {
  return service.tests(req);
 }

 @GetMapping("/{id}") public ReviewResult get(@PathVariable long id) {
  ReviewResult r=service.get(id); if(r==null) throw new IllegalArgumentException("Review not found: "+id);
  return r;
 }
}