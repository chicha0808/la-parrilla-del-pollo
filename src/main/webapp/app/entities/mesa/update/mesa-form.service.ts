import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IMesa, NewMesa } from '../mesa.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IMesa for edit and NewMesaFormGroupInput for create.
 */
type MesaFormGroupInput = IMesa | PartialWithRequiredKeyOf<NewMesa>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IMesa | NewMesa> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type MesaFormRawValue = FormValueOf<IMesa>;

type NewMesaFormRawValue = FormValueOf<NewMesa>;

type MesaFormDefaults = Pick<NewMesa, 'id' | 'fechaCreacion' | 'fechaActualizacion'>;

type MesaFormGroupContent = {
  id: FormControl<MesaFormRawValue['id'] | NewMesa['id']>;
  numero: FormControl<MesaFormRawValue['numero']>;
  capacidad: FormControl<MesaFormRawValue['capacidad']>;
  estado: FormControl<MesaFormRawValue['estado']>;
  qrCode: FormControl<MesaFormRawValue['qrCode']>;
  creadoPor: FormControl<MesaFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<MesaFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<MesaFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<MesaFormRawValue['fechaActualizacion']>;
  ambiente: FormControl<MesaFormRawValue['ambiente']>;
};

export type MesaFormGroup = FormGroup<MesaFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class MesaFormService {
  createMesaFormGroup(mesa: MesaFormGroupInput = { id: null }): MesaFormGroup {
    const mesaRawValue = this.convertMesaToMesaRawValue({
      ...this.getFormDefaults(),
      ...mesa,
    });
    return new FormGroup<MesaFormGroupContent>({
      id: new FormControl(
        { value: mesaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      numero: new FormControl(mesaRawValue.numero, {
        validators: [Validators.required, Validators.min(1)],
      }),
      capacidad: new FormControl(mesaRawValue.capacidad, {
        validators: [Validators.required, Validators.min(1)],
      }),
      estado: new FormControl(mesaRawValue.estado, {
        validators: [Validators.required],
      }),
      qrCode: new FormControl(mesaRawValue.qrCode, {
        validators: [Validators.maxLength(255)],
      }),
      creadoPor: new FormControl(mesaRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(mesaRawValue.fechaCreacion),
      actualizadoPor: new FormControl(mesaRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(mesaRawValue.fechaActualizacion),
      ambiente: new FormControl(mesaRawValue.ambiente),
    });
  }

  getMesa(form: MesaFormGroup): IMesa | NewMesa {
    return this.convertMesaRawValueToMesa(form.getRawValue() as MesaFormRawValue | NewMesaFormRawValue);
  }

  resetForm(form: MesaFormGroup, mesa: MesaFormGroupInput): void {
    const mesaRawValue = this.convertMesaToMesaRawValue({ ...this.getFormDefaults(), ...mesa });
    form.reset(
      {
        ...mesaRawValue,
        id: { value: mesaRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): MesaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertMesaRawValueToMesa(rawMesa: MesaFormRawValue | NewMesaFormRawValue): IMesa | NewMesa {
    return {
      ...rawMesa,
      fechaCreacion: dayjs(rawMesa.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawMesa.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertMesaToMesaRawValue(
    mesa: IMesa | (Partial<NewMesa> & MesaFormDefaults),
  ): MesaFormRawValue | PartialWithRequiredKeyOf<NewMesaFormRawValue> {
    return {
      ...mesa,
      fechaCreacion: mesa.fechaCreacion ? mesa.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: mesa.fechaActualizacion ? mesa.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
