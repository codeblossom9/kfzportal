import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';

import { VertragSeite } from './vertrag-seite';

describe('VertragSeite', () => {
  let component: VertragSeite;
  let fixture: ComponentFixture<VertragSeite>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VertragSeite],
      providers: [provideRouter([])],
    }).compileComponents();

    fixture = TestBed.createComponent(VertragSeite);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
