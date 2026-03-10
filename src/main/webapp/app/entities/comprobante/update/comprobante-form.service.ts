import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IComprobante, NewComprobante } from '../comprobante.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IComprobante for edit and NewComprobanteFormGroupInput for create.
 */
type ComprobanteFormGroupInput = IComprobante | PartialWithRequiredKeyOf<NewComprobante>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IComprobante | NewComprobante> = Omit<T, 'emitidoEn' | 'fechaCreacion' | 'fechaActualizacion'> & {
  emitidoEn?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type ComprobanteFormRawValue = FormValueOf<IComprobante>;

type NewComprobanteFormRawValue = FormValueOf<NewComprobante>;

type ComprobanteFormDefaults = Pick<NewComprobante, 'id' | 'emitidoEn' | 'fechaCreacion' | 'fechaActualizacion'>;

type ComprobanteFormGroupContent = {
  id: FormControl<ComprobanteFormRawValue['id'] | NewComprobante['id']>;
  serie: FormControl<ComprobanteFormRawValue['serie']>;
  correlativo: FormControl<ComprobanteFormRawValue['correlativo']>;
  tipo: FormControl<ComprobanteFormRawValue['tipo']>;
  rucEmisor: FormControl<ComprobanteFormRawValue['rucEmisor']>;
  razonSocialEmisor: FormControl<ComprobanteFormRawValue['razonSocialEmisor']>;
  subtotal: FormControl<ComprobanteFormRawValue['subtotal']>;
  igv: FormControl<ComprobanteFormRawValue['igv']>;
  total: FormControl<ComprobanteFormRawValue['total']>;
  hashSunat: FormControl<ComprobanteFormRawValue['hashSunat']>;
  xmlSunat: FormControl<ComprobanteFormRawValue['xmlSunat']>;
  estadoSunat: FormControl<ComprobanteFormRawValue['estadoSunat']>;
  emitidoEn: FormControl<ComprobanteFormRawValue['emitidoEn']>;
  creadoPor: FormControl<ComprobanteFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<ComprobanteFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<ComprobanteFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<ComprobanteFormRawValue['fechaActualizacion']>;
  pedido: FormControl<ComprobanteFormRawValue['pedido']>;
};

export type ComprobanteFormGroup = FormGroup<ComprobanteFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ComprobanteFormService {
  createComprobanteFormGroup(comprobante: ComprobanteFormGroupInput = { id: null }): ComprobanteFormGroup {
    const comprobanteRawValue = this.convertComprobanteToComprobanteRawValue({
      ...this.getFormDefaults(),
      ...comprobante,
    });
    return new FormGroup<ComprobanteFormGroupContent>({
      id: new FormControl(
        { value: comprobanteRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      serie: new FormControl(comprobanteRawValue.serie, {
        validators: [Validators.required, Validators.maxLength(5)],
      }),
      correlativo: new FormControl(comprobanteRawValue.correlativo, {
        validators: [Validators.required, Validators.min(1)],
      }),
      tipo: new FormControl(comprobanteRawValue.tipo, {
        validators: [Validators.required],
      }),
      rucEmisor: new FormControl(comprobanteRawValue.rucEmisor, {
        validators: [Validators.required, Validators.maxLength(11)],
      }),
      razonSocialEmisor: new FormControl(comprobanteRawValue.razonSocialEmisor, {
        validators: [Validators.required, Validators.maxLength(200)],
      }),
      subtotal: new FormControl(comprobanteRawValue.subtotal, {
        validators: [Validators.required, Validators.min(0)],
      }),
      igv: new FormControl(comprobanteRawValue.igv, {
        validators: [Validators.required, Validators.min(0)],
      }),
      total: new FormControl(comprobanteRawValue.total, {
        validators: [Validators.required, Validators.min(0)],
      }),
      hashSunat: new FormControl(comprobanteRawValue.hashSunat, {
        validators: [Validators.maxLength(512)],
      }),
      xmlSunat: new FormControl(comprobanteRawValue.xmlSunat, {
        validators: [Validators.maxLength(2000)],
      }),
      estadoSunat: new FormControl(comprobanteRawValue.estadoSunat, {
        validators: [Validators.required],
      }),
      emitidoEn: new FormControl(comprobanteRawValue.emitidoEn, {
        validators: [Validators.required],
      }),
      creadoPor: new FormControl(comprobanteRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(comprobanteRawValue.fechaCreacion),
      actualizadoPor: new FormControl(comprobanteRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(comprobanteRawValue.fechaActualizacion),
      pedido: new FormControl(comprobanteRawValue.pedido),
    });
  }

  getComprobante(form: ComprobanteFormGroup): IComprobante | NewComprobante {
    return this.convertComprobanteRawValueToComprobante(form.getRawValue() as ComprobanteFormRawValue | NewComprobanteFormRawValue);
  }

  resetForm(form: ComprobanteFormGroup, comprobante: ComprobanteFormGroupInput): void {
    const comprobanteRawValue = this.convertComprobanteToComprobanteRawValue({ ...this.getFormDefaults(), ...comprobante });
    form.reset(
      {
        ...comprobanteRawValue,
        id: { value: comprobanteRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ComprobanteFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      emitidoEn: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertComprobanteRawValueToComprobante(
    rawComprobante: ComprobanteFormRawValue | NewComprobanteFormRawValue,
  ): IComprobante | NewComprobante {
    return {
      ...rawComprobante,
      emitidoEn: dayjs(rawComprobante.emitidoEn, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawComprobante.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawComprobante.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertComprobanteToComprobanteRawValue(
    comprobante: IComprobante | (Partial<NewComprobante> & ComprobanteFormDefaults),
  ): ComprobanteFormRawValue | PartialWithRequiredKeyOf<NewComprobanteFormRawValue> {
    return {
      ...comprobante,
      emitidoEn: comprobante.emitidoEn ? comprobante.emitidoEn.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: comprobante.fechaCreacion ? comprobante.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: comprobante.fechaActualizacion ? comprobante.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
