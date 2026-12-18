package de.kfzportal.tarif;

import java.math.BigDecimal;

/**
 * Vereinfachte Fahrzeugklassen mit erfundenen Typklassen.
 * Im echten Leben kommt die Typklasse über HSN und TSN aus dem Fahrzeugschein.
 */
public enum Fahrzeugklasse {

    KLEINWAGEN(14, "0.85"),
    KOMPAKT(16, "1.00"),
    MITTELKLASSE_KOMBI(18, "1.15"),
    SUV(20, "1.30"),
    ELEKTRO_KOMPAKT(17, "1.10");

    private final int typklasse;
    private final BigDecimal faktor;

    Fahrzeugklasse(int typklasse, String faktor) {
        this.typklasse = typklasse;
        this.faktor = new BigDecimal(faktor);
    }

    public int typklasse() {
        return typklasse;
    }

    public BigDecimal faktor() {
        return faktor;
    }
}