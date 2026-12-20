import { ComponentFixture, TestBed } from '@angular/core/testing';
import { FahrerSchritt } from './fahrer-schritt';
import { provideRouter } from '@angular/router';

describe('FahrerSchritt', () => {
  let component: FahrerSchritt;
  let fixture: ComponentFixture<FahrerSchritt>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [FahrerSchritt],
      providers: [provideRouter([])],
    }).compileComponents();

    fixture = TestBed.createComponent(FahrerSchritt);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
