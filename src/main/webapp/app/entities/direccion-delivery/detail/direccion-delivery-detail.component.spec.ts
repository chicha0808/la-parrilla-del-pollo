import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { DireccionDeliveryDetailComponent } from './direccion-delivery-detail.component';

describe('DireccionDelivery Management Detail Component', () => {
  let comp: DireccionDeliveryDetailComponent;
  let fixture: ComponentFixture<DireccionDeliveryDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DireccionDeliveryDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./direccion-delivery-detail.component').then(m => m.DireccionDeliveryDetailComponent),
              resolve: { direccionDelivery: () => of({ id: 1050 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(DireccionDeliveryDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DireccionDeliveryDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load direccionDelivery on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', DireccionDeliveryDetailComponent);

      // THEN
      expect(instance.direccionDelivery()).toEqual(expect.objectContaining({ id: 1050 }));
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
