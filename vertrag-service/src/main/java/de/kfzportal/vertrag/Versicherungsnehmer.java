package de.kfzportal.vertrag;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record Versicherungsnehmer(
        @NotBlank
        @Size(max = 100)
        String vorname,

        @NotBlank
        @Size(max = 100)
        String nachname,

        @NotBlank
        @Email
        @Size(max = 200)
        String email,

        @NotNull
        @Past
        LocalDate geburtsdatum) {
}