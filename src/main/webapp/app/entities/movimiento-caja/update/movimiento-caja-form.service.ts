import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IMovimientoCaja, NewMovimientoCaja } from '../movimiento-caja.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IMovimientoCaja for edit and NewMovimientoCajaFormGroupInput for create.
 */
type MovimientoCajaFormGroupInput = IMovimientoCaja | PartialWithRequiredKeyOf<NewMovimientoCaja>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IMovimientoCaja | NewMovimientoCaja> = Omit<T, 'fechaHora' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHora?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type MovimientoCajaFormRawValue = FormValueOf<IMovimientoCaja>;

type NewMovimientoCajaFormRawValue = FormValueOf<NewMovimientoCaja>;

type MovimientoCajaFormDefaults = Pick<NewMovimientoCaja, 'id' | 'fechaHora' | 'fechaCreacion' | 'fechaActualizacion'>;

type MovimientoCajaFormGroupContent = {
  id: FormControl<MovimientoCajaFormRawValue['id'] | NewMovimientoCaja['id']>;
  tipo: FormControl<MovimientoCajaFormRawValue['tipo']>;
  monto: FormControl<MovimientoCajaFormRawValue['monto']>;
  descripcion: FormControl<MovimientoCajaFormRawValue['descripcion']>;
  fechaHora: FormControl<MovimientoCajaFormRawValue['fechaHora']>;
  comprobante: FormControl<MovimientoCajaFormRawValue['comprobante']>;
  creadoPor: FormControl<MovimientoCajaFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<MovimientoCajaFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<MovimientoCajaFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<MovimientoCajaFormRawValue['fechaActualizacion']>;
  cajero: FormControl<MovimientoCajaFormRawValue['cajero']>;
  turnoCaja: FormControl<MovimientoCajaFormRawValue['turnoCaja']>;
};

export type MovimientoCajaFormGroup = FormGroup<MovimientoCajaFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class MovimientoCajaFormService {
  createMovimientoCajaFormGroup(movimientoCaja: MovimientoCajaFormGroupInput = { id: null }): MovimientoCajaFormGroup {
    const movimientoCajaRawValue = this.convertMovimientoCajaToMovimientoCajaRawValue({
      ...this.getFormDefaults(),
      ...movimientoCaja,
    });
    return new FormGroup<MovimientoCajaFormGroupContent>({
      id: new FormControl(
        { value: movimientoCajaRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      tipo: new FormControl(movimientoCajaRawValue.tipo, {
        validators: [Validators.required],
      }),
      monto: new FormControl(movimientoCajaRawValue.monto, {
        validators: [Validators.required, Validators.min(0)],
      }),
      descripcion: new FormControl(movimientoCajaRawValue.descripcion, {
        validators: [Validators.required, Validators.maxLength(300)],
      }),
      fechaHora: new FormControl(movimientoCajaRawValue.fechaHora, {
        validators: [Validators.required],
      }),
      comprobante: new FormControl(movimientoCajaRawValue.comprobante, {
        validators: [Validators.maxLength(100)],
      }),
      creadoPor: new FormControl(movimientoCajaRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(movimientoCajaRawValue.fechaCreacion),
      actualizadoPor: new FormControl(movimientoCajaRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(movimientoCajaRawValue.fechaActualizacion),
      cajero: new FormControl(movimientoCajaRawValue.cajero),
      turnoCaja: new FormControl(movimientoCajaRawValue.turnoCaja),
    });
  }

  getMovimientoCaja(form: MovimientoCajaFormGroup): IMovimientoCaja | NewMovimientoCaja {
    return this.convertMovimientoCajaRawValueToMovimientoCaja(
      form.getRawValue() as MovimientoCajaFormRawValue | NewMovimientoCajaFormRawValue,
    );
  }

  resetForm(form: MovimientoCajaFormGroup, movimientoCaja: MovimientoCajaFormGroupInput): void {
    const movimientoCajaRawValue = this.convertMovimientoCajaToMovimientoCajaRawValue({ ...this.getFormDefaults(), ...movimientoCaja });
    form.reset(
      {
        ...movimientoCajaRawValue,
        id: { value: movimientoCajaRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): MovimientoCajaFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaHora: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertMovimientoCajaRawValueToMovimientoCaja(
    rawMovimientoCaja: MovimientoCajaFormRawValue | NewMovimientoCajaFormRawValue,
  ): IMovimientoCaja | NewMovimientoCaja {
    return {
      ...rawMovimientoCaja,
      fechaHora: dayjs(rawMovimientoCaja.fechaHora, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawMovimientoCaja.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawMovimientoCaja.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertMovimientoCajaToMovimientoCajaRawValue(
    movimientoCaja: IMovimientoCaja | (Partial<NewMovimientoCaja> & MovimientoCajaFormDefaults),
  ): MovimientoCajaFormRawValue | PartialWithRequiredKeyOf<NewMovimientoCajaFormRawValue> {
    return {
      ...movimientoCaja,
      fechaHora: movimientoCaja.fechaHora ? movimientoCaja.fechaHora.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: movimientoCaja.fechaCreacion ? movimientoCaja.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: movimientoCaja.fechaActualizacion ? movimientoCaja.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
