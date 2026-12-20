import { ComponentFixture, TestBed } from '@angular/core/testing';
import { Zusammenfassung } from './zusammenfassung';
import { provideRouter } from '@angular/router';

describe('Zusammenfassung', () => {
  let component: Zusammenfassung;
  let fixture: ComponentFixture<Zusammenfassung>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Zusammenfassung],
      providers: [provideRouter([])],
    }).compileComponents();

    fixture = TestBed.createComponent(Zusammenfassung);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
