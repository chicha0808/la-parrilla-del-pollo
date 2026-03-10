import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IVarianteProducto, NewVarianteProducto } from '../variante-producto.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IVarianteProducto for edit and NewVarianteProductoFormGroupInput for create.
 */
type VarianteProductoFormGroupInput = IVarianteProducto | PartialWithRequiredKeyOf<NewVarianteProducto>;

type VarianteProductoFormDefaults = Pick<NewVarianteProducto, 'id' | 'disponible'>;

type VarianteProductoFormGroupContent = {
  id: FormControl<IVarianteProducto['id'] | NewVarianteProducto['id']>;
  nombre: FormControl<IVarianteProducto['nombre']>;
  precio: FormControl<IVarianteProducto['precio']>;
  disponible: FormControl<IVarianteProducto['disponible']>;
  producto: FormControl<IVarianteProducto['producto']>;
};

export type VarianteProductoFormGroup = FormGroup<VarianteProductoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class VarianteProductoFormService {
  createVarianteProductoFormGroup(varianteProducto: VarianteProductoFormGroupInput = { id: null }): VarianteProductoFormGroup {
    const varianteProductoRawValue = {
      ...this.getFormDefaults(),
      ...varianteProducto,
    };
    return new FormGroup<VarianteProductoFormGroupContent>({
      id: new FormControl(
        { value: varianteProductoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombre: new FormControl(varianteProductoRawValue.nombre, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      precio: new FormControl(varianteProductoRawValue.precio, {
        validators: [Validators.required, Validators.min(0)],
      }),
      disponible: new FormControl(varianteProductoRawValue.disponible, {
        validators: [Validators.required],
      }),
      producto: new FormControl(varianteProductoRawValue.producto),
    });
  }

  getVarianteProducto(form: VarianteProductoFormGroup): IVarianteProducto | NewVarianteProducto {
    return form.getRawValue() as IVarianteProducto | NewVarianteProducto;
  }

  resetForm(form: VarianteProductoFormGroup, varianteProducto: VarianteProductoFormGroupInput): void {
    const varianteProductoRawValue = { ...this.getFormDefaults(), ...varianteProducto };
    form.reset(
      {
        ...varianteProductoRawValue,
        id: { value: varianteProductoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): VarianteProductoFormDefaults {
    return {
      id: null,
      disponible: false,
    };
  }
}
