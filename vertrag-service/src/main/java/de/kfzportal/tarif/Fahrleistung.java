package de.kfzportal.tarif;

import java.math.BigDecimal;

/** Stuft die jährliche Fahrleistung in Kilometern ein. */
public final class Fahrleistung {

    private Fahrleistung() {
    }

    public static BigDecimal faktorFuer(int km) {
        if (km <= 0) {
            throw new IllegalArgumentException("Die Fahrleistung muss größer als 0 sein");
        }
        if (km <= 6_000) {
            return new BigDecimal("0.90");
        }
        if (km <= 9_000) {
            return new BigDecimal("0.95");
        }
        if (km <= 12_000) {
            return new BigDecimal("1.00");
        }
        if (km <= 15_000) {
            return new BigDecimal("1.05");
        }
        if (km <= 20_000) {
            return new BigDecimal("1.12");
        }
        return new BigDecimal("1.20");
    }
}