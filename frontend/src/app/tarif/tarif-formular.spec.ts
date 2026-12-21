import { TestBed } from '@angular/core/testing';

import { TarifFormular } from './tarif-formular';

describe('TarifFormular', () => {
  let formular: TarifFormular;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    formular = TestBed.inject(TarifFormular);
  });

  it('akzeptiert nur Postleitzahlen mit 5 Ziffern', () => {
    const plz = formular.form.controls.fahrzeug.controls.plz;

    plz.setValue('4814');
    expect(plz.valid).toBe(false);

    plz.setValue('48143');
    expect(plz.valid).toBe(true);
  });

  it('schickt die Selbstbeteiligung nur bei Vollkasko mit', () => {
    const deckung = formular.form.controls.schutz.controls.deckung;

    deckung.setValue('TEILKASKO');
    expect(formular.anfrage().selbstbeteiligungVk).toBeUndefined();

    deckung.setValue('VOLLKASKO');
    expect(formular.anfrage().selbstbeteiligungVk).toBe(300);
  });
});
