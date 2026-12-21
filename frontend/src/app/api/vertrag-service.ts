import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import type { Observable } from 'rxjs';

import type { NeuerVertrag, VertragAntwort } from './vertrag';

/** Spricht mit dem Vertrags-Endpunkt des vertrag-service. */
@Service()
export class VertragService {
  private readonly http = inject(HttpClient);

  abschliessen(vertrag: NeuerVertrag): Observable<VertragAntwort> {
    return this.http.post<VertragAntwort>('/api/kfz/vertraege', vertrag);
  }

  laden(vertragsnummer: string): Observable<VertragAntwort> {
    return this.http.get<VertragAntwort>(`/api/kfz/vertraege/${encodeURIComponent(vertragsnummer)}`);
  }
}
