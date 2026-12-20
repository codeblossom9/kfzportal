import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import type { Observable } from 'rxjs';

import type { TarifAnfrage, TarifErgebnis } from './tarif';

/** Spricht mit dem Tarif-Endpunkt des vertrag-service. */
@Service()
export class TarifService {
  private readonly http = inject(HttpClient);

  berechnen(anfrage: TarifAnfrage): Observable<TarifErgebnis> {
    return this.http.post<TarifErgebnis>('/api/kfz/tarife/berechnen', anfrage);
  }
}
