import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IDireccionDelivery, NewDireccionDelivery } from '../direccion-delivery.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IDireccionDelivery for edit and NewDireccionDeliveryFormGroupInput for create.
 */
type DireccionDeliveryFormGroupInput = IDireccionDelivery | PartialWithRequiredKeyOf<NewDireccionDelivery>;

type DireccionDeliveryFormDefaults = Pick<NewDireccionDelivery, 'id'>;

type DireccionDeliveryFormGroupContent = {
  id: FormControl<IDireccionDelivery['id'] | NewDireccionDelivery['id']>;
  direccion: FormControl<IDireccionDelivery['direccion']>;
  referencia: FormControl<IDireccionDelivery['referencia']>;
  distrito: FormControl<IDireccionDelivery['distrito']>;
  telefono: FormControl<IDireccionDelivery['telefono']>;
  nombreReceptor: FormControl<IDireccionDelivery['nombreReceptor']>;
};

export type DireccionDeliveryFormGroup = FormGroup<DireccionDeliveryFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class DireccionDeliveryFormService {
  createDireccionDeliveryFormGroup(direccionDelivery: DireccionDeliveryFormGroupInput = { id: null }): DireccionDeliveryFormGroup {
    const direccionDeliveryRawValue = {
      ...this.getFormDefaults(),
      ...direccionDelivery,
    };
    return new FormGroup<DireccionDeliveryFormGroupContent>({
      id: new FormControl(
        { value: direccionDeliveryRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      direccion: new FormControl(direccionDeliveryRawValue.direccion, {
        validators: [Validators.required, Validators.maxLength(255)],
      }),
      referencia: new FormControl(direccionDeliveryRawValue.referencia, {
        validators: [Validators.maxLength(200)],
      }),
      distrito: new FormControl(direccionDeliveryRawValue.distrito, {
        validators: [Validators.maxLength(80)],
      }),
      telefono: new FormControl(direccionDeliveryRawValue.telefono, {
        validators: [Validators.required, Validators.maxLength(15)],
      }),
      nombreReceptor: new FormControl(direccionDeliveryRawValue.nombreReceptor, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
    });
  }

  getDireccionDelivery(form: DireccionDeliveryFormGroup): IDireccionDelivery | NewDireccionDelivery {
    return form.getRawValue() as IDireccionDelivery | NewDireccionDelivery;
  }

  resetForm(form: DireccionDeliveryFormGroup, direccionDelivery: DireccionDeliveryFormGroupInput): void {
    const direccionDeliveryRawValue = { ...this.getFormDefaults(), ...direccionDelivery };
    form.reset(
      {
        ...direccionDeliveryRawValue,
        id: { value: direccionDeliveryRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): DireccionDeliveryFormDefaults {
    return {
      id: null,
    };
  }
}
