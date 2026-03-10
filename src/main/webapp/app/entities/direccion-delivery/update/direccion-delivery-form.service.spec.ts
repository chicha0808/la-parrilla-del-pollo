import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../direccion-delivery.test-samples';

import { DireccionDeliveryFormService } from './direccion-delivery-form.service';

describe('DireccionDelivery Form Service', () => {
  let service: DireccionDeliveryFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(DireccionDeliveryFormService);
  });

  describe('Service methods', () => {
    describe('createDireccionDeliveryFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createDireccionDeliveryFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            direccion: expect.any(Object),
            referencia: expect.any(Object),
            distrito: expect.any(Object),
            telefono: expect.any(Object),
            nombreReceptor: expect.any(Object),
          }),
        );
      });

      it('passing IDireccionDelivery should create a new form with FormGroup', () => {
        const formGroup = service.createDireccionDeliveryFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            direccion: expect.any(Object),
            referencia: expect.any(Object),
            distrito: expect.any(Object),
            telefono: expect.any(Object),
            nombreReceptor: expect.any(Object),
          }),
        );
      });
    });

    describe('getDireccionDelivery', () => {
      it('should return NewDireccionDelivery for default DireccionDelivery initial value', () => {
        const formGroup = service.createDireccionDeliveryFormGroup(sampleWithNewData);

        const direccionDelivery = service.getDireccionDelivery(formGroup) as any;

        expect(direccionDelivery).toMatchObject(sampleWithNewData);
      });

      it('should return NewDireccionDelivery for empty DireccionDelivery initial value', () => {
        const formGroup = service.createDireccionDeliveryFormGroup();

        const direccionDelivery = service.getDireccionDelivery(formGroup) as any;

        expect(direccionDelivery).toMatchObject({});
      });

      it('should return IDireccionDelivery', () => {
        const formGroup = service.createDireccionDeliveryFormGroup(sampleWithRequiredData);

        const direccionDelivery = service.getDireccionDelivery(formGroup) as any;

        expect(direccionDelivery).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IDireccionDelivery should not enable id FormControl', () => {
        const formGroup = service.createDireccionDeliveryFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewDireccionDelivery should disable id FormControl', () => {
        const formGroup = service.createDireccionDeliveryFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
