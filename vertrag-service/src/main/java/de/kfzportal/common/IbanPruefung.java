package de.kfzportal.common;

import java.util.Locale;

/** Prüft deutsche IBANs: Ländercode DE, 22 Zeichen und Prüfziffer nach ISO 7064 (Modulo 97). */
public final class IbanPruefung {

    private IbanPruefung() {
    }

    public static boolean istGueltig(String iban) {
        if (iban == null) {
            return false;
        }
        String normal = normalisiere(iban);
        if (!normal.matches("DE\\d{20}")) {
            return false;
        }
        // Ländercode und Prüfziffer ans Ende, Buchstaben als Zahlen (A = 10 … Z = 35)
        String umgestellt = normal.substring(4) + normal.substring(0, 4);
        int rest = 0;
        for (char zeichen : umgestellt.toCharArray()) {
            String ziffern = Character.isLetter(zeichen)
                    ? String.valueOf(zeichen - 'A' + 10)
                    : String.valueOf(zeichen);
            for (char ziffer : ziffern.toCharArray()) {
                rest = (rest * 10 + (ziffer - '0')) % 97;
            }
        }
        return rest == 1;
    }

    public static String normalisiere(String iban) {
        return iban.replace(" ", "").toUpperCase(Locale.ROOT);
    }
}