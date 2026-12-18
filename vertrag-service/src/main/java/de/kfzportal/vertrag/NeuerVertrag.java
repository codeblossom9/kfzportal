package de.kfzportal.vertrag;

import java.time.LocalDate;

import de.kfzportal.common.Iban;
import de.kfzportal.tarif.TarifAnfrage;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record NeuerVertrag(
        @NotNull
        @Valid
        TarifAnfrage tarif,

        @NotNull
        @Valid
        Versicherungsnehmer versicherungsnehmer,

        @NotNull
        LocalDate beginn,

        /* optional, leer bei Neuzulassung */
        @Pattern(regexp = "[A-ZÄÖÜ]{1,3}-[A-Z]{1,2} [1-9][0-9]{0,3}[EH]?", message = "muss wie MS-EM 123 aufgebaut sein")
        String kennzeichen,

        @NotBlank
        @Iban
        String iban,

        @AssertTrue(message = "Die Versicherungsbedingungen müssen akzeptiert werden")
        boolean bedingungenAkzeptiert) {
}