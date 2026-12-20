import { CurrencyPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

import type { TarifAnfrage, TarifErgebnis } from '../api/tarif';
import { TarifService } from '../api/tarif-service';

@Component({
  imports: [CurrencyPipe, RouterLink],
  selector: 'app-start',
  styleUrl: './start.css',
  templateUrl: './start.html',
})
export class Start {
  private readonly tarifService = inject(TarifService);

  /** Beispiel-Anfrage für die Startseite */
  protected readonly beispiel: TarifAnfrage = {
    fahrzeugklasse: 'KOMPAKT',
    fahrleistungKm: 12000,
    plz: '48143',
    fahrerkreis: 'NUR_ICH',
    sfKlasse: 'SF_5',
    deckung: 'VOLLKASKO',
    selbstbeteiligungVk: 300,
    zahlweise: 'JAEHRLICH',
  };

  protected readonly ergebnis = signal<TarifErgebnis | null>(null);
  protected readonly fehler = signal<string | null>(null);

  constructor() {
    this.tarifService.berechnen(this.beispiel).subscribe({
      next: (ergebnis) => this.ergebnis.set(ergebnis),
      error: () => this.fehler.set('Das Backend ist nicht erreichbar. Läuft es auf Port 8080?'),
    });
  }
}
