package com.example.Foro.infra;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class TratadoErrores {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Void> tratarError404(){return ResponseEntity.notFound().build();}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<DatosErrorValidacion>> tratarError404 (
            MethodArgumentNotValidException ex){
        List<DatosErrorValidacion> errores = ex.getFieldErrors()
                .stream()
                .map(DatosErrorValidacion::new)
                .toList();
        return ResponseEntity.badRequest().body(errores);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<DatosErrorValidacion.DatosErrorSimple> tratarCredencialesInvalidas (){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new DatosErrorValidacion.DatosErrorSimple("Credenciales inválidas"));
    }

    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<DatosErrorValidacion.DatosErrorSimple> tratarReglaNegocio(ReglaNegocioException ex){
        return ResponseEntity.badRequest().body(new DatosErrorValidacion.DatosErrorSimple(ex.getMessage()));
    }
    public record DatosErrorValidacion (String campo, String mensaje){
        public DatosErrorValidacion(FieldError error){this(error.getField(), error.getDefaultMessage());
        }
    public record DatosErrorSimple (String mensaje){}

    }
}
