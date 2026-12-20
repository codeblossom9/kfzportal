import { ComponentFixture, TestBed } from '@angular/core/testing';
import { TarifRechner } from './tarif-rechner';
import { provideRouter } from '@angular/router';

describe('TarifRechner', () => {
  let component: TarifRechner;
  let fixture: ComponentFixture<TarifRechner>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TarifRechner],
      providers: [provideRouter([])],
    }).compileComponents();

    fixture = TestBed.createComponent(TarifRechner);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
