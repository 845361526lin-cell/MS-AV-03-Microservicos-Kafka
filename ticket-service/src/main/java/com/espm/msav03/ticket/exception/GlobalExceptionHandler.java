package com.espm.msav03.ticket.exception;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class) ResponseEntity<?> notFound(ResourceNotFoundException e){return ResponseEntity.status(404).body(Map.of("mensagem",e.getMessage()));}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<?> validation(MethodArgumentNotValidException e){Map<String,String> erros=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(x->erros.put(x.getField(),x.getDefaultMessage()));return ResponseEntity.badRequest().body(Map.of("erros",erros));}
}
