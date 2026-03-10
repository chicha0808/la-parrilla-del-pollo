import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../usuario-sistema.test-samples';

import { UsuarioSistemaFormService } from './usuario-sistema-form.service';

describe('UsuarioSistema Form Service', () => {
  let service: UsuarioSistemaFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(UsuarioSistemaFormService);
  });

  describe('Service methods', () => {
    describe('createUsuarioSistemaFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createUsuarioSistemaFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombreUsuario: expect.any(Object),
            contrasena: expect.any(Object),
            activo: expect.any(Object),
            ultimoAcceso: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            empleado: expect.any(Object),
          }),
        );
      });

      it('passing IUsuarioSistema should create a new form with FormGroup', () => {
        const formGroup = service.createUsuarioSistemaFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            nombreUsuario: expect.any(Object),
            contrasena: expect.any(Object),
            activo: expect.any(Object),
            ultimoAcceso: expect.any(Object),
            creadoPor: expect.any(Object),
            fechaCreacion: expect.any(Object),
            actualizadoPor: expect.any(Object),
            fechaActualizacion: expect.any(Object),
            empleado: expect.any(Object),
          }),
        );
      });
    });

    describe('getUsuarioSistema', () => {
      it('should return NewUsuarioSistema for default UsuarioSistema initial value', () => {
        const formGroup = service.createUsuarioSistemaFormGroup(sampleWithNewData);

        const usuarioSistema = service.getUsuarioSistema(formGroup) as any;

        expect(usuarioSistema).toMatchObject(sampleWithNewData);
      });

      it('should return NewUsuarioSistema for empty UsuarioSistema initial value', () => {
        const formGroup = service.createUsuarioSistemaFormGroup();

        const usuarioSistema = service.getUsuarioSistema(formGroup) as any;

        expect(usuarioSistema).toMatchObject({});
      });

      it('should return IUsuarioSistema', () => {
        const formGroup = service.createUsuarioSistemaFormGroup(sampleWithRequiredData);

        const usuarioSistema = service.getUsuarioSistema(formGroup) as any;

        expect(usuarioSistema).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IUsuarioSistema should not enable id FormControl', () => {
        const formGroup = service.createUsuarioSistemaFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewUsuarioSistema should disable id FormControl', () => {
        const formGroup = service.createUsuarioSistemaFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
