import { CurrencyPipe, DecimalPipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { RouterLink } from '@angular/router';

import {
  DECKUNGEN,
  FAHRERKREISE,
  FAHRZEUGKLASSEN,
  SF_KLASSEN,
  ZAHLWEISEN,
  textFuer,
} from '../auswahl';
import { TarifFormular } from '../tarif-formular';

@Component({
  imports: [CurrencyPipe, DecimalPipe, RouterLink],
  selector: 'app-zusammenfassung',
  styleUrl: './zusammenfassung.css',
  templateUrl: './zusammenfassung.html',
})
export class Zusammenfassung {
  protected readonly formular = inject(TarifFormular);

  protected readonly textFuer = textFuer;
  protected readonly fahrzeugklassen = FAHRZEUGKLASSEN;
  protected readonly fahrerkreise = FAHRERKREISE;
  protected readonly sfKlassen = SF_KLASSEN;
  protected readonly deckungen = DECKUNGEN;
  protected readonly zahlweisen = ZAHLWEISEN;
}
