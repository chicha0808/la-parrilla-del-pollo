import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../ambiente.test-samples';

import { AmbienteFormService } from './ambiente-form.service';

describe('Ambiente Form Service', () => {
  let service: AmbienteFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AmbienteFormService);
  });

  describe('Service methods', () => {
    describe('createAmbienteFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createAmbienteFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            descripcion: expect.any(Object),
          }),
        );
      });

      it('passing IAmbiente should create a new form with FormGroup', () => {
        const formGroup = service.createAmbienteFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            descripcion: expect.any(Object),
          }),
        );
      });
    });

    describe('getAmbiente', () => {
      it('should return NewAmbiente for default Ambiente initial value', () => {
        const formGroup = service.createAmbienteFormGroup(sampleWithNewData);

        const ambiente = service.getAmbiente(formGroup) as any;

        expect(ambiente).toMatchObject(sampleWithNewData);
      });

      it('should return NewAmbiente for empty Ambiente initial value', () => {
        const formGroup = service.createAmbienteFormGroup();

        const ambiente = service.getAmbiente(formGroup) as any;

        expect(ambiente).toMatchObject({});
      });

      it('should return IAmbiente', () => {
        const formGroup = service.createAmbienteFormGroup(sampleWithRequiredData);

        const ambiente = service.getAmbiente(formGroup) as any;

        expect(ambiente).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IAmbiente should not enable id FormControl', () => {
        const formGroup = service.createAmbienteFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewAmbiente should disable id FormControl', () => {
        const formGroup = service.createAmbienteFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
