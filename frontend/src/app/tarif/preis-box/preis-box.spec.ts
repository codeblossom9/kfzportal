import { ComponentFixture, TestBed } from '@angular/core/testing';
import { PreisBox } from './preis-box';

describe('PreisBox', () => {
  let component: PreisBox;
  let fixture: ComponentFixture<PreisBox>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PreisBox],
    }).compileComponents();

    fixture = TestBed.createComponent(PreisBox);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
