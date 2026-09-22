package com.ps040.auth.exception;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<?> bad(IllegalArgumentException ex) { return ResponseEntity.badRequest().body(Map.of("timestamp", LocalDateTime.now(), "status", 400, "message", ex.getMessage())); }
}
