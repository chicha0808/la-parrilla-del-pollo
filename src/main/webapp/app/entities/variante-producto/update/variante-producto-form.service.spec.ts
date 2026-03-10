import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../variante-producto.test-samples';

import { VarianteProductoFormService } from './variante-producto-form.service';

describe('VarianteProducto Form Service', () => {
  let service: VarianteProductoFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(VarianteProductoFormService);
  });

  describe('Service methods', () => {
    describe('createVarianteProductoFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createVarianteProductoFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            precio: expect.any(Object),
            disponible: expect.any(Object),
            producto: expect.any(Object),
          }),
        );
      });

      it('passing IVarianteProducto should create a new form with FormGroup', () => {
        const formGroup = service.createVarianteProductoFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombre: expect.any(Object),
            precio: expect.any(Object),
            disponible: expect.any(Object),
            producto: expect.any(Object),
          }),
        );
      });
    });

    describe('getVarianteProducto', () => {
      it('should return NewVarianteProducto for default VarianteProducto initial value', () => {
        const formGroup = service.createVarianteProductoFormGroup(sampleWithNewData);

        const varianteProducto = service.getVarianteProducto(formGroup) as any;

        expect(varianteProducto).toMatchObject(sampleWithNewData);
      });

      it('should return NewVarianteProducto for empty VarianteProducto initial value', () => {
        const formGroup = service.createVarianteProductoFormGroup();

        const varianteProducto = service.getVarianteProducto(formGroup) as any;

        expect(varianteProducto).toMatchObject({});
      });

      it('should return IVarianteProducto', () => {
        const formGroup = service.createVarianteProductoFormGroup(sampleWithRequiredData);

        const varianteProducto = service.getVarianteProducto(formGroup) as any;

        expect(varianteProducto).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IVarianteProducto should not enable id FormControl', () => {
        const formGroup = service.createVarianteProductoFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewVarianteProducto should disable id FormControl', () => {
        const formGroup = service.createVarianteProductoFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
