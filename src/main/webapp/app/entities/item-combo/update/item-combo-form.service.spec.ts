import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../item-combo.test-samples';

import { ItemComboFormService } from './item-combo-form.service';

describe('ItemCombo Form Service', () => {
  let service: ItemComboFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ItemComboFormService);
  });

  describe('Service methods', () => {
    describe('createItemComboFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createItemComboFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cantidad: expect.any(Object),
            descripcionOpcional: expect.any(Object),
            productoHijo: expect.any(Object),
            productoPadre: expect.any(Object),
          }),
        );
      });

      it('passing IItemCombo should create a new form with FormGroup', () => {
        const formGroup = service.createItemComboFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            cantidad: expect.any(Object),
            descripcionOpcional: expect.any(Object),
            productoHijo: expect.any(Object),
            productoPadre: expect.any(Object),
          }),
        );
      });
    });

    describe('getItemCombo', () => {
      it('should return NewItemCombo for default ItemCombo initial value', () => {
        const formGroup = service.createItemComboFormGroup(sampleWithNewData);

        const itemCombo = service.getItemCombo(formGroup) as any;

        expect(itemCombo).toMatchObject(sampleWithNewData);
      });

      it('should return NewItemCombo for empty ItemCombo initial value', () => {
        const formGroup = service.createItemComboFormGroup();

        const itemCombo = service.getItemCombo(formGroup) as any;

        expect(itemCombo).toMatchObject({});
      });

      it('should return IItemCombo', () => {
        const formGroup = service.createItemComboFormGroup(sampleWithRequiredData);

        const itemCombo = service.getItemCombo(formGroup) as any;

        expect(itemCombo).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IItemCombo should not enable id FormControl', () => {
        const formGroup = service.createItemComboFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewItemCombo should disable id FormControl', () => {
        const formGroup = service.createItemComboFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
