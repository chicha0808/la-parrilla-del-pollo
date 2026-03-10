import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IInsumo, NewInsumo } from '../insumo.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IInsumo for edit and NewInsumoFormGroupInput for create.
 */
type InsumoFormGroupInput = IInsumo | PartialWithRequiredKeyOf<NewInsumo>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IInsumo | NewInsumo> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type InsumoFormRawValue = FormValueOf<IInsumo>;

type NewInsumoFormRawValue = FormValueOf<NewInsumo>;

type InsumoFormDefaults = Pick<NewInsumo, 'id' | 'fechaCreacion' | 'fechaActualizacion'>;

type InsumoFormGroupContent = {
  id: FormControl<InsumoFormRawValue['id'] | NewInsumo['id']>;
  nombre: FormControl<InsumoFormRawValue['nombre']>;
  unidadMedida: FormControl<InsumoFormRawValue['unidadMedida']>;
  stockActual: FormControl<InsumoFormRawValue['stockActual']>;
  stockMinimo: FormControl<InsumoFormRawValue['stockMinimo']>;
  costoUnitario: FormControl<InsumoFormRawValue['costoUnitario']>;
  creadoPor: FormControl<InsumoFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<InsumoFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<InsumoFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<InsumoFormRawValue['fechaActualizacion']>;
};

export type InsumoFormGroup = FormGroup<InsumoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class InsumoFormService {
  createInsumoFormGroup(insumo: InsumoFormGroupInput = { id: null }): InsumoFormGroup {
    const insumoRawValue = this.convertInsumoToInsumoRawValue({
      ...this.getFormDefaults(),
      ...insumo,
    });
    return new FormGroup<InsumoFormGroupContent>({
      id: new FormControl(
        { value: insumoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombre: new FormControl(insumoRawValue.nombre, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      unidadMedida: new FormControl(insumoRawValue.unidadMedida, {
        validators: [Validators.required, Validators.maxLength(20)],
      }),
      stockActual: new FormControl(insumoRawValue.stockActual, {
        validators: [Validators.required, Validators.min(0)],
      }),
      stockMinimo: new FormControl(insumoRawValue.stockMinimo, {
        validators: [Validators.required, Validators.min(0)],
      }),
      costoUnitario: new FormControl(insumoRawValue.costoUnitario, {
        validators: [Validators.min(0)],
      }),
      creadoPor: new FormControl(insumoRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(insumoRawValue.fechaCreacion),
      actualizadoPor: new FormControl(insumoRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(insumoRawValue.fechaActualizacion),
    });
  }

  getInsumo(form: InsumoFormGroup): IInsumo | NewInsumo {
    return this.convertInsumoRawValueToInsumo(form.getRawValue() as InsumoFormRawValue | NewInsumoFormRawValue);
  }

  resetForm(form: InsumoFormGroup, insumo: InsumoFormGroupInput): void {
    const insumoRawValue = this.convertInsumoToInsumoRawValue({ ...this.getFormDefaults(), ...insumo });
    form.reset(
      {
        ...insumoRawValue,
        id: { value: insumoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): InsumoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertInsumoRawValueToInsumo(rawInsumo: InsumoFormRawValue | NewInsumoFormRawValue): IInsumo | NewInsumo {
    return {
      ...rawInsumo,
      fechaCreacion: dayjs(rawInsumo.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawInsumo.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertInsumoToInsumoRawValue(
    insumo: IInsumo | (Partial<NewInsumo> & InsumoFormDefaults),
  ): InsumoFormRawValue | PartialWithRequiredKeyOf<NewInsumoFormRawValue> {
    return {
      ...insumo,
      fechaCreacion: insumo.fechaCreacion ? insumo.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: insumo.fechaActualizacion ? insumo.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
