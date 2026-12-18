package de.kfzportal.tarif;

import java.math.BigDecimal;

public enum Fahrerkreis {

    NUR_ICH("1.00"),
    MIT_PARTNER("1.05"),
    AUCH_UNTER_25("1.35");

    private final BigDecimal faktor;

    Fahrerkreis(String faktor) {
        this.faktor = new BigDecimal(faktor);
    }

    public BigDecimal faktor() {
        return faktor;
    }
}