package de.kfzportal.common;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IbanValidator implements ConstraintValidator<Iban, String> {

    @Override
    public boolean isValid(String wert, ConstraintValidatorContext context) {
        // Leere Werte prüft @NotBlank, nicht diese Annotation
        return wert == null || wert.isBlank() || IbanPruefung.istGueltig(wert);
    }
}