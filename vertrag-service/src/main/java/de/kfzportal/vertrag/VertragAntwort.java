package de.kfzportal.vertrag;

import java.math.BigDecimal;
import java.time.LocalDate;

import de.kfzportal.tarif.Deckung;
import de.kfzportal.tarif.Fahrzeugklasse;
import de.kfzportal.tarif.Zahlweise;

/** Was die API über einen Vertrag zurückgibt. IBAN und Geburtsdatum bleiben bewusst draußen. */
public record VertragAntwort(
        String vertragsnummer,
        String evbNummer,
        VertragStatus status,
        String vorname,
        String nachname,
        Fahrzeugklasse fahrzeugklasse,
        String kennzeichen,
        Deckung deckung,
        LocalDate beginn,
        BigDecimal jahresbeitrag,
        Zahlweise zahlweise,
        BigDecimal rate) {

    static VertragAntwort von(Vertrag vertrag) {
        return new VertragAntwort(
                vertrag.getVertragsnummer(),
                vertrag.getEvbNummer(),
                vertrag.getStatus(),
                vertrag.getVorname(),
                vertrag.getNachname(),
                vertrag.getFahrzeugklasse(),
                vertrag.getKennzeichen(),
                vertrag.getDeckung(),
                vertrag.getBeginn(),
                vertrag.getJahresbeitrag(),
                vertrag.getZahlweise(),
                vertrag.getRate());
    }
}