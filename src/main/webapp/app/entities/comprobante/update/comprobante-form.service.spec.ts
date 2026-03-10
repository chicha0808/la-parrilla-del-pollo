import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../comprobante.test-samples';

import { ComprobanteFormService } from './comprobante-form.service';

describe('Comprobante Form Service', () => {
  let service: ComprobanteFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ComprobanteFormService);
  });

  describe('Service methods', () => {
    describe('createComprobanteFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createComprobanteFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            serie: expect.any(Object),
            correlativo: expect.any(Object),
            tipo: expect.any(Object),
            rucEmisor: expect.any(Object),
            razonSocialEmisor: expect.any(Object),
            subtotal: expect.any(Object),
            igv: expect.any(Object),
            total: expect.any(Object),
            hashSunat: expect.any(Object),
            xmlSunat: expect.any(Object),
            estadoSunat: expect.any(Object),
            emitidoEn: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            pedido: expect.any(Object),
          }),
        );
      });

      it('passing IComprobante should create a new form with FormGroup', () => {
        const formGroup = service.createComprobanteFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            serie: expect.any(Object),
            correlativo: expect.any(Object),
            tipo: expect.any(Object),
            rucEmisor: expect.any(Object),
            razonSocialEmisor: expect.any(Object),
            subtotal: expect.any(Object),
            igv: expect.any(Object),
            total: expect.any(Object),
            hashSunat: expect.any(Object),
            xmlSunat: expect.any(Object),
            estadoSunat: expect.any(Object),
            emitidoEn: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            pedido: expect.any(Object),
          }),
        );
      });
    });

    describe('getComprobante', () => {
      it('should return NewComprobante for default Comprobante initial value', () => {
        const formGroup = service.createComprobanteFormGroup(sampleWithNewData);

        const comprobante = service.getComprobante(formGroup) as any;

        expect(comprobante).toMatchObject(sampleWithNewData);
      });

      it('should return NewComprobante for empty Comprobante initial value', () => {
        const formGroup = service.createComprobanteFormGroup();

        const comprobante = service.getComprobante(formGroup) as any;

        expect(comprobante).toMatchObject({});
      });

      it('should return IComprobante', () => {
        const formGroup = service.createComprobanteFormGroup(sampleWithRequiredData);

        const comprobante = service.getComprobante(formGroup) as any;

        expect(comprobante).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IComprobante should not enable id FormControl', () => {
        const formGroup = service.createComprobanteFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewComprobante should disable id FormControl', () => {
        const formGroup = service.createComprobanteFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
