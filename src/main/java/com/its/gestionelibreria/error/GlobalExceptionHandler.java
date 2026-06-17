package com.its.gestionelibreria.error;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RisorsaNonTrovataException.class)
    public ResponseEntity<ErrorResponse> handleRisorsaNonTrovata(
            RisorsaNonTrovataException ex,
            HttpServletRequest request) {

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> handleEndpointNotFound(
            NoResourceFoundException ex,
            HttpServletRequest request) {

        String messaggioPersonalizzato = String.format(
                "La risorsa o l'endpoint richiesto '%s' non esiste. Verifica che l'URL sia corretto.",
                request.getRequestURI()
        );

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value()) // 404
                .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(messaggioPersonalizzato)
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            HttpServletRequest request) {

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value()) // 500
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .message("Si è verificato un errore interno al server. Riprova più tardi.")
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ErroreValidazioneException.class)
    public ResponseEntity<ErrorResponse> handleErroreValidazioneException(
            HttpServletRequest request, ErroreValidazioneException ex) {

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value()) // 500
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleCattivaRichiestaJson(
            HttpServletRequest request, HttpMessageNotReadableException ex) {

        String messaggioPersonalizzato = "Il corpo della richiesta (JSON) non è valido o è formattato male. " +
                "Controlla la sintassi, le virgole e le virgolette.";

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value()) // 400
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message(messaggioPersonalizzato)
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleCattivaRichiestaPath(
            HttpServletRequest request, MethodArgumentTypeMismatchException ex) {

        String messaggioPersonalizzato = String.format(
                "Il parametro '%s' deve essere di tipo %s. Valore ricevuto: '%s'",
                ex.getName(),
                ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "richiesto",
                ex.getValue()
        );

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value()) // 400
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message(messaggioPersonalizzato)
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleGestoreMetodiNonSupportati(
            HttpServletRequest request, HttpRequestMethodNotSupportedException ex) {

        String messaggioPersonalizzato = String.format(
                "Il metodo HTTP '%s' non è supportato per questo URL. I metodi supportati sono: %s",
                ex.getMethod(),
                ex.getSupportedHttpMethods() != null ? ex.getSupportedHttpMethods().toString() : "nessuno"
        );

        ErrorResponse errore = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.METHOD_NOT_ALLOWED.value()) // 400
                .error(HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase())
                .message(messaggioPersonalizzato)
                .path(request.getRequestURI())
                .build();

        return new ResponseEntity<>(errore, HttpStatus.METHOD_NOT_ALLOWED);
    }

}
