import { CurrencyPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import type { TarifAnfrage, TarifErgebnis } from '../api/tarif';
import { TarifService } from '../api/tarif-service';

@Component({
  imports: [CurrencyPipe, ReactiveFormsModule, RouterLink],
  selector: 'app-start',
  styleUrl: './start.css',
  templateUrl: './start.html',
})
export class Start {
  private readonly tarifService = inject(TarifService);
  private readonly router = inject(Router);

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

  /** Formular, um einen vorhandenen Vertrag aufzurufen */
  protected readonly suche = new FormGroup({
    vertragsnummer: new FormControl('', { nonNullable: true }),
  });

  constructor() {
    this.tarifService.berechnen(this.beispiel).subscribe({
      next: (ergebnis) => this.ergebnis.set(ergebnis),
      error: () => this.fehler.set('Das Backend ist nicht erreichbar. Läuft es auf Port 8080?'),
    });
  }

  protected vertragAufrufen(): void {
    const nummer = this.suche.controls.vertragsnummer.value.trim();
    if (nummer) {
      this.router.navigate(['/vertrag', nummer]);
    }
  }
}
