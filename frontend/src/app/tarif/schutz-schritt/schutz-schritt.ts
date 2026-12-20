import { Component, inject } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import { DECKUNGEN, SELBSTBETEILIGUNGEN, ZAHLWEISEN } from '../auswahl';
import { TarifFormular } from '../tarif-formular';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-schutz-schritt',
  styleUrl: './schutz-schritt.css',
  templateUrl: './schutz-schritt.html',
})
export class SchutzSchritt {
  private readonly router = inject(Router);

  protected readonly gruppe = inject(TarifFormular).form.controls.schutz;
  protected readonly deckungen = DECKUNGEN;
  protected readonly selbstbeteiligungen = SELBSTBETEILIGUNGEN;
  protected readonly zahlweisen = ZAHLWEISEN;

  protected weiter(): void {
    if (this.gruppe.invalid) {
      this.gruppe.markAllAsTouched();
      return;
    }
    this.router.navigate(['/tarif/zusammenfassung']);
  }
}
