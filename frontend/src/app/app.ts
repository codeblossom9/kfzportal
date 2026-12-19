import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

import type { TarifAnfrage } from './api/tarif';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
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
}
