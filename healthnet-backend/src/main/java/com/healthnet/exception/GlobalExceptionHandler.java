package com.healthnet.exception;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ApiException.class)
  public ResponseEntity<?> api(ApiException e){
    return ResponseEntity.status(e.getStatus()).body(Map.of("error", e.getMessage()));
  }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<?> validation(MethodArgumentNotValidException e){
    Map<String,String> errs = new HashMap<>();
    e.getBindingResult().getFieldErrors().forEach(f -> errs.put(f.getField(), f.getDefaultMessage()));
    return ResponseEntity.badRequest().body(Map.of("error","Validation failed","fields",errs));
  }
  @ExceptionHandler(Exception.class)
  public ResponseEntity<?> all(Exception e){
    return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
  }
}
