
package com.code.review.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientResponseException;

@RestControllerAdvice
public class ApiExceptionHandler {

 private static final Logger log =
         LoggerFactory.getLogger(ApiExceptionHandler.class);

 @ExceptionHandler({
         IllegalArgumentException.class,
         MethodArgumentNotValidException.class
 })
 ProblemDetail badRequest(Exception e) {

  log.warn("Bad Request: {}", e.getMessage());

  return ProblemDetail.forStatusAndDetail(
          HttpStatus.BAD_REQUEST,
          e.getMessage()
  );
 }

 @ExceptionHandler(RestClientResponseException.class)
 ProblemDetail upstream(RestClientResponseException e) {

  log.error("========== AI PROVIDER ERROR ==========");
  log.error("HTTP Status: {}", e.getStatusCode());
  log.error("Response Body: {}", e.getResponseBodyAsString());
  log.error("Error Message: {}", e.getMessage());
  log.error("=======================================");

  return ProblemDetail.forStatusAndDetail(
          HttpStatus.BAD_GATEWAY,
          "AI provider error. Check IntelliJ console for details."
  );
 }

 @ExceptionHandler(Exception.class)
 ProblemDetail internal(Exception e) {

  log.error("Unexpected application error", e);

  return ProblemDetail.forStatusAndDetail(
          HttpStatus.INTERNAL_SERVER_ERROR,
          "Unexpected server error"
  );
 }
}
