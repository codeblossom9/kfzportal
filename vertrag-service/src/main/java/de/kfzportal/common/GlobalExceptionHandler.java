package de.kfzportal.common;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Wandelt Fehler in Antworten nach RFC 9457 (ProblemDetail) um.
 * Als Unterklasse von ResponseEntityExceptionHandler behandelt die Klasse auch die
 * Spring-eigenen Fehler, zum Beispiel ungültige Eingaben aus @Valid.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(NichtGefundenException.class)
    public ProblemDetail nichtGefunden(NichtGefundenException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        problem.setTitle("Nicht gefunden");
        return problem;
    }

    @ExceptionHandler(FachlicherFehlerException.class)
    public ProblemDetail fachlicherFehler(FachlicherFehlerException e) {
        // 422 = Anfrage verstanden, aber fachlich nicht verarbeitbar
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(422), e.getMessage());
        problem.setTitle("Fachliche Regel verletzt");
        return problem;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail ungueltigeEingabe(IllegalArgumentException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        problem.setTitle("Ungültige Eingabe");
        return problem;
    }

    /** Fehler aus @Valid: Die Antwort bekommt zusätzlich eine Liste "feldfehler" mit Feld und Meldung. */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        Map<String, String> feldfehler = new LinkedHashMap<>();
        for (FieldError fehler : ex.getBindingResult().getFieldErrors()) {
            // pro Feld reicht die erste Meldung
            feldfehler.putIfAbsent(fehler.getField(), fehler.getDefaultMessage());
        }

        ProblemDetail problem = ex.getBody();
        problem.setTitle("Ungültige Eingabe");
        problem.setDetail("Bitte die markierten Felder prüfen.");
        problem.setProperty("feldfehler", feldfehler);
        return handleExceptionInternal(ex, problem, headers, status, request);
    }
}