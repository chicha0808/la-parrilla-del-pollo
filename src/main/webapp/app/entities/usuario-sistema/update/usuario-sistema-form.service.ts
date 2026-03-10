import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IUsuarioSistema, NewUsuarioSistema } from '../usuario-sistema.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IUsuarioSistema for edit and NewUsuarioSistemaFormGroupInput for create.
 */
type UsuarioSistemaFormGroupInput = IUsuarioSistema | PartialWithRequiredKeyOf<NewUsuarioSistema>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IUsuarioSistema | NewUsuarioSistema> = Omit<T, 'ultimoAcceso' | 'fechaCreacion' | 'fechaActualizacion'> & {
  ultimoAcceso?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type UsuarioSistemaFormRawValue = FormValueOf<IUsuarioSistema>;

type NewUsuarioSistemaFormRawValue = FormValueOf<NewUsuarioSistema>;

type UsuarioSistemaFormDefaults = Pick<NewUsuarioSistema, 'id' | 'activo' | 'ultimoAcceso' | 'fechaCreacion' | 'fechaActualizacion'>;

type UsuarioSistemaFormGroupContent = {
  id: FormControl<UsuarioSistemaFormRawValue['id'] | NewUsuarioSistema['id']>;
  nombreUsuario: FormControl<UsuarioSistemaFormRawValue['nombreUsuario']>;
  contrasena: FormControl<UsuarioSistemaFormRawValue['contrasena']>;
  activo: FormControl<UsuarioSistemaFormRawValue['activo']>;
  ultimoAcceso: FormControl<UsuarioSistemaFormRawValue['ultimoAcceso']>;
  creadoPor: FormControl<UsuarioSistemaFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<UsuarioSistemaFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<UsuarioSistemaFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<UsuarioSistemaFormRawValue['fechaActualizacion']>;
  empleado: FormControl<UsuarioSistemaFormRawValue['empleado']>;
};

export type UsuarioSistemaFormGroup = FormGroup<UsuarioSistemaFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class UsuarioSistemaFormService {
  createUsuarioSistemaFormGroup(usuarioSistema: UsuarioSistemaFormGroupInput = { id: null }): UsuarioSistemaFormGroup {
    const usuarioSistemaRawValue = this.convertUsuarioSistemaToUsuarioSistemaRawValue({
      ...this.getFormDefaults(),
      ...usuarioSistema,
    });
    return new FormGroup<UsuarioSistemaFormGroupContent>({
      id: new FormControl(
        { value: usuarioSistemaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombreUsuario: new FormControl(usuarioSistemaRawValue.nombreUsuario, {
        validators: [Validators.required, Validators.minLength(4), Validators.maxLength(50)],
      }),
      contrasena: new FormControl(usuarioSistemaRawValue.contrasena, {
        validators: [Validators.required, Validators.minLength(8)],
      }),
      activo: new FormControl(usuarioSistemaRawValue.activo, {
        validators: [Validators.required],
      }),
      ultimoAcceso: new FormControl(usuarioSistemaRawValue.ultimoAcceso),
      creadoPor: new FormControl(usuarioSistemaRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(usuarioSistemaRawValue.fechaCreacion),
      actualizadoPor: new FormControl(usuarioSistemaRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(usuarioSistemaRawValue.fechaActualizacion),
      empleado: new FormControl(usuarioSistemaRawValue.empleado),
    });
  }

  getUsuarioSistema(form: UsuarioSistemaFormGroup): IUsuarioSistema | NewUsuarioSistema {
    return this.convertUsuarioSistemaRawValueToUsuarioSistema(
      form.getRawValue() as UsuarioSistemaFormRawValue | NewUsuarioSistemaFormRawValue,
    );
  }

  resetForm(form: UsuarioSistemaFormGroup, usuarioSistema: UsuarioSistemaFormGroupInput): void {
    const usuarioSistemaRawValue = this.convertUsuarioSistemaToUsuarioSistemaRawValue({ ...this.getFormDefaults(), ...usuarioSistema });
    form.reset(
      {
        ...usuarioSistemaRawValue,
        id: { value: usuarioSistemaRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): UsuarioSistemaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      ultimoAcceso: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertUsuarioSistemaRawValueToUsuarioSistema(
    rawUsuarioSistema: UsuarioSistemaFormRawValue | NewUsuarioSistemaFormRawValue,
  ): IUsuarioSistema | NewUsuarioSistema {
    return {
      ...rawUsuarioSistema,
      ultimoAcceso: dayjs(rawUsuarioSistema.ultimoAcceso, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawUsuarioSistema.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawUsuarioSistema.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertUsuarioSistemaToUsuarioSistemaRawValue(
    usuarioSistema: IUsuarioSistema | (Partial<NewUsuarioSistema> & UsuarioSistemaFormDefaults),
  ): UsuarioSistemaFormRawValue | PartialWithRequiredKeyOf<NewUsuarioSistemaFormRawValue> {
    return {
      ...usuarioSistema,
      ultimoAcceso: usuarioSistema.ultimoAcceso ? usuarioSistema.ultimoAcceso.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: usuarioSistema.fechaCreacion ? usuarioSistema.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: usuarioSistema.fechaActualizacion ? usuarioSistema.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
