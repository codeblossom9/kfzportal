// Spiegelt die Java-Typen aus de.kfzportal.tarif.
// Aus jedem Java-Enum wird ein Union-Typ mit denselben Namen als Strings.

export type Fahrzeugklasse = 'KLEINWAGEN' | 'KOMPAKT' | 'MITTELKLASSE_KOMBI' | 'SUV' | 'ELEKTRO_KOMPAKT';

export type Regionalklasse = 'R1' | 'R2' | 'R3' | 'R4';

export type SfKlasse =
  | 'SF_0' | 'SF_HALB' | 'SF_1' | 'SF_2' | 'SF_3' | 'SF_5'
  | 'SF_10' | 'SF_15' | 'SF_20' | 'SF_25' | 'SF_35';

export type Fahrerkreis = 'NUR_ICH' | 'MIT_PARTNER' | 'AUCH_UNTER_25';

export type Deckung = 'HAFTPFLICHT' | 'TEILKASKO' | 'VOLLKASKO';

export type Zahlweise = 'JAEHRLICH' | 'MONATLICH';

/** Anfrage an POST /api/kfz/tarife/berechnen */
export interface TarifAnfrage {
  fahrzeugklasse: Fahrzeugklasse;
  fahrleistungKm: number;
  plz: string;
  fahrerkreis: Fahrerkreis;
  sfKlasse: SfKlasse;
  deckung: Deckung;
  /** nur bei Vollkasko */
  selbstbeteiligungVk?: 300 | 500;
  zahlweise: Zahlweise;
}

/** Antwort der Tarifberechnung. BigDecimal kommt im JSON als Zahl an. */
export interface TarifErgebnis {
  regionalklasse: Regionalklasse;
  typklasse: number;
  beitragssatzProzent: number;
  haftpflicht: number;
  kasko: number;
  zuschlagZahlweise: number;
  jahresbeitrag: number;
  rate: number;
}
