import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../movimiento-caja.test-samples';

import { MovimientoCajaFormService } from './movimiento-caja-form.service';

describe('MovimientoCaja Form Service', () => {
  let service: MovimientoCajaFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(MovimientoCajaFormService);
  });

  describe('Service methods', () => {
    describe('createMovimientoCajaFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createMovimientoCajaFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            tipo: expect.any(Object),
            monto: expect.any(Object),
            descripcion: expect.any(Object),
            fechaHora: expect.any(Object),
            comprobante: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            cajero: expect.any(Object),
            turnoCaja: expect.any(Object),
          }),
        );
      });

      it('passing IMovimientoCaja should create a new form with FormGroup', () => {
        const formGroup = service.createMovimientoCajaFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            tipo: expect.any(Object),
            monto: expect.any(Object),
            descripcion: expect.any(Object),
            fechaHora: expect.any(Object),
            comprobante: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            cajero: expect.any(Object),
            turnoCaja: expect.any(Object),
          }),
        );
      });
    });

    describe('getMovimientoCaja', () => {
      it('should return NewMovimientoCaja for default MovimientoCaja initial value', () => {
        const formGroup = service.createMovimientoCajaFormGroup(sampleWithNewData);

        const movimientoCaja = service.getMovimientoCaja(formGroup) as any;

        expect(movimientoCaja).toMatchObject(sampleWithNewData);
      });

      it('should return NewMovimientoCaja for empty MovimientoCaja initial value', () => {
        const formGroup = service.createMovimientoCajaFormGroup();

        const movimientoCaja = service.getMovimientoCaja(formGroup) as any;

        expect(movimientoCaja).toMatchObject({});
      });

      it('should return IMovimientoCaja', () => {
        const formGroup = service.createMovimientoCajaFormGroup(sampleWithRequiredData);

        const movimientoCaja = service.getMovimientoCaja(formGroup) as any;

        expect(movimientoCaja).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IMovimientoCaja should not enable id FormControl', () => {
        const formGroup = service.createMovimientoCajaFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewMovimientoCaja should disable id FormControl', () => {
        const formGroup = service.createMovimientoCajaFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
