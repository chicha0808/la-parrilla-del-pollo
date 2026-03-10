import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../detalle-pedido.test-samples';

import { DetallePedidoFormService } from './detalle-pedido-form.service';

describe('DetallePedido Form Service', () => {
  let service: DetallePedidoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DetallePedidoFormService);
  });

  describe('Service methods', () => {
    describe('createDetallePedidoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDetallePedidoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cantidad: expect.any(Object),
            precioUnitario: expect.any(Object),
            subtotal: expect.any(Object),
            descuento: expect.any(Object),
            nota: expect.any(Object),
            producto: expect.any(Object),
            variante: expect.any(Object),
            pedido: expect.any(Object),
          }),
        );
      });

      it('passing IDetallePedido should create a new form with FormGroup', () => {
        const formGroup = service.createDetallePedidoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cantidad: expect.any(Object),
            precioUnitario: expect.any(Object),
            subtotal: expect.any(Object),
            descuento: expect.any(Object),
            nota: expect.any(Object),
            producto: expect.any(Object),
            variante: expect.any(Object),
            pedido: expect.any(Object),
          }),
        );
      });
    });

    describe('getDetallePedido', () => {
      it('should return NewDetallePedido for default DetallePedido initial value', () => {
        const formGroup = service.createDetallePedidoFormGroup(sampleWithNewData);

        const detallePedido = service.getDetallePedido(formGroup) as any;

        expect(detallePedido).toMatchObject(sampleWithNewData);
      });

      it('should return NewDetallePedido for empty DetallePedido initial value', () => {
        const formGroup = service.createDetallePedidoFormGroup();

        const detallePedido = service.getDetallePedido(formGroup) as any;

        expect(detallePedido).toMatchObject({});
      });

      it('should return IDetallePedido', () => {
        const formGroup = service.createDetallePedidoFormGroup(sampleWithRequiredData);

        const detallePedido = service.getDetallePedido(formGroup) as any;

        expect(detallePedido).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDetallePedido should not enable id FormControl', () => {
        const formGroup = service.createDetallePedidoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDetallePedido should disable id FormControl', () => {
        const formGroup = service.createDetallePedidoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
