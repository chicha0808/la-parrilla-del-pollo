import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IEmpleado, NewEmpleado } from '../empleado.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IEmpleado for edit and NewEmpleadoFormGroupInput for create.
 */
type EmpleadoFormGroupInput = IEmpleado | PartialWithRequiredKeyOf<NewEmpleado>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IEmpleado | NewEmpleado> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type EmpleadoFormRawValue = FormValueOf<IEmpleado>;

type NewEmpleadoFormRawValue = FormValueOf<NewEmpleado>;

type EmpleadoFormDefaults = Pick<NewEmpleado, 'id' | 'activo' | 'fechaCreacion' | 'fechaActualizacion'>;

type EmpleadoFormGroupContent = {
  id: FormControl<EmpleadoFormRawValue['id'] | NewEmpleado['id']>;
  nombres: FormControl<EmpleadoFormRawValue['nombres']>;
  apellidos: FormControl<EmpleadoFormRawValue['apellidos']>;
  dni: FormControl<EmpleadoFormRawValue['dni']>;
  telefono: FormControl<EmpleadoFormRawValue['telefono']>;
  cargo: FormControl<EmpleadoFormRawValue['cargo']>;
  activo: FormControl<EmpleadoFormRawValue['activo']>;
  fechaIngreso: FormControl<EmpleadoFormRawValue['fechaIngreso']>;
  creadoPor: FormControl<EmpleadoFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<EmpleadoFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<EmpleadoFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<EmpleadoFormRawValue['fechaActualizacion']>;
};

export type EmpleadoFormGroup = FormGroup<EmpleadoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class EmpleadoFormService {
  createEmpleadoFormGroup(empleado: EmpleadoFormGroupInput = { id: null }): EmpleadoFormGroup {
    const empleadoRawValue = this.convertEmpleadoToEmpleadoRawValue({
      ...this.getFormDefaults(),
      ...empleado,
    });
    return new FormGroup<EmpleadoFormGroupContent>({
      id: new FormControl(
        { value: empleadoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombres: new FormControl(empleadoRawValue.nombres, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      apellidos: new FormControl(empleadoRawValue.apellidos, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      dni: new FormControl(empleadoRawValue.dni, {
        validators: [Validators.required, Validators.minLength(8), Validators.maxLength(8)],
      }),
      telefono: new FormControl(empleadoRawValue.telefono, {
        validators: [Validators.maxLength(15)],
      }),
      cargo: new FormControl(empleadoRawValue.cargo, {
        validators: [Validators.required],
      }),
      activo: new FormControl(empleadoRawValue.activo, {
        validators: [Validators.required],
      }),
      fechaIngreso: new FormControl(empleadoRawValue.fechaIngreso, {
        validators: [Validators.required],
      }),
      creadoPor: new FormControl(empleadoRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(empleadoRawValue.fechaCreacion),
      actualizadoPor: new FormControl(empleadoRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(empleadoRawValue.fechaActualizacion),
    });
  }

  getEmpleado(form: EmpleadoFormGroup): IEmpleado | NewEmpleado {
    return this.convertEmpleadoRawValueToEmpleado(form.getRawValue() as EmpleadoFormRawValue | NewEmpleadoFormRawValue);
  }

  resetForm(form: EmpleadoFormGroup, empleado: EmpleadoFormGroupInput): void {
    const empleadoRawValue = this.convertEmpleadoToEmpleadoRawValue({ ...this.getFormDefaults(), ...empleado });
    form.reset(
      {
        ...empleadoRawValue,
        id: { value: empleadoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): EmpleadoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertEmpleadoRawValueToEmpleado(rawEmpleado: EmpleadoFormRawValue | NewEmpleadoFormRawValue): IEmpleado | NewEmpleado {
    return {
      ...rawEmpleado,
      fechaCreacion: dayjs(rawEmpleado.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawEmpleado.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertEmpleadoToEmpleadoRawValue(
    empleado: IEmpleado | (Partial<NewEmpleado> & EmpleadoFormDefaults),
  ): EmpleadoFormRawValue | PartialWithRequiredKeyOf<NewEmpleadoFormRawValue> {
    return {
      ...empleado,
      fechaCreacion: empleado.fechaCreacion ? empleado.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: empleado.fechaActualizacion ? empleado.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
