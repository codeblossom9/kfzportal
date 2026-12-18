package de.kfzportal.tarif;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kfz/tarife")
public class TarifController {

    private final Tarifrechner tarifrechner;

    public TarifController(Tarifrechner tarifrechner) {
        this.tarifrechner = tarifrechner;
    }

    @PostMapping("/berechnen")
    public TarifErgebnis berechnen(@Valid @RequestBody TarifAnfrage anfrage) {
        return tarifrechner.berechne(anfrage);
    }
}