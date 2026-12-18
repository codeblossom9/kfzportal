package de.kfzportal.vertrag;

import java.net.URI;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kfz/vertraege")
public class VertragController {

    private final VertragService vertragService;

    public VertragController(VertragService vertragService) {
        this.vertragService = vertragService;
    }

    @PostMapping
    public ResponseEntity<VertragAntwort> abschliessen(@Valid @RequestBody NeuerVertrag anfrage) {
        VertragAntwort vertrag = vertragService.abschliessen(anfrage);
        return ResponseEntity
                .created(URI.create("/api/kfz/vertraege/" + vertrag.vertragsnummer()))
                .body(vertrag);
    }

    @GetMapping("/{vertragsnummer}")
    public VertragAntwort finde(@PathVariable String vertragsnummer) {
        return vertragService.finde(vertragsnummer);
    }
}