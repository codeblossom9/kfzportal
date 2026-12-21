import { HttpErrorResponse } from '@angular/common/http';
import { CurrencyPipe, DatePipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { toSignal } from '@angular/core/rxjs-interop';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { catchError, map, of, switchMap } from 'rxjs';

import type { VertragAntwort } from '../../api/vertrag';
import { VertragService } from '../../api/vertrag-service';
import { DECKUNGEN, FAHRZEUGKLASSEN, ZAHLWEISEN, textFuer } from '../../tarif/auswahl';

type VertragZustand =
  | { art: 'laedt' }
  | { art: 'ok'; vertrag: VertragAntwort }
  | { art: 'fehler'; meldung: string };

@Component({
  imports: [CurrencyPipe, DatePipe, RouterLink],
  selector: 'app-vertrag-seite',
  styleUrl: './vertrag-seite.css',
  templateUrl: './vertrag-seite.html',
})
export class VertragSeite {
  private readonly route = inject(ActivatedRoute);
  private readonly vertragService = inject(VertragService);

  protected readonly textFuer = textFuer;
  protected readonly fahrzeugklassen = FAHRZEUGKLASSEN;
  protected readonly deckungen = DECKUNGEN;
  protected readonly zahlweisen = ZAHLWEISEN;

  /** Lädt den Vertrag zur Nummer aus der URL, auch nach einem Neuladen der Seite */
  protected readonly zustand = toSignal(
    this.route.paramMap.pipe(
      map((params) => params.get('vertragsnummer') ?? ''),
      switchMap((nummer) =>
        this.vertragService.laden(nummer).pipe(
          map((vertrag): VertragZustand => ({ art: 'ok', vertrag })),
          catchError((fehler: HttpErrorResponse) =>
            of<VertragZustand>({
              art: 'fehler',
              meldung:
                fehler.status === 404
                  ? `Zur Nummer ${nummer} gibt es keinen Vertrag.`
                  : 'Der Vertrag konnte gerade nicht geladen werden.',
            }),
          ),
        ),
      ),
    ),
    { initialValue: { art: 'laedt' } as VertragZustand },
  );
}
