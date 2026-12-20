import { HttpErrorResponse } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { NonNullableFormBuilder, Validators } from '@angular/forms';
import { catchError, debounceTime, map, Observable, of, switchMap } from 'rxjs';

import type {
  Deckung,
  Fahrerkreis,
  Fahrzeugklasse,
  SfKlasse,
  TarifAnfrage,
  TarifErgebnis,
  Zahlweise,
} from '../api/tarif';
import { TarifService } from '../api/tarif-service';

/** Zustand der Preisberechnung, wie ihn die Preisbox anzeigt */
export type PreisZustand =
  | { art: 'unvollstaendig' }
  | { art: 'ok'; anfrage: TarifAnfrage; ergebnis: TarifErgebnis }
  | { art: 'fehler'; meldung: string };

const UNVOLLSTAENDIG: PreisZustand = { art: 'unvollstaendig' };

function fehlerZustand(fehler: HttpErrorResponse): PreisZustand {
  if (fehler.status === 0 || fehler.status >= 500) {
    return { art: 'fehler', meldung: 'Der Server ist gerade nicht erreichbar. Bitte später erneut versuchen.' };
  }
  return { art: 'fehler', meldung: fehler.error?.detail ?? 'Der Preis konnte nicht berechnet werden.' };
}

/** Hält die Eingaben aller Schritte und berechnet den Preis live. */
@Service()
export class TarifFormular {
  private readonly fb = inject(NonNullableFormBuilder);
  private readonly tarifService = inject(TarifService);

  readonly form = this.fb.group({
    fahrzeug: this.fb.group({
      fahrzeugklasse: this.fb.control<Fahrzeugklasse>('KOMPAKT'),
      fahrleistungKm: this.fb.control(12000, [
        Validators.required,
        Validators.min(1),
        Validators.max(100000),
      ]),
      plz: this.fb.control('', [Validators.required, Validators.pattern(/^\d{5}$/)]),
    }),
    fahrer: this.fb.group({
      fahrerkreis: this.fb.control<Fahrerkreis>('NUR_ICH'),
      sfKlasse: this.fb.control<SfKlasse>('SF_0'),
    }),
    schutz: this.fb.group({
      deckung: this.fb.control<Deckung>('VOLLKASKO'),
      selbstbeteiligungVk: this.fb.control<300 | 500>(300),
      zahlweise: this.fb.control<Zahlweise>('JAEHRLICH'),
    }),
  });

  /** Live-Preis: rechnet nach jeder Änderung neu, sobald alle Angaben gültig sind */
  readonly preis = toSignal(
    this.form.valueChanges.pipe(
      debounceTime(300),
      switchMap(() => (this.form.valid ? this.berechne(this.anfrage()) : of(UNVOLLSTAENDIG))),
    ),
    { initialValue: UNVOLLSTAENDIG },
  );

  /** Baut aus den Formularwerten die Anfrage für das Backend */
  anfrage(): TarifAnfrage {
    const { fahrzeug, fahrer, schutz } = this.form.getRawValue();
    return {
      ...fahrzeug,
      ...fahrer,
      deckung: schutz.deckung,
      selbstbeteiligungVk: schutz.deckung === 'VOLLKASKO' ? schutz.selbstbeteiligungVk : undefined,
      zahlweise: schutz.zahlweise,
    };
  }

  private berechne(anfrage: TarifAnfrage): Observable<PreisZustand> {
    return this.tarifService.berechnen(anfrage).pipe(
      map((ergebnis): PreisZustand => ({ art: 'ok', anfrage, ergebnis })),
      catchError((fehler: HttpErrorResponse) => of(fehlerZustand(fehler))),
    );
  }
}
