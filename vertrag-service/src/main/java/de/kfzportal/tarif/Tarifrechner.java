package de.kfzportal.tarif;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Component;

/**
 * Berechnet den Beitrag einer fiktiven Kfz-Versicherung.
 *
 * Haftpflicht = 400 € × Fahrzeug × Region × SF-Beitragssatz × Kilometer × Fahrerkreis
 * Teilkasko   = 120 € × Fahrzeug × Region × Kilometer (ohne SF-Rabatt)
 * Vollkasko   = 380 € × Fahrzeug × Region × SF-Beitragssatz × Kilometer × Fahrerkreis × Selbstbeteiligung
 * Monatliche Zahlung: 5 % Zuschlag. Jeder Teilbetrag wird kaufmännisch auf Cent gerundet.
 */
@Component
public class Tarifrechner {

    static final BigDecimal GRUND_HAFTPFLICHT = new BigDecimal("400");
    static final BigDecimal GRUND_TEILKASKO = new BigDecimal("120");
    static final BigDecimal GRUND_VOLLKASKO = new BigDecimal("380");
    static final BigDecimal RABATT_SB_500 = new BigDecimal("0.90");
    static final BigDecimal ZUSCHLAG_MONATLICH = new BigDecimal("1.05");

    public TarifErgebnis berechne(TarifAnfrage anfrage) {
        Regionalklasse region = Regionalklasse.fuerPlz(anfrage.plz());
        BigDecimal fahrzeug = anfrage.fahrzeugklasse().faktor();
        BigDecimal km = Fahrleistung.faktorFuer(anfrage.fahrleistungKm());
        BigDecimal sf = anfrage.sfKlasse().anteil();
        BigDecimal fahrer = anfrage.fahrerkreis().faktor();

        BigDecimal haftpflicht = geld(GRUND_HAFTPFLICHT
                .multiply(fahrzeug).multiply(region.faktor()).multiply(sf).multiply(km).multiply(fahrer));

        BigDecimal kasko = switch (anfrage.deckung()) {
            case HAFTPFLICHT -> geld(BigDecimal.ZERO);
            // Teilkasko kennt weder SF-Klasse noch Fahrerkreis
            case TEILKASKO -> geld(GRUND_TEILKASKO
                    .multiply(fahrzeug).multiply(region.faktor()).multiply(km));
            case VOLLKASKO -> geld(GRUND_VOLLKASKO
                    .multiply(fahrzeug).multiply(region.faktor()).multiply(sf).multiply(km).multiply(fahrer)
                    .multiply(faktorSelbstbeteiligung(anfrage.selbstbeteiligungVk())));
        };

        BigDecimal netto = haftpflicht.add(kasko);
        boolean monatlich = anfrage.zahlweise() == Zahlweise.MONATLICH;
        BigDecimal jahresbeitrag = monatlich ? geld(netto.multiply(ZUSCHLAG_MONATLICH)) : netto;
        BigDecimal rate = monatlich
                ? jahresbeitrag.divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP)
                : jahresbeitrag;

        return new TarifErgebnis(
                region,
                anfrage.fahrzeugklasse().typklasse(),
                anfrage.sfKlasse().beitragssatzProzent(),
                haftpflicht,
                kasko,
                jahresbeitrag.subtract(netto),
                jahresbeitrag,
                rate);
    }

    private static BigDecimal faktorSelbstbeteiligung(Integer selbstbeteiligung) {
        if (selbstbeteiligung == null || (selbstbeteiligung != 300 && selbstbeteiligung != 500)) {
            throw new IllegalArgumentException("Die Selbstbeteiligung in der Vollkasko muss 300 oder 500 Euro sein");
        }
        return selbstbeteiligung == 500 ? RABATT_SB_500 : BigDecimal.ONE;
    }

    private static BigDecimal geld(BigDecimal betrag) {
        return betrag.setScale(2, RoundingMode.HALF_UP);
    }
}