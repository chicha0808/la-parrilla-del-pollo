import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { VarianteProductoDetailComponent } from './variante-producto-detail.component';

describe('VarianteProducto Management Detail Component', () => {
  let comp: VarianteProductoDetailComponent;
  let fixture: ComponentFixture<VarianteProductoDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VarianteProductoDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./variante-producto-detail.component').then(m => m.VarianteProductoDetailComponent),
              resolve: { varianteProducto: () => of({ id: 15548 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(VarianteProductoDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(VarianteProductoDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load varianteProducto on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', VarianteProductoDetailComponent);

      // THEN
      expect(instance.varianteProducto()).toEqual(expect.objectContaining({ id: 15548 }));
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
