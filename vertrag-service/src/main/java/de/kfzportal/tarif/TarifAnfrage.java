package de.kfzportal.tarif;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record TarifAnfrage(
        @NotNull
        Fahrzeugklasse fahrzeugklasse,

        @NotNull
        @Positive
        @Max(100_000)
        Integer fahrleistungKm,

        @NotNull
        @Pattern(regexp = "\\d{5}", message = "muss aus 5 Ziffern bestehen")
        String plz,

        @NotNull
        Fahrerkreis fahrerkreis,

        @NotNull
        SfKlasse sfKlasse,

        @NotNull
        Deckung deckung,

        /* nur bei Vollkasko: 300 oder 500 Euro */
        Integer selbstbeteiligungVk,

        @NotNull
        Zahlweise zahlweise) {
}