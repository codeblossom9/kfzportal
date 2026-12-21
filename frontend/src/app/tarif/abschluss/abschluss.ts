import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import type { ProblemAntwort } from '../../api/problem';
import type { NeuerVertrag } from '../../api/vertrag';
import { VertragService } from '../../api/vertrag-service';
import { TarifFormular } from '../tarif-formular';

type FeldName =
  | 'vorname'
  | 'nachname'
  | 'email'
  | 'geburtsdatum'
  | 'beginn'
  | 'kennzeichen'
  | 'iban'
  | 'bedingungenAkzeptiert';

/** Meldungen für Fehler, die das Formular selbst erkennt */
const MELDUNGEN: Record<FeldName, string> = {
  vorname: 'Bitte den Vornamen angeben.',
  nachname: 'Bitte den Nachnamen angeben.',
  email: 'Bitte eine gültige E-Mail-Adresse angeben.',
  geburtsdatum: 'Bitte das Geburtsdatum angeben.',
  beginn: 'Bitte den Versicherungsbeginn angeben.',
  kennzeichen: 'Bitte wie MS-EM 123 schreiben oder leer lassen.',
  iban: 'Bitte die IBAN angeben.',
  bedingungenAkzeptiert: 'Bitte die Versicherungsbedingungen akzeptieren.',
};

/** Gleiche Regel wie @Pattern am Feld kennzeichen im Backend */
const KENNZEICHEN = /^[A-ZÄÖÜ]{1,3}-[A-Z]{1,2} [1-9][0-9]{0,3}[EH]?$/;

/** Datum von morgen im Format JJJJ-MM-TT, wie es input type="date" erwartet */
function morgen(): string {
  const datum = new Date();
  datum.setDate(datum.getDate() + 1);
  const monat = String(datum.getMonth() + 1).padStart(2, '0');
  const tag = String(datum.getDate()).padStart(2, '0');
  return `${datum.getFullYear()}-${monat}-${tag}`;
}

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-abschluss',
  styleUrl: './abschluss.css',
  templateUrl: './abschluss.html',
})
export class Abschluss {
  private readonly fb = inject(NonNullableFormBuilder);
  private readonly router = inject(Router);
  private readonly vertragService = inject(VertragService);
  private readonly tarif = inject(TarifFormular);

  protected readonly form = this.fb.group({
    vorname: ['', [Validators.required, Validators.maxLength(100)]],
    nachname: ['', [Validators.required, Validators.maxLength(100)]],
    email: ['', [Validators.required, Validators.email, Validators.maxLength(200)]],
    geburtsdatum: ['', Validators.required],
    beginn: [morgen(), Validators.required],
    kennzeichen: ['', Validators.pattern(KENNZEICHEN)],
    iban: ['', Validators.required],
    bedingungenAkzeptiert: [false, Validators.requiredTrue],
  });

  protected readonly sendet = signal(false);
  protected readonly fehler = signal<string | null>(null);

  /** Meldung unter einem Feld: zuerst die vom Backend, sonst unsere eigene */
  protected fehlerText(name: FeldName): string | null {
    const control = this.form.controls[name];
    if (!control.touched || control.valid) {
      return null;
    }
    return control.errors?.['server'] ?? MELDUNGEN[name];
  }

  protected abschliessen(): void {
    this.fehler.set(null);
    if (this.tarif.form.invalid) {
      this.fehler.set('Bitte zuerst den Tarif vollständig berechnen.');
      return;
    }
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const werte = this.form.getRawValue();
    const vertrag: NeuerVertrag = {
      tarif: this.tarif.anfrage(),
      versicherungsnehmer: {
        vorname: werte.vorname,
        nachname: werte.nachname,
        email: werte.email,
        geburtsdatum: werte.geburtsdatum,
      },
      beginn: werte.beginn,
      kennzeichen: werte.kennzeichen.trim() || undefined,
      iban: werte.iban,
      bedingungenAkzeptiert: werte.bedingungenAkzeptiert,
    };

    this.sendet.set(true);
    this.vertragService.abschliessen(vertrag).subscribe({
      next: (antwort) => {
        this.tarif.form.reset();
        this.router.navigate(['/vertrag', antwort.vertragsnummer]);
      },
      error: (fehler: HttpErrorResponse) => {
        this.sendet.set(false);
        this.zeigeFehler(fehler);
      },
    });
  }

  private zeigeFehler(fehler: HttpErrorResponse): void {
    const problem = fehler.error as ProblemAntwort | null;

    if (fehler.status === 400 && problem?.feldfehler) {
      const ohneFeld: string[] = [];
      for (const [feld, meldung] of Object.entries(problem.feldfehler)) {
        const control = this.form.get(feld.replace('versicherungsnehmer.', ''));
        if (control) {
          control.setErrors({ server: meldung });
          control.markAsTouched();
        } else {
          ohneFeld.push(`${feld}: ${meldung}`);
        }
      }
      this.fehler.set(ohneFeld.length > 0 ? ohneFeld.join(', ') : 'Bitte die markierten Felder prüfen.');
    } else if (fehler.status === 422 && problem?.detail) {
      this.fehler.set(problem.detail);
    } else {
      this.fehler.set('Der Vertrag konnte gerade nicht abgeschlossen werden. Bitte später erneut versuchen.');
    }
  }
}
