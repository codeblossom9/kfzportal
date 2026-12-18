package de.kfzportal.vertrag;

import java.security.SecureRandom;
import java.util.Locale;
import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class Nummernvergabe {

    /** ohne I, O, Q, 0 und 1, damit niemand Zeichen verwechselt */
    private static final String EVB_ZEICHEN = "ABCDEFGHJKLMNPRSTUVWXYZ23456789";

    private final SecureRandom zufall = new SecureRandom();

    public String neueVertragsnummer() {
        return "KF-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase(Locale.ROOT);
    }

    /** eVB = elektronische Versicherungsbestätigung, 7 Zeichen, nötig für die Zulassung */
    public String neueEvbNummer() {
        StringBuilder evb = new StringBuilder(7);
        for (int i = 0; i < 7; i++) {
            evb.append(EVB_ZEICHEN.charAt(zufall.nextInt(EVB_ZEICHEN.length())));
        }
        return evb.toString();
    }
}