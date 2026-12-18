package de.kfzportal.tarif;

import java.math.BigDecimal;

/** Schadenfreiheitsklassen mit vereinfachten Beitragssätzen in Prozent. */
public enum SfKlasse {

    SF_0(100),
    SF_HALB(85),
    SF_1(70),
    SF_2(65),
    SF_3(60),
    SF_5(52),
    SF_10(42),
    SF_15(36),
    SF_20(32),
    SF_25(30),
    SF_35(25);

    private final int beitragssatzProzent;

    SfKlasse(int beitragssatzProzent) {
        this.beitragssatzProzent = beitragssatzProzent;
    }

    public int beitragssatzProzent() {
        return beitragssatzProzent;
    }

    /** Beitragssatz als Faktor, z. B. 52 % → 0.52 */
    public BigDecimal anteil() {
        return BigDecimal.valueOf(beitragssatzProzent).movePointLeft(2);
    }
}