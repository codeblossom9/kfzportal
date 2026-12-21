import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideRouter } from '@angular/router';

import type { TarifAnfrage } from '../../api/tarif';
import { TarifFormular } from '../tarif-formular';
import { Abschluss } from './abschluss';

const ANFRAGE: TarifAnfrage = {
  fahrzeugklasse: 'KOMPAKT',
  fahrleistungKm: 12000,
  plz: '48143',
  fahrerkreis: 'NUR_ICH',
  sfKlasse: 'SF_5',
  deckung: 'VOLLKASKO',
  selbstbeteiligungVk: 300,
  zahlweise: 'JAEHRLICH',
};

/** Schreibt einen Wert in ein Eingabefeld, so wie es ein Mensch tun würde */
function eingeben(fixture: ComponentFixture<Abschluss>, name: string, wert: string): void {
  const input: HTMLInputElement = fixture.nativeElement.querySelector(`[formcontrolname="${name}"]`);
  input.value = wert;
  input.dispatchEvent(new Event('input'));
}

function absenden(fixture: ComponentFixture<Abschluss>): void {
  fixture.nativeElement.querySelector('form').dispatchEvent(new Event('submit'));
}

describe('Abschluss', () => {
  let fixture: ComponentFixture<Abschluss>;
  let http: HttpTestingController;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Abschluss],
      providers: [
        provideRouter([]),
        provideHttpClientTesting(),
        // Ersatz für den echten TarifFormular: ein gültiger, fertig berechneter Tarif
        { provide: TarifFormular, useValue: { form: { invalid: false, reset: () => {} }, anfrage: () => ANFRAGE } },
      ],
    }).compileComponents();

    http = TestBed.inject(HttpTestingController);
    fixture = TestBed.createComponent(Abschluss);
    await fixture.whenStable();
  });

  afterEach(() => {
    // Prüft, dass keine unerwartete Anfrage offen geblieben ist
    http.verify();
  });

  it('schickt nichts ab, solange Pflichtfelder fehlen', async () => {
    absenden(fixture);
    await fixture.whenStable();

    http.expectNone('/api/kfz/vertraege');
    expect(fixture.nativeElement.textContent).toContain('Bitte den Vornamen angeben.');
  });

  it('zeigt einen Feldfehler vom Backend direkt am Feld', async () => {
    eingeben(fixture, 'vorname', 'Erika');
    eingeben(fixture, 'nachname', 'Mustermann');
    eingeben(fixture, 'email', 'erika@example.de');
    eingeben(fixture, 'geburtsdatum', '1994-05-12');
    eingeben(fixture, 'iban', 'DE89 3704 0044 0532 0130 01');
    fixture.nativeElement.querySelector('[formcontrolname="bedingungenAkzeptiert"]').click();
    absenden(fixture);

    const anfrage = http.expectOne('/api/kfz/vertraege');
    expect(anfrage.request.method).toBe('POST');
    expect(anfrage.request.body.versicherungsnehmer.nachname).toBe('Mustermann');
    expect(anfrage.request.body.kennzeichen).toBeUndefined();

    anfrage.flush(
      { status: 400, detail: 'Bitte die markierten Felder prüfen.', feldfehler: { iban: 'ist keine gültige deutsche IBAN' } },
      { status: 400, statusText: 'Bad Request' },
    );
    await fixture.whenStable();

    expect(fixture.nativeElement.textContent).toContain('ist keine gültige deutsche IBAN');
  });
});
