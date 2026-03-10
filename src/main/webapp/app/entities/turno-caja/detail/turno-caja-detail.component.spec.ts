import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { TurnoCajaDetailComponent } from './turno-caja-detail.component';

describe('TurnoCaja Management Detail Component', () => {
  let comp: TurnoCajaDetailComponent;
  let fixture: ComponentFixture<TurnoCajaDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TurnoCajaDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./turno-caja-detail.component').then(m => m.TurnoCajaDetailComponent),
              resolve: { turnoCaja: () => of({ id: 22448 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(TurnoCajaDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(TurnoCajaDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load turnoCaja on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', TurnoCajaDetailComponent);

      // THEN
      expect(instance.turnoCaja()).toEqual(expect.objectContaining({ id: 22448 }));
    });
  });

  describe('PreviousState', () => {
    it('should navigate to previous state', () => {
      jest.spyOn(window.history, 'back');
      comp.previousState();
      expect(window.history.back).toHaveBeenCalled();
    });
  });
});
