import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter, withComponentInputBinding } from '@angular/router';
import { RouterTestingHarness } from '@angular/router/testing';
import { of } from 'rxjs';

import { DetallePedidoDetailComponent } from './detalle-pedido-detail.component';

describe('DetallePedido Management Detail Component', () => {
  let comp: DetallePedidoDetailComponent;
  let fixture: ComponentFixture<DetallePedidoDetailComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DetallePedidoDetailComponent],
      providers: [
        provideRouter(
          [
            {
              path: '**',
              loadComponent: () => import('./detalle-pedido-detail.component').then(m => m.DetallePedidoDetailComponent),
              resolve: { detallePedido: () => of({ id: 9096 }) },
            },
          ],
          withComponentInputBinding(),
        ),
      ],
    })
      .overrideTemplate(DetallePedidoDetailComponent, '')
      .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(DetallePedidoDetailComponent);
    comp = fixture.componentInstance;
  });

  describe('OnInit', () => {
    it('should load detallePedido on init', async () => {
      const harness = await RouterTestingHarness.create();
      const instance = await harness.navigateByUrl('/', DetallePedidoDetailComponent);

      // THEN
      expect(instance.detallePedido()).toEqual(expect.objectContaining({ id: 9096 }));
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
