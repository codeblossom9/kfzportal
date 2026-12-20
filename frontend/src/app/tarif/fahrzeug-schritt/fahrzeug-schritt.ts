import { Component, inject } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { FAHRZEUGKLASSEN } from '../auswahl';
import { TarifFormular } from '../tarif-formular';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-fahrzeug-schritt',
  styleUrl: './fahrzeug-schritt.css',
  templateUrl: './fahrzeug-schritt.html',
})
export class FahrzeugSchritt {
  private readonly router = inject(Router);

  protected readonly gruppe = inject(TarifFormular).form.controls.fahrzeug;
  protected readonly fahrzeugklassen = FAHRZEUGKLASSEN;

  protected weiter(): void {
    if (this.gruppe.invalid) {
      this.gruppe.markAllAsTouched();
      return;
    }
    this.router.navigate(['/tarif/fahrer']);
  }
}
