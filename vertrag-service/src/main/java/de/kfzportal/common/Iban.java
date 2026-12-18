package de.kfzportal.common;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/** Eigene Bean-Validation-Annotation: Der Wert muss eine gültige deutsche IBAN sein. */
@Documented
@Constraint(validatedBy = IbanValidator.class)
@Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Iban {

    String message() default "ist keine gültige deutsche IBAN";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}