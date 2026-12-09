package ar.edu.donaciones.controllers.advice;

import ar.edu.donaciones.exception.AlertaNoEncontradaException;
import ar.edu.donaciones.exception.EmailIncorrectoException;
import ar.edu.donaciones.exception.EmailRegistradoException;
import ar.edu.donaciones.exception.OpcionInvalidaException;
import ar.edu.donaciones.exception.UsuarioNoEncontradoException;
import ar.edu.donaciones.exception.UsuarioPasswordException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailRegistradoException.class)
    public ResponseEntity<String> handleEmailRegistrado(EmailRegistradoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(EmailIncorrectoException.class)
    public ResponseEntity<String> handleEmailIncorrecto(EmailIncorrectoException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<String> handleUsuarioNoEncontrado(UsuarioNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(UsuarioPasswordException.class)
    public ResponseEntity<String> handleUsuarioPassword(UsuarioPasswordException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ex.getMessage());
    }

    @ExceptionHandler(AlertaNoEncontradaException.class)
    public ResponseEntity<String> handleAlertaNoEncontrada(AlertaNoEncontradaException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(OpcionInvalidaException.class)
    public ResponseEntity<String> handleOpcionInvalida(OpcionInvalidaException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}
