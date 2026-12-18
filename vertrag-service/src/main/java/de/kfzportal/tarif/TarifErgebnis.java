package de.kfzportal.tarif;

import java.math.BigDecimal;

public record TarifErgebnis(
        Regionalklasse regionalklasse,
        int typklasse,
        int beitragssatzProzent,
        BigDecimal haftpflicht,
        BigDecimal kasko,
        BigDecimal zuschlagZahlweise,
        BigDecimal jahresbeitrag,
        BigDecimal rate) {
}