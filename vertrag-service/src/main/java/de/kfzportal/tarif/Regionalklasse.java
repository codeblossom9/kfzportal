package de.kfzportal.tarif;

import java.math.BigDecimal;

/** Erfundene Regionalklassen, abgeleitet aus der ersten Ziffer der Postleitzahl. */
public enum Regionalklasse {

    R1("0.90"),
    R2("1.00"),
    R3("1.10"),
    R4("1.25");

    private final BigDecimal faktor;

    Regionalklasse(String faktor) {
        this.faktor = new BigDecimal(faktor);
    }

    public BigDecimal faktor() {
        return faktor;
    }

    public static Regionalklasse fuerPlz(String plz) {
        if (plz == null || !plz.matches("\\d{5}")) {
            throw new IllegalArgumentException("Die PLZ muss aus 5 Ziffern bestehen");
        }
        return switch (plz.charAt(0)) {
            case '3', '9' -> R1;
            case '0', '5', '7' -> R2;
            case '2', '4', '6', '8' -> R3;
            default -> R4;
        };
    }
}