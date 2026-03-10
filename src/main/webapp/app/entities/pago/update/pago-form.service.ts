import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IPago, NewPago } from '../pago.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPago for edit and NewPagoFormGroupInput for create.
 */
type PagoFormGroupInput = IPago | PartialWithRequiredKeyOf<NewPago>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPago | NewPago> = Omit<T, 'fechaHora' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHora?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type PagoFormRawValue = FormValueOf<IPago>;

type NewPagoFormRawValue = FormValueOf<NewPago>;

type PagoFormDefaults = Pick<NewPago, 'id' | 'fechaHora' | 'fechaCreacion' | 'fechaActualizacion'>;

type PagoFormGroupContent = {
  id: FormControl<PagoFormRawValue['id'] | NewPago['id']>;
  monto: FormControl<PagoFormRawValue['monto']>;
  igv: FormControl<PagoFormRawValue['igv']>;
  metodoPago: FormControl<PagoFormRawValue['metodoPago']>;
  referencia: FormControl<PagoFormRawValue['referencia']>;
  fechaHora: FormControl<PagoFormRawValue['fechaHora']>;
  vuelto: FormControl<PagoFormRawValue['vuelto']>;
  creadoPor: FormControl<PagoFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<PagoFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<PagoFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<PagoFormRawValue['fechaActualizacion']>;
  pedido: FormControl<PagoFormRawValue['pedido']>;
};

export type PagoFormGroup = FormGroup<PagoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PagoFormService {
  createPagoFormGroup(pago: PagoFormGroupInput = { id: null }): PagoFormGroup {
    const pagoRawValue = this.convertPagoToPagoRawValue({
      ...this.getFormDefaults(),
      ...pago,
    });
    return new FormGroup<PagoFormGroupContent>({
      id: new FormControl(
        { value: pagoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      monto: new FormControl(pagoRawValue.monto, {
        validators: [Validators.required, Validators.min(0)],
      }),
      igv: new FormControl(pagoRawValue.igv, {
        validators: [Validators.required, Validators.min(0)],
      }),
      metodoPago: new FormControl(pagoRawValue.metodoPago, {
        validators: [Validators.required],
      }),
      referencia: new FormControl(pagoRawValue.referencia, {
        validators: [Validators.maxLength(100)],
      }),
      fechaHora: new FormControl(pagoRawValue.fechaHora, {
        validators: [Validators.required],
      }),
      vuelto: new FormControl(pagoRawValue.vuelto, {
        validators: [Validators.min(0)],
      }),
      creadoPor: new FormControl(pagoRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(pagoRawValue.fechaCreacion),
      actualizadoPor: new FormControl(pagoRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(pagoRawValue.fechaActualizacion),
      pedido: new FormControl(pagoRawValue.pedido),
    });
  }

  getPago(form: PagoFormGroup): IPago | NewPago {
    return this.convertPagoRawValueToPago(form.getRawValue() as PagoFormRawValue | NewPagoFormRawValue);
  }

  resetForm(form: PagoFormGroup, pago: PagoFormGroupInput): void {
    const pagoRawValue = this.convertPagoToPagoRawValue({ ...this.getFormDefaults(), ...pago });
    form.reset(
      {
        ...pagoRawValue,
        id: { value: pagoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PagoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaHora: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertPagoRawValueToPago(rawPago: PagoFormRawValue | NewPagoFormRawValue): IPago | NewPago {
    return {
      ...rawPago,
      fechaHora: dayjs(rawPago.fechaHora, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawPago.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawPago.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertPagoToPagoRawValue(
    pago: IPago | (Partial<NewPago> & PagoFormDefaults),
  ): PagoFormRawValue | PartialWithRequiredKeyOf<NewPagoFormRawValue> {
    return {
      ...pago,
      fechaHora: pago.fechaHora ? pago.fechaHora.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: pago.fechaCreacion ? pago.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: pago.fechaActualizacion ? pago.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
