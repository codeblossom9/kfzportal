package de.kfzportal.common;

/** Die Anfrage ist technisch korrekt, verstößt aber gegen eine fachliche Regel. */
public class FachlicherFehlerException extends RuntimeException {

    public FachlicherFehlerException(String message) {
        super(message);
    }
}