import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Athlete } from './athlete';

describe('Athlete', () => {
  let component: Athlete;
  let fixture: ComponentFixture<Athlete>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Athlete]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Athlete);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
