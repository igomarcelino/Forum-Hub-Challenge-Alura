package io.github.challenge_forum_hub.infra.exceotions;


import io.github.challenge_forum_hub.model.topico.Topico;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity entityNotFound(){
        return ResponseEntity.ok().build();
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity notFound(){
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity beanValidation(MethodArgumentNotValidException e){
        var errors = e.getFieldErrors();
        return  ResponseEntity
                .badRequest()
                .body(errors.stream().map(ResponseError::new).toList());
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity validationException(ValidationException e){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e.getMessage());
    }

    @ExceptionHandler(TopicoNotFoundException.class)
    public ResponseEntity<ResponseError> topicoNotFound(TopicoNotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseError("Topico", e.getMessage()));
    }

    @ExceptionHandler(UsuarioInvalidoException.class)
    public ResponseEntity usuarioInvalido(UsuarioInvalidoException e){
        return ResponseEntity.badRequest().body(new ResponseError("Usuario",e.getMessage()));
    }


}
