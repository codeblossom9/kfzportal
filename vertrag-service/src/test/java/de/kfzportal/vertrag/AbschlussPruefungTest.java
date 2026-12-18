package de.kfzportal.vertrag;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;

import de.kfzportal.common.FachlicherFehlerException;
import de.kfzportal.tarif.Fahrerkreis;

import org.junit.jupiter.api.Test;

class AbschlussPruefungTest {

    private static final LocalDate HEUTE = LocalDate.of(2026, 12, 16);
    private static final LocalDate BEGINN = LocalDate.of(2027, 1, 1);

    private final AbschlussPruefung pruefung = new AbschlussPruefung();

    @Test
    void akzeptiertEinenGueltigenAbschluss() {
        assertThatCode(() -> pruefung.pruefe(LocalDate.of(1994, 5, 12), BEGINN, Fahrerkreis.NUR_ICH, HEUTE))
                .doesNotThrowAnyException();
    }

    @Test
    void erlaubtBeginnAmHeutigenTag() {
        assertThatCode(() -> pruefung.pruefe(LocalDate.of(1994, 5, 12), HEUTE, Fahrerkreis.NUR_ICH, HEUTE))
                .doesNotThrowAnyException();
    }

    @Test
    void lehntBeginnInDerVergangenheitAb() {
        assertThatThrownBy(() -> pruefung.pruefe(LocalDate.of(1994, 5, 12), HEUTE.minusDays(1), Fahrerkreis.NUR_ICH, HEUTE))
                .isInstanceOf(FachlicherFehlerException.class)
                .hasMessageContaining("Vergangenheit");
    }

    @Test
    void lehntMinderjaehrigeAb() {
        assertThatThrownBy(() -> pruefung.pruefe(LocalDate.of(2009, 3, 1), BEGINN, Fahrerkreis.AUCH_UNTER_25, HEUTE))
                .isInstanceOf(FachlicherFehlerException.class)
                .hasMessageContaining("mindestens 18");
    }

    @Test
    void verlangtPassendenFahrerkreisUnter25() {
        assertThatThrownBy(() -> pruefung.pruefe(LocalDate.of(2005, 3, 1), BEGINN, Fahrerkreis.NUR_ICH, HEUTE))
                .isInstanceOf(FachlicherFehlerException.class)
                .hasMessageContaining("AUCH_UNTER_25");
    }

    @Test
    void erlaubtJungeFahrerMitPassendemFahrerkreis() {
        assertThatCode(() -> pruefung.pruefe(LocalDate.of(2005, 3, 1), BEGINN, Fahrerkreis.AUCH_UNTER_25, HEUTE))
                .doesNotThrowAnyException();
    }

    @Test
    void zaehltDen25GeburtstagAmVertragsbeginnMit() {
        assertThatCode(() -> pruefung.pruefe(LocalDate.of(2002, 1, 1), BEGINN, Fahrerkreis.NUR_ICH, HEUTE))
                .doesNotThrowAnyException();
    }
}