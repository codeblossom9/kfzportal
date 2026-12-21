import { registerLocaleData } from '@angular/common';
import localeDe from '@angular/common/locales/de';
import { LOCALE_ID, signal } from '@angular/core';
import { TestBed } from '@angular/core/testing';

import type { TarifAnfrage } from '../../api/tarif';
import { TarifFormular, type PreisZustand } from '../tarif-formular';
import { PreisBox } from './preis-box';

registerLocaleData(localeDe);

const ANFRAGE: TarifAnfrage = {
  fahrzeugklasse: 'KOMPAKT',
  fahrleistungKm: 12000,
  plz: '48143',
  fahrerkreis: 'NUR_ICH',
  sfKlasse: 'SF_5',
  deckung: 'VOLLKASKO',
  selbstbeteiligungVk: 300,
  zahlweise: 'MONATLICH',
};

describe('PreisBox', () => {
  // Ersatz für den echten TarifFormular: nur das Signal, das die Preisbox liest
  const preis = signal<PreisZustand>({ art: 'unvollstaendig' });

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PreisBox],
      providers: [
        { provide: TarifFormular, useValue: { preis } },
        { provide: LOCALE_ID, useValue: 'de-DE' },
      ],
    }).compileComponents();
  });

  it('bittet um Angaben, solange kein Preis da ist', async () => {
    preis.set({ art: 'unvollstaendig' });
    const fixture = TestBed.createComponent(PreisBox);
    await fixture.whenStable();

    expect(fixture.nativeElement.textContent).toContain('sobald alle Angaben vollständig sind');
  });

  it('zeigt bei monatlicher Zahlweise die Rate und den Jahresbeitrag', async () => {
    preis.set({
      art: 'ok',
      anfrage: ANFRAGE,
      ergebnis: {
        regionalklasse: 'R3',
        typklasse: 16,
        beitragssatzProzent: 52,
        haftpflicht: 228.8,
        kasko: 217.36,
        zuschlagZahlweise: 22.31,
        jahresbeitrag: 468.47,
        rate: 39.04,
      },
    });
    const fixture = TestBed.createComponent(PreisBox);
    await fixture.whenStable();

    const text: string = fixture.nativeElement.textContent;
    expect(text).toContain('39,04');
    expect(text).toContain('im Monat');
    expect(text).toContain('468,47');
  });
});
