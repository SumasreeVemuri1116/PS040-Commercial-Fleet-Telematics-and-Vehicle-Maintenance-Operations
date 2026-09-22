package com.ps040.vehicle.exception;
import java.util.NoSuchElementException;
import java.time.LocalDateTime;import java.util.Map;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;
@RestControllerAdvice public class GlobalExceptionHandler {@ExceptionHandler(NoSuchElementException.class) ResponseEntity<?> notFound(NoSuchElementException e){return ResponseEntity.status(404).body(Map.of("timestamp",LocalDateTime.now(),"status",404,"message",e.getMessage()));}}
