import { ComponentFixture, TestBed } from '@angular/core/testing';
import { SchutzSchritt } from './schutz-schritt';
import { provideRouter } from '@angular/router';

describe('SchutzSchritt', () => {
  let component: SchutzSchritt;
  let fixture: ComponentFixture<SchutzSchritt>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SchutzSchritt],
      providers: [provideRouter([])],
    }).compileComponents();

    fixture = TestBed.createComponent(SchutzSchritt);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
