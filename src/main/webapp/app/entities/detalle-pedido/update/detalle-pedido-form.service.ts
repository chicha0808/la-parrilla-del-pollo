import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IDetallePedido, NewDetallePedido } from '../detalle-pedido.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDetallePedido for edit and NewDetallePedidoFormGroupInput for create.
 */
type DetallePedidoFormGroupInput = IDetallePedido | PartialWithRequiredKeyOf<NewDetallePedido>;

type DetallePedidoFormDefaults = Pick<NewDetallePedido, 'id'>;

type DetallePedidoFormGroupContent = {
  id: FormControl<IDetallePedido['id'] | NewDetallePedido['id']>;
  cantidad: FormControl<IDetallePedido['cantidad']>;
  precioUnitario: FormControl<IDetallePedido['precioUnitario']>;
  subtotal: FormControl<IDetallePedido['subtotal']>;
  descuento: FormControl<IDetallePedido['descuento']>;
  nota: FormControl<IDetallePedido['nota']>;
  producto: FormControl<IDetallePedido['producto']>;
  variante: FormControl<IDetallePedido['variante']>;
  pedido: FormControl<IDetallePedido['pedido']>;
};

export type DetallePedidoFormGroup = FormGroup<DetallePedidoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DetallePedidoFormService {
  createDetallePedidoFormGroup(detallePedido: DetallePedidoFormGroupInput = { id: null }): DetallePedidoFormGroup {
    const detallePedidoRawValue = {
      ...this.getFormDefaults(),
      ...detallePedido,
    };
    return new FormGroup<DetallePedidoFormGroupContent>({
      id: new FormControl(
        { value: detallePedidoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      cantidad: new FormControl(detallePedidoRawValue.cantidad, {
        validators: [Validators.required, Validators.min(1)],
      }),
      precioUnitario: new FormControl(detallePedidoRawValue.precioUnitario, {
        validators: [Validators.required, Validators.min(0)],
      }),
      subtotal: new FormControl(detallePedidoRawValue.subtotal, {
        validators: [Validators.required, Validators.min(0)],
      }),
      descuento: new FormControl(detallePedidoRawValue.descuento, {
        validators: [Validators.min(0)],
      }),
      nota: new FormControl(detallePedidoRawValue.nota, {
        validators: [Validators.maxLength(200)],
      }),
      producto: new FormControl(detallePedidoRawValue.producto),
      variante: new FormControl(detallePedidoRawValue.variante),
      pedido: new FormControl(detallePedidoRawValue.pedido),
    });
  }

  getDetallePedido(form: DetallePedidoFormGroup): IDetallePedido | NewDetallePedido {
    return form.getRawValue() as IDetallePedido | NewDetallePedido;
  }

  resetForm(form: DetallePedidoFormGroup, detallePedido: DetallePedidoFormGroupInput): void {
    const detallePedidoRawValue = { ...this.getFormDefaults(), ...detallePedido };
    form.reset(
      {
        ...detallePedidoRawValue,
        id: { value: detallePedidoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): DetallePedidoFormDefaults {
    return {
      id: null,
    };
  }
}
