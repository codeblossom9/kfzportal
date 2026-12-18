package de.kfzportal.tarif;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TarifrechnerTest {

    private final Tarifrechner rechner = new Tarifrechner();

    /** Standardfall aus der Vorschau: Kompaktklasse, 12.000 km, PLZ 48143, nur ich, SF 5 */
    private static TarifAnfrage standard(Deckung deckung, Integer selbstbeteiligung, Zahlweise zahlweise) {
        return new TarifAnfrage(Fahrzeugklasse.KOMPAKT, 12_000, "48143", Fahrerkreis.NUR_ICH,
                SfKlasse.SF_5, deckung, selbstbeteiligung, zahlweise);
    }

    @ParameterizedTest
    @CsvSource({"30159, R1", "50667, R2", "48143, R3", "10115, R4"})
    void ordnetPlzDerRegionalklasseZu(String plz, Regionalklasse erwartet) {
        assertThat(Regionalklasse.fuerPlz(plz)).isEqualTo(erwartet);
    }

    @ParameterizedTest
    @CsvSource({"6000, 0.90", "6001, 0.95", "12000, 1.00", "20000, 1.12", "25000, 1.20"})
    void stuftDieFahrleistungEin(int km, BigDecimal erwartet) {
        assertThat(Fahrleistung.faktorFuer(km)).isEqualByComparingTo(erwartet);
    }

    @Test
    void berechnetVollkaskoBeiJaehrlicherZahlung() {
        TarifErgebnis ergebnis = rechner.berechne(standard(Deckung.VOLLKASKO, 300, Zahlweise.JAEHRLICH));

        assertThat(ergebnis.regionalklasse()).isEqualTo(Regionalklasse.R3);
        assertThat(ergebnis.typklasse()).isEqualTo(16);
        assertThat(ergebnis.beitragssatzProzent()).isEqualTo(52);
        assertThat(ergebnis.haftpflicht()).isEqualByComparingTo("228.80");   // 400 × 1,10 × 0,52
        assertThat(ergebnis.kasko()).isEqualByComparingTo("217.36");         // 380 × 1,10 × 0,52
        assertThat(ergebnis.zuschlagZahlweise()).isEqualByComparingTo("0");
        assertThat(ergebnis.jahresbeitrag()).isEqualByComparingTo("446.16");
        assertThat(ergebnis.rate()).isEqualByComparingTo("446.16");
    }

    @Test
    void schlaegtBeiMonatlicherZahlungFuenfProzentAuf() {
        TarifErgebnis ergebnis = rechner.berechne(standard(Deckung.VOLLKASKO, 300, Zahlweise.MONATLICH));

        assertThat(ergebnis.jahresbeitrag()).isEqualByComparingTo("468.47");  // 446,16 × 1,05
        assertThat(ergebnis.zuschlagZahlweise()).isEqualByComparingTo("22.31");
        assertThat(ergebnis.rate()).isEqualByComparingTo("39.04");            // 468,47 / 12
    }

    @Test
    void rechnetTeilkaskoOhneSfRabatt() {
        TarifErgebnis ergebnis = rechner.berechne(standard(Deckung.TEILKASKO, null, Zahlweise.JAEHRLICH));

        assertThat(ergebnis.kasko()).isEqualByComparingTo("132.00");          // 120 × 1,10
        assertThat(ergebnis.jahresbeitrag()).isEqualByComparingTo("360.80");
    }

    @Test
    void rechnetNurHaftpflicht() {
        TarifErgebnis ergebnis = rechner.berechne(standard(Deckung.HAFTPFLICHT, null, Zahlweise.JAEHRLICH));

        assertThat(ergebnis.kasko()).isEqualByComparingTo("0");
        assertThat(ergebnis.jahresbeitrag()).isEqualByComparingTo("228.80");
    }

    @Test
    void machtVollkaskoMitHoehererSelbstbeteiligungGuenstiger() {
        TarifErgebnis ergebnis = rechner.berechne(standard(Deckung.VOLLKASKO, 500, Zahlweise.JAEHRLICH));

        assertThat(ergebnis.kasko()).isEqualByComparingTo("195.62");          // 217,36 × 0,9
        assertThat(ergebnis.jahresbeitrag()).isEqualByComparingTo("424.42");
    }

    @Test
    void rundetKaufmaennischAufCent() {
        // 400 × 1,10 × 1,00 × 0,85 × 0,95 × 1,05 = 373,065 → 373,07
        TarifAnfrage anfrage = new TarifAnfrage(Fahrzeugklasse.ELEKTRO_KOMPAKT, 9_000, "50667",
                Fahrerkreis.MIT_PARTNER, SfKlasse.SF_HALB, Deckung.HAFTPFLICHT, null, Zahlweise.JAEHRLICH);

        assertThat(rechner.berechne(anfrage).jahresbeitrag()).isEqualByComparingTo("373.07");
    }

    @Test
    void berechnetDenTeuerstenFall() {
        TarifAnfrage anfrage = new TarifAnfrage(Fahrzeugklasse.SUV, 25_000, "10115",
                Fahrerkreis.AUCH_UNTER_25, SfKlasse.SF_0, Deckung.VOLLKASKO, 300, Zahlweise.JAEHRLICH);

        TarifErgebnis ergebnis = rechner.berechne(anfrage);

        assertThat(ergebnis.haftpflicht()).isEqualByComparingTo("1053.00");
        assertThat(ergebnis.kasko()).isEqualByComparingTo("1000.35");
        assertThat(ergebnis.jahresbeitrag()).isEqualByComparingTo("2053.35");
    }

    @Test
    void lehntUngueltigeSelbstbeteiligungAb() {
        assertThatThrownBy(() -> rechner.berechne(standard(Deckung.VOLLKASKO, 400, Zahlweise.JAEHRLICH)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("300 oder 500");
    }

    @Test
    void lehntUngueltigePlzAb() {
        TarifAnfrage anfrage = new TarifAnfrage(Fahrzeugklasse.KOMPAKT, 12_000, "4814", Fahrerkreis.NUR_ICH,
                SfKlasse.SF_5, Deckung.HAFTPFLICHT, null, Zahlweise.JAEHRLICH);

        assertThatThrownBy(() -> rechner.berechne(anfrage))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("5 Ziffern");
    }
}