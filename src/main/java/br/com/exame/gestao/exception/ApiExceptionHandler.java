package br.com.exame.gestao.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;

@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(RecursoNaoEncontradoException.class)
 ResponseEntity<?> notFound(RecursoNaoEncontradoException ex){return response(HttpStatus.NOT_FOUND,ex.getMessage());}
 @ExceptionHandler(RegraNegocioException.class)
 ResponseEntity<?> conflict(RegraNegocioException ex){return response(HttpStatus.CONFLICT,ex.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ResponseEntity<?> validation(MethodArgumentNotValidException ex){
  Map<String,String> erros=new LinkedHashMap<>();
  ex.getBindingResult().getFieldErrors().forEach(e->erros.put(e.getField(),e.getDefaultMessage()));
  return ResponseEntity.badRequest().body(Map.of("timestamp",Instant.now(),"status",400,"erro","Dados inválidos","detalhes",erros));
 }
 @ExceptionHandler(AuthenticationException.class)
 ResponseEntity<?> unauthorized(AuthenticationException ex){return response(HttpStatus.UNAUTHORIZED,"E-mail ou senha inválidos.");}
 @ExceptionHandler(DataIntegrityViolationException.class)
 ResponseEntity<?> integrity(DataIntegrityViolationException ex){return response(HttpStatus.CONFLICT,"Registro viola uma restrição de integridade (nome/patrimônio duplicado ou vínculo existente).");}
 private ResponseEntity<?> response(HttpStatus s,String m){return ResponseEntity.status(s).body(Map.of("timestamp",Instant.now(),"status",s.value(),"erro",m));}
}
