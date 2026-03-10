import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { MovimientoCajaDetailComponent } from './movimiento-caja-detail.component';

describe('MovimientoCaja Management Detail Component', () => {
  let comp: MovimientoCajaDetailComponent;
  let fixture: ComponentFixture<MovimientoCajaDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MovimientoCajaDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./movimiento-caja-detail.component').then(m => m.MovimientoCajaDetailComponent),
              resolve: { movimientoCaja: () => of({ id: 3059 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(MovimientoCajaDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(MovimientoCajaDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load movimientoCaja on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', MovimientoCajaDetailComponent);

      // THEN
      expect(instance.movimientoCaja()).toEqual(expect.objectContaining({ id: 3059 }));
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
