import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../turno-caja.test-samples';

import { TurnoCajaFormService } from './turno-caja-form.service';

describe('TurnoCaja Form Service', () => {
  let service: TurnoCajaFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(TurnoCajaFormService);
  });

  describe('Service methods', () => {
    describe('createTurnoCajaFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createTurnoCajaFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fechaApertura: expect.any(Object),
            montoApertura: expect.any(Object),
            fechaCierre: expect.any(Object),
            montoEfectivoReal: expect.any(Object),
            montoEsperado: expect.any(Object),
            diferencia: expect.any(Object),
            observaciones: expect.any(Object),
            estado: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            cajero: expect.any(Object),
          }),
        );
      });

      it('passing ITurnoCaja should create a new form with FormGroup', () => {
        const formGroup = service.createTurnoCajaFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            fechaApertura: expect.any(Object),
            montoApertura: expect.any(Object),
            fechaCierre: expect.any(Object),
            montoEfectivoReal: expect.any(Object),
            montoEsperado: expect.any(Object),
            diferencia: expect.any(Object),
            observaciones: expect.any(Object),
            estado: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            cajero: expect.any(Object),
          }),
        );
      });
    });

    describe('getTurnoCaja', () => {
      it('should return NewTurnoCaja for default TurnoCaja initial value', () => {
        const formGroup = service.createTurnoCajaFormGroup(sampleWithNewData);

        const turnoCaja = service.getTurnoCaja(formGroup) as any;

        expect(turnoCaja).toMatchObject(sampleWithNewData);
      });

      it('should return NewTurnoCaja for empty TurnoCaja initial value', () => {
        const formGroup = service.createTurnoCajaFormGroup();

        const turnoCaja = service.getTurnoCaja(formGroup) as any;

        expect(turnoCaja).toMatchObject({});
      });

      it('should return ITurnoCaja', () => {
        const formGroup = service.createTurnoCajaFormGroup(sampleWithRequiredData);

        const turnoCaja = service.getTurnoCaja(formGroup) as any;

        expect(turnoCaja).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing ITurnoCaja should not enable id FormControl', () => {
        const formGroup = service.createTurnoCajaFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewTurnoCaja should disable id FormControl', () => {
        const formGroup = service.createTurnoCajaFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
