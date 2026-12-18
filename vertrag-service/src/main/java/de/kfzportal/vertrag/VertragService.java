package de.kfzportal.vertrag;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;

import de.kfzportal.common.NichtGefundenException;
import de.kfzportal.tarif.TarifErgebnis;
import de.kfzportal.tarif.Tarifrechner;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class VertragService {

    private final VertragRepository vertragRepository;
    private final Tarifrechner tarifrechner;
    private final AbschlussPruefung abschlussPruefung;
    private final Nummernvergabe nummernvergabe;
    private final Clock clock;

    public VertragService(VertragRepository vertragRepository, Tarifrechner tarifrechner,
                          AbschlussPruefung abschlussPruefung, Nummernvergabe nummernvergabe, Clock clock) {
        this.vertragRepository = vertragRepository;
        this.tarifrechner = tarifrechner;
        this.abschlussPruefung = abschlussPruefung;
        this.nummernvergabe = nummernvergabe;
        this.clock = clock;
    }

    public VertragAntwort abschliessen(NeuerVertrag anfrage) {
        // Den Beitrag rechnet immer der Server, nie das Frontend
        TarifErgebnis tarif = tarifrechner.berechne(anfrage.tarif());

        abschlussPruefung.pruefe(
                anfrage.versicherungsnehmer().geburtsdatum(),
                anfrage.beginn(),
                anfrage.tarif().fahrerkreis(),
                LocalDate.now(clock));

        Vertrag vertrag = new Vertrag(
                nummernvergabe.neueVertragsnummer(),
                nummernvergabe.neueEvbNummer(),
                anfrage,
                tarif,
                Instant.now(clock));

        return VertragAntwort.von(vertragRepository.save(vertrag));
    }

    @Transactional(readOnly = true)
    public VertragAntwort finde(String vertragsnummer) {
        return vertragRepository.findByVertragsnummer(vertragsnummer)
                .map(VertragAntwort::von)
                .orElseThrow(() -> new NichtGefundenException("Vertrag " + vertragsnummer + " gibt es nicht"));
    }
}