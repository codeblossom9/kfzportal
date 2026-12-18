package de.kfzportal.vertrag;

import java.time.LocalDate;
import java.time.Period;

import de.kfzportal.common.FachlicherFehlerException;
import de.kfzportal.tarif.Fahrerkreis;

import org.springframework.stereotype.Component;

/** Fachliche Regeln für den Abschluss. Verstöße führen zu Status 422. */
@Component
public class AbschlussPruefung {

    public void pruefe(LocalDate geburtsdatum, LocalDate beginn, Fahrerkreis fahrerkreis, LocalDate heute) {
        if (beginn.isBefore(heute)) {
            throw new FachlicherFehlerException("Der Versicherungsbeginn darf nicht in der Vergangenheit liegen");
        }

        int alterBeiBeginn = Period.between(geburtsdatum, beginn).getYears();

        if (alterBeiBeginn < 18) {
            throw new FachlicherFehlerException(
                    "Die versicherte Person muss bei Vertragsbeginn mindestens 18 Jahre alt sein");
        }
        if (alterBeiBeginn < 25 && fahrerkreis != Fahrerkreis.AUCH_UNTER_25) {
            throw new FachlicherFehlerException(
                    "Bei Fahrern unter 25 muss der Fahrerkreis AUCH_UNTER_25 gewählt sein");
        }
    }
}