import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GererOffresComponent } from './gerer-offres.component';

describe('GererOffresComponent', () => {
  let component: GererOffresComponent;
  let fixture: ComponentFixture<GererOffresComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GererOffresComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GererOffresComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
