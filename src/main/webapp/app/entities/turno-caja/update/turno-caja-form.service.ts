import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ITurnoCaja, NewTurnoCaja } from '../turno-caja.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ITurnoCaja for edit and NewTurnoCajaFormGroupInput for create.
 */
type TurnoCajaFormGroupInput = ITurnoCaja | PartialWithRequiredKeyOf<NewTurnoCaja>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ITurnoCaja | NewTurnoCaja> = Omit<
  T,
  'fechaApertura' | 'fechaCierre' | 'fechaCreacion' | 'fechaActualizacion'
> & {
  fechaApertura?: string | null;
  fechaCierre?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type TurnoCajaFormRawValue = FormValueOf<ITurnoCaja>;

type NewTurnoCajaFormRawValue = FormValueOf<NewTurnoCaja>;

type TurnoCajaFormDefaults = Pick<NewTurnoCaja, 'id' | 'fechaApertura' | 'fechaCierre' | 'fechaCreacion' | 'fechaActualizacion'>;

type TurnoCajaFormGroupContent = {
  id: FormControl<TurnoCajaFormRawValue['id'] | NewTurnoCaja['id']>;
  fechaApertura: FormControl<TurnoCajaFormRawValue['fechaApertura']>;
  montoApertura: FormControl<TurnoCajaFormRawValue['montoApertura']>;
  fechaCierre: FormControl<TurnoCajaFormRawValue['fechaCierre']>;
  montoEfectivoReal: FormControl<TurnoCajaFormRawValue['montoEfectivoReal']>;
  montoEsperado: FormControl<TurnoCajaFormRawValue['montoEsperado']>;
  diferencia: FormControl<TurnoCajaFormRawValue['diferencia']>;
  observaciones: FormControl<TurnoCajaFormRawValue['observaciones']>;
  estado: FormControl<TurnoCajaFormRawValue['estado']>;
  creadoPor: FormControl<TurnoCajaFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<TurnoCajaFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<TurnoCajaFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<TurnoCajaFormRawValue['fechaActualizacion']>;
  cajero: FormControl<TurnoCajaFormRawValue['cajero']>;
};

export type TurnoCajaFormGroup = FormGroup<TurnoCajaFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class TurnoCajaFormService {
  createTurnoCajaFormGroup(turnoCaja: TurnoCajaFormGroupInput = { id: null }): TurnoCajaFormGroup {
    const turnoCajaRawValue = this.convertTurnoCajaToTurnoCajaRawValue({
      ...this.getFormDefaults(),
      ...turnoCaja,
    });
    return new FormGroup<TurnoCajaFormGroupContent>({
      id: new FormControl(
        { value: turnoCajaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      fechaApertura: new FormControl(turnoCajaRawValue.fechaApertura, {
        validators: [Validators.required],
      }),
      montoApertura: new FormControl(turnoCajaRawValue.montoApertura, {
        validators: [Validators.required, Validators.min(0)],
      }),
      fechaCierre: new FormControl(turnoCajaRawValue.fechaCierre),
      montoEfectivoReal: new FormControl(turnoCajaRawValue.montoEfectivoReal, {
        validators: [Validators.min(0)],
      }),
      montoEsperado: new FormControl(turnoCajaRawValue.montoEsperado, {
        validators: [Validators.min(0)],
      }),
      diferencia: new FormControl(turnoCajaRawValue.diferencia),
      observaciones: new FormControl(turnoCajaRawValue.observaciones, {
        validators: [Validators.maxLength(500)],
      }),
      estado: new FormControl(turnoCajaRawValue.estado, {
        validators: [Validators.required],
      }),
      creadoPor: new FormControl(turnoCajaRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(turnoCajaRawValue.fechaCreacion),
      actualizadoPor: new FormControl(turnoCajaRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(turnoCajaRawValue.fechaActualizacion),
      cajero: new FormControl(turnoCajaRawValue.cajero),
    });
  }

  getTurnoCaja(form: TurnoCajaFormGroup): ITurnoCaja | NewTurnoCaja {
    return this.convertTurnoCajaRawValueToTurnoCaja(form.getRawValue() as TurnoCajaFormRawValue | NewTurnoCajaFormRawValue);
  }

  resetForm(form: TurnoCajaFormGroup, turnoCaja: TurnoCajaFormGroupInput): void {
    const turnoCajaRawValue = this.convertTurnoCajaToTurnoCajaRawValue({ ...this.getFormDefaults(), ...turnoCaja });
    form.reset(
      {
        ...turnoCajaRawValue,
        id: { value: turnoCajaRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): TurnoCajaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaApertura: currentTime,
      fechaCierre: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertTurnoCajaRawValueToTurnoCaja(rawTurnoCaja: TurnoCajaFormRawValue | NewTurnoCajaFormRawValue): ITurnoCaja | NewTurnoCaja {
    return {
      ...rawTurnoCaja,
      fechaApertura: dayjs(rawTurnoCaja.fechaApertura, DATE_TIME_FORMAT),
      fechaCierre: dayjs(rawTurnoCaja.fechaCierre, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawTurnoCaja.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawTurnoCaja.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertTurnoCajaToTurnoCajaRawValue(
    turnoCaja: ITurnoCaja | (Partial<NewTurnoCaja> & TurnoCajaFormDefaults),
  ): TurnoCajaFormRawValue | PartialWithRequiredKeyOf<NewTurnoCajaFormRawValue> {
    return {
      ...turnoCaja,
      fechaApertura: turnoCaja.fechaApertura ? turnoCaja.fechaApertura.format(DATE_TIME_FORMAT) : undefined,
      fechaCierre: turnoCaja.fechaCierre ? turnoCaja.fechaCierre.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: turnoCaja.fechaCreacion ? turnoCaja.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: turnoCaja.fechaActualizacion ? turnoCaja.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
