package de.kfzportal.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Wandelt unsere Exceptions in Fehlerantworten nach RFC 9457 (ProblemDetail) um.
 * Fehler aus @Valid liefert Spring Boot dank spring.mvc.problemdetails.enabled selbst als ProblemDetail.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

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
}