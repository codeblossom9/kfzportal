package de.kfzportal.common;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class IbanPruefungTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "DE89370400440532013000",
            "DE89 3704 0044 0532 0130 00",
            "de89 3704 0044 0532 0130 00"})
    void erkenntGueltigeDeutscheIban(String iban) {
        assertThat(IbanPruefung.istGueltig(iban)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "DE89370400440532013001",      // Prüfziffer passt nicht
            "DE8937040044053201300",       // eine Stelle zu kurz
            "AT611904300234573201",        // gültig, aber nicht deutsch
            "DE89 3704 0044 0532 0130 0X"})
    void lehntUngueltigeIbanAb(String iban) {
        assertThat(IbanPruefung.istGueltig(iban)).isFalse();
    }

    @Test
    void behandeltNullAlsUngueltig() {
        assertThat(IbanPruefung.istGueltig(null)).isFalse();
    }
}