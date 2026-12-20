import { TestBed } from '@angular/core/testing';
import { TarifFormular } from './tarif-formular';

describe('TarifFormular', () => {
  let service: TarifFormular;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(TarifFormular);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
