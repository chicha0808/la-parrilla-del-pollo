import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IPedido, NewPedido } from '../pedido.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IPedido for edit and NewPedidoFormGroupInput for create.
 */
type PedidoFormGroupInput = IPedido | PartialWithRequiredKeyOf<NewPedido>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IPedido | NewPedido> = Omit<T, 'fechaHora' | 'horaEntrega' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHora?: string | null;
  horaEntrega?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type PedidoFormRawValue = FormValueOf<IPedido>;

type NewPedidoFormRawValue = FormValueOf<NewPedido>;

type PedidoFormDefaults = Pick<NewPedido, 'id' | 'fechaHora' | 'horaEntrega' | 'fechaCreacion' | 'fechaActualizacion' | 'promociones'>;

type PedidoFormGroupContent = {
  id: FormControl<PedidoFormRawValue['id'] | NewPedido['id']>;
  numeroPedido: FormControl<PedidoFormRawValue['numeroPedido']>;
  fechaHora: FormControl<PedidoFormRawValue['fechaHora']>;
  tipoPedido: FormControl<PedidoFormRawValue['tipoPedido']>;
  estadoPedido: FormControl<PedidoFormRawValue['estadoPedido']>;
  subtotal: FormControl<PedidoFormRawValue['subtotal']>;
  descuento: FormControl<PedidoFormRawValue['descuento']>;
  total: FormControl<PedidoFormRawValue['total']>;
  observaciones: FormControl<PedidoFormRawValue['observaciones']>;
  numeroPax: FormControl<PedidoFormRawValue['numeroPax']>;
  horaEntrega: FormControl<PedidoFormRawValue['horaEntrega']>;
  creadoPor: FormControl<PedidoFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<PedidoFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<PedidoFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<PedidoFormRawValue['fechaActualizacion']>;
  direccionDelivery: FormControl<PedidoFormRawValue['direccionDelivery']>;
  cajero: FormControl<PedidoFormRawValue['cajero']>;
  mesa: FormControl<PedidoFormRawValue['mesa']>;
  cliente: FormControl<PedidoFormRawValue['cliente']>;
  turnoCaja: FormControl<PedidoFormRawValue['turnoCaja']>;
  promociones: FormControl<PedidoFormRawValue['promociones']>;
};

export type PedidoFormGroup = FormGroup<PedidoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class PedidoFormService {
  createPedidoFormGroup(pedido: PedidoFormGroupInput = { id: null }): PedidoFormGroup {
    const pedidoRawValue = this.convertPedidoToPedidoRawValue({
      ...this.getFormDefaults(),
      ...pedido,
    });
    return new FormGroup<PedidoFormGroupContent>({
      id: new FormControl(
        { value: pedidoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      numeroPedido: new FormControl(pedidoRawValue.numeroPedido, {
        validators: [Validators.required, Validators.maxLength(20)],
      }),
      fechaHora: new FormControl(pedidoRawValue.fechaHora, {
        validators: [Validators.required],
      }),
      tipoPedido: new FormControl(pedidoRawValue.tipoPedido, {
        validators: [Validators.required],
      }),
      estadoPedido: new FormControl(pedidoRawValue.estadoPedido, {
        validators: [Validators.required],
      }),
      subtotal: new FormControl(pedidoRawValue.subtotal, {
        validators: [Validators.required, Validators.min(0)],
      }),
      descuento: new FormControl(pedidoRawValue.descuento, {
        validators: [Validators.min(0)],
      }),
      total: new FormControl(pedidoRawValue.total, {
        validators: [Validators.required, Validators.min(0)],
      }),
      observaciones: new FormControl(pedidoRawValue.observaciones, {
        validators: [Validators.maxLength(500)],
      }),
      numeroPax: new FormControl(pedidoRawValue.numeroPax, {
        validators: [Validators.min(1)],
      }),
      horaEntrega: new FormControl(pedidoRawValue.horaEntrega),
      creadoPor: new FormControl(pedidoRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(pedidoRawValue.fechaCreacion),
      actualizadoPor: new FormControl(pedidoRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(pedidoRawValue.fechaActualizacion),
      direccionDelivery: new FormControl(pedidoRawValue.direccionDelivery),
      cajero: new FormControl(pedidoRawValue.cajero),
      mesa: new FormControl(pedidoRawValue.mesa),
      cliente: new FormControl(pedidoRawValue.cliente),
      turnoCaja: new FormControl(pedidoRawValue.turnoCaja),
      promociones: new FormControl(pedidoRawValue.promociones ?? []),
    });
  }

  getPedido(form: PedidoFormGroup): IPedido | NewPedido {
    return this.convertPedidoRawValueToPedido(form.getRawValue() as PedidoFormRawValue | NewPedidoFormRawValue);
  }

  resetForm(form: PedidoFormGroup, pedido: PedidoFormGroupInput): void {
    const pedidoRawValue = this.convertPedidoToPedidoRawValue({ ...this.getFormDefaults(), ...pedido });
    form.reset(
      {
        ...pedidoRawValue,
        id: { value: pedidoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): PedidoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaHora: currentTime,
      horaEntrega: currentTime,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
      promociones: [],
    };
  }

  private convertPedidoRawValueToPedido(rawPedido: PedidoFormRawValue | NewPedidoFormRawValue): IPedido | NewPedido {
    return {
      ...rawPedido,
      fechaHora: dayjs(rawPedido.fechaHora, DATE_TIME_FORMAT),
      horaEntrega: dayjs(rawPedido.horaEntrega, DATE_TIME_FORMAT),
      fechaCreacion: dayjs(rawPedido.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawPedido.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertPedidoToPedidoRawValue(
    pedido: IPedido | (Partial<NewPedido> & PedidoFormDefaults),
  ): PedidoFormRawValue | PartialWithRequiredKeyOf<NewPedidoFormRawValue> {
    return {
      ...pedido,
      fechaHora: pedido.fechaHora ? pedido.fechaHora.format(DATE_TIME_FORMAT) : undefined,
      horaEntrega: pedido.horaEntrega ? pedido.horaEntrega.format(DATE_TIME_FORMAT) : undefined,
      fechaCreacion: pedido.fechaCreacion ? pedido.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: pedido.fechaActualizacion ? pedido.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
      promociones: pedido.promociones ?? [],
    };
  }
}
