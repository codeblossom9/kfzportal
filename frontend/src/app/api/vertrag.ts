// Spiegelt die Java-Typen aus de.kfzportal.vertrag.

import type { Deckung, Fahrzeugklasse, TarifAnfrage, Zahlweise } from './tarif';

export interface Versicherungsnehmer {
  vorname: string;
  nachname: string;
  email: string;
  /** Datum im ISO-Format, z. B. "1994-05-12" */
  geburtsdatum: string;
}

/** Anfrage an POST /api/kfz/vertraege */
export interface NeuerVertrag {
  tarif: TarifAnfrage;
  versicherungsnehmer: Versicherungsnehmer;
  /** Versicherungsbeginn im ISO-Format */
  beginn: string;
  /** leer bei Neuzulassung */
  kennzeichen?: string;
  iban: string;
  bedingungenAkzeptiert: boolean;
}

export type VertragStatus = 'AKTIV' | 'GEKUENDIGT';

/** Antwort von POST /api/kfz/vertraege und GET /api/kfz/vertraege/{vertragsnummer} */
export interface VertragAntwort {
  vertragsnummer: string;
  evbNummer: string;
  status: VertragStatus;
  vorname: string;
  nachname: string;
  fahrzeugklasse: Fahrzeugklasse;
  kennzeichen: string | null;
  deckung: Deckung;
  beginn: string;
  jahresbeitrag: number;
  zahlweise: Zahlweise;
  rate: number;
}
