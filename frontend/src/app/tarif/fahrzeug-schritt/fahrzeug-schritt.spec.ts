import { ComponentFixture, TestBed } from '@angular/core/testing';
import { FahrzeugSchritt } from './fahrzeug-schritt';
import { provideRouter } from '@angular/router';

describe('FahrzeugSchritt', () => {
  let component: FahrzeugSchritt;
  let fixture: ComponentFixture<FahrzeugSchritt>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FahrzeugSchritt],
      providers: [provideRouter([])],
    }).compileComponents();

    fixture = TestBed.createComponent(FahrzeugSchritt);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
