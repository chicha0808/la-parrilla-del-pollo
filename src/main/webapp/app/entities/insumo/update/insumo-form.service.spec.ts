import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../insumo.test-samples';

import { InsumoFormService } from './insumo-form.service';

describe('Insumo Form Service', () => {
  let service: InsumoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(InsumoFormService);
  });

  describe('Service methods', () => {
    describe('createInsumoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createInsumoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            unidadMedida: expect.any(Object),
            stockActual: expect.any(Object),
            stockMinimo: expect.any(Object),
            costoUnitario: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
          }),
        );
      });

      it('passing IInsumo should create a new form with FormGroup', () => {
        const formGroup = service.createInsumoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            unidadMedida: expect.any(Object),
            stockActual: expect.any(Object),
            stockMinimo: expect.any(Object),
            costoUnitario: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
          }),
        );
      });
    });

    describe('getInsumo', () => {
      it('should return NewInsumo for default Insumo initial value', () => {
        const formGroup = service.createInsumoFormGroup(sampleWithNewData);

        const insumo = service.getInsumo(formGroup) as any;

        expect(insumo).toMatchObject(sampleWithNewData);
      });

      it('should return NewInsumo for empty Insumo initial value', () => {
        const formGroup = service.createInsumoFormGroup();

        const insumo = service.getInsumo(formGroup) as any;

        expect(insumo).toMatchObject({});
      });

      it('should return IInsumo', () => {
        const formGroup = service.createInsumoFormGroup(sampleWithRequiredData);

        const insumo = service.getInsumo(formGroup) as any;

        expect(insumo).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IInsumo should not enable id FormControl', () => {
        const formGroup = service.createInsumoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewInsumo should disable id FormControl', () => {
        const formGroup = service.createInsumoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
