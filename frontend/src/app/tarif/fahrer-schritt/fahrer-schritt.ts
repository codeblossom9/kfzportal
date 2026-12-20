import { Component, inject } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import { FAHRERKREISE, SF_KLASSEN } from '../auswahl';
import { TarifFormular } from '../tarif-formular';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-fahrer-schritt',
  styleUrl: './fahrer-schritt.css',
  templateUrl: './fahrer-schritt.html',
})
export class FahrerSchritt {
  private readonly router = inject(Router);

  protected readonly gruppe = inject(TarifFormular).form.controls.fahrer;
  protected readonly fahrerkreise = FAHRERKREISE;
  protected readonly sfKlassen = SF_KLASSEN;

  protected weiter(): void {
    if (this.gruppe.invalid) {
      this.gruppe.markAllAsTouched();
      return;
    }
    this.router.navigate(['/tarif/schutz']);
  }
}
