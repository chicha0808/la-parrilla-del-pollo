import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IPromocion, NewPromocion } from '../promocion.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPromocion for edit and NewPromocionFormGroupInput for create.
 */
type PromocionFormGroupInput = IPromocion | PartialWithRequiredKeyOf<NewPromocion>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPromocion | NewPromocion> = Omit<T, 'fechaInicio' | 'fechaFin' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaInicio?: string | null;
  fechaFin?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type PromocionFormRawValue = FormValueOf<IPromocion>;

type NewPromocionFormRawValue = FormValueOf<NewPromocion>;

type PromocionFormDefaults = Pick<
  NewPromocion,
  'id' | 'fechaInicio' | 'fechaFin' | 'soloParaLlevar' | 'activo' | 'fechaCreacion' | 'fechaActualizacion' | 'pedidos'
>;

type PromocionFormGroupContent = {
  id: FormControl<PromocionFormRawValue['id'] | NewPromocion['id']>;
  codigo: FormControl<PromocionFormRawValue['codigo']>;
  nombre: FormControl<PromocionFormRawValue['nombre']>;
  descripcion: FormControl<PromocionFormRawValue['descripcion']>;
  tipoDescuento: FormControl<PromocionFormRawValue['tipoDescuento']>;
  valorDescuento: FormControl<PromocionFormRawValue['valorDescuento']>;
  montoMinimo: FormControl<PromocionFormRawValue['montoMinimo']>;
  fechaInicio: FormControl<PromocionFormRawValue['fechaInicio']>;
  fechaFin: FormControl<PromocionFormRawValue['fechaFin']>;
  soloParaLlevar: FormControl<PromocionFormRawValue['soloParaLlevar']>;
  activo: FormControl<PromocionFormRawValue['activo']>;
  creadoPor: FormControl<PromocionFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<PromocionFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<PromocionFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<PromocionFormRawValue['fechaActualizacion']>;
  pedidos: FormControl<PromocionFormRawValue['pedidos']>;
};

export type PromocionFormGroup = FormGroup<PromocionFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PromocionFormService {
  createPromocionFormGroup(promocion: PromocionFormGroupInput = { id: null }): PromocionFormGroup {
    const promocionRawValue = this.convertPromocionToPromocionRawValue({
      ...this.getFormDefaults(),
      ...promocion,
    });
    return new FormGroup<PromocionFormGroupContent>({
      id: new FormControl(
        { value: promocionRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigo: new FormControl(promocionRawValue.codigo, {
        validators: [Validators.maxLength(30)],
      }),
      nombre: new FormControl(promocionRawValue.nombre, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      descripcion: new FormControl(promocionRawValue.descripcion, {
        validators: [Validators.maxLength(500)],
      }),
      tipoDescuento: new FormControl(promocionRawValue.tipoDescuento, {
        validators: [Validators.required],
      }),
      valorDescuento: new FormControl(promocionRawValue.valorDescuento, {
        validators: [Validators.required, Validators.min(0)],
      }),
      montoMinimo: new FormControl(promocionRawValue.montoMinimo, {
        validators: [Validators.min(0)],
      }),
      fechaInicio: new FormControl(promocionRawValue.fechaInicio, {
        validators: [Validators.required],
      }),
      fechaFin: new FormControl(promocionRawValue.fechaFin, {
        validators: [Validators.required],
      }),
      soloParaLlevar: new FormControl(promocionRawValue.soloParaLlevar, {
        validators: [Validators.required],
      }),
      activo: new FormControl(promocionRawValue.activo, {
        validators: [Validators.required],
      }),
      creadoPor: new FormControl(promocionRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(promocionRawValue.fechaCreacion),
      actualizadoPor: new FormControl(promocionRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(promocionRawValue.fechaActualizacion),
      pedidos: new FormControl(promocionRawValue.pedidos ?? []),
    });
  }

  getPromocion(form: PromocionFormGroup): IPromocion | NewPromocion {
    return this.convertPromocionRawValueToPromocion(form.getRawValue() as PromocionFormRawValue | NewPromocionFormRawValue);
  }

  resetForm(form: PromocionFormGroup, promocion: PromocionFormGroupInput): void {
    const promocionRawValue = this.convertPromocionToPromocionRawValue({ ...this.getFormDefaults(), ...promocion });
    form.reset(
      {
        ...promocionRawValue,
        id: { value: promocionRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PromocionFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaInicio: currentTime,
      fechaFin: currentTime,
      soloParaLlevar: false,
      activo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
      pedidos: [],
    };
  }

  private convertPromocionRawValueToPromocion(rawPromocion: PromocionFormRawValue | NewPromocionFormRawValue): IPromocion | NewPromocion {
    return {
      ...rawPromocion,
      fechaInicio: dayjs(rawPromocion.fechaInicio, DATE_TIME_FORMAT),
      fechaFin: dayjs(rawPromocion.fechaFin, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawPromocion.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawPromocion.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertPromocionToPromocionRawValue(
    promocion: IPromocion | (Partial<NewPromocion> & PromocionFormDefaults),
  ): PromocionFormRawValue | PartialWithRequiredKeyOf<NewPromocionFormRawValue> {
    return {
      ...promocion,
      fechaInicio: promocion.fechaInicio ? promocion.fechaInicio.format(DATE_TIME_FORMAT) : undefined,
      fechaFin: promocion.fechaFin ? promocion.fechaFin.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: promocion.fechaCreacion ? promocion.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: promocion.fechaActualizacion ? promocion.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
      pedidos: promocion.pedidos ?? [],
    };
  }
}
