import type { Deckung, Fahrerkreis, Fahrzeugklasse, SfKlasse, Zahlweise } from '../api/tarif';

/** Ein Eintrag für eine Auswahlliste: technischer Wert und Text für die Anzeige */
export interface Auswahl<T> {
  wert: T;
  text: string;
}

export const FAHRZEUGKLASSEN: readonly Auswahl<Fahrzeugklasse>[] = [
  { wert: 'KLEINWAGEN', text: 'Kleinwagen' },
  { wert: 'KOMPAKT', text: 'Kompaktklasse' },
  { wert: 'MITTELKLASSE_KOMBI', text: 'Mittelklasse oder Kombi' },
  { wert: 'SUV', text: 'SUV' },
  { wert: 'ELEKTRO_KOMPAKT', text: 'Elektro-Kompaktwagen' },
];

export const FAHRERKREISE: readonly Auswahl<Fahrerkreis>[] = [
  { wert: 'NUR_ICH', text: 'Nur ich' },
  { wert: 'MIT_PARTNER', text: 'Ich und mein Partner oder meine Partnerin' },
  { wert: 'AUCH_UNTER_25', text: 'Auch Fahrer unter 25 Jahren' },
];

export const SF_KLASSEN: readonly Auswahl<SfKlasse>[] = [
  { wert: 'SF_0', text: 'SF 0 (noch keine schadenfreien Jahre)' },
  { wert: 'SF_HALB', text: 'SF ½' },
  { wert: 'SF_1', text: 'SF 1' },
  { wert: 'SF_2', text: 'SF 2' },
  { wert: 'SF_3', text: 'SF 3' },
  { wert: 'SF_5', text: 'SF 5' },
  { wert: 'SF_10', text: 'SF 10' },
  { wert: 'SF_15', text: 'SF 15' },
  { wert: 'SF_20', text: 'SF 20' },
  { wert: 'SF_25', text: 'SF 25' },
  { wert: 'SF_35', text: 'SF 35' },
];

export const DECKUNGEN: readonly Auswahl<Deckung>[] = [
  { wert: 'HAFTPFLICHT', text: 'Nur Haftpflicht' },
  { wert: 'TEILKASKO', text: 'Haftpflicht und Teilkasko' },
  { wert: 'VOLLKASKO', text: 'Haftpflicht und Vollkasko' },
];

export const SELBSTBETEILIGUNGEN: readonly Auswahl<300 | 500>[] = [
  { wert: 300, text: '300 €' },
  { wert: 500, text: '500 € (günstigerer Beitrag)' },
];

export const ZAHLWEISEN: readonly Auswahl<Zahlweise>[] = [
  { wert: 'JAEHRLICH', text: 'Jährlich' },
  { wert: 'MONATLICH', text: 'Monatlich (mit Aufschlag)' },
];

/** Sucht den Anzeigetext zu einem Wert */
export function textFuer<T>(liste: readonly Auswahl<T>[], wert: T): string {
  return liste.find((eintrag) => eintrag.wert === wert)?.text ?? String(wert);
}
