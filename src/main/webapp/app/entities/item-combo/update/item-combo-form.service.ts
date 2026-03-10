import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IItemCombo, NewItemCombo } from '../item-combo.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IItemCombo for edit and NewItemComboFormGroupInput for create.
 */
type ItemComboFormGroupInput = IItemCombo | PartialWithRequiredKeyOf<NewItemCombo>;

type ItemComboFormDefaults = Pick<NewItemCombo, 'id'>;

type ItemComboFormGroupContent = {
  id: FormControl<IItemCombo['id'] | NewItemCombo['id']>;
  cantidad: FormControl<IItemCombo['cantidad']>;
  descripcionOpcional: FormControl<IItemCombo['descripcionOpcional']>;
  productoHijo: FormControl<IItemCombo['productoHijo']>;
  productoPadre: FormControl<IItemCombo['productoPadre']>;
};

export type ItemComboFormGroup = FormGroup<ItemComboFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ItemComboFormService {
  createItemComboFormGroup(itemCombo: ItemComboFormGroupInput = { id: null }): ItemComboFormGroup {
    const itemComboRawValue = {
      ...this.getFormDefaults(),
      ...itemCombo,
    };
    return new FormGroup<ItemComboFormGroupContent>({
      id: new FormControl(
        { value: itemComboRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      cantidad: new FormControl(itemComboRawValue.cantidad, {
        validators: [Validators.required, Validators.min(1)],
      }),
      descripcionOpcional: new FormControl(itemComboRawValue.descripcionOpcional, {
        validators: [Validators.maxLength(100)],
      }),
      productoHijo: new FormControl(itemComboRawValue.productoHijo),
      productoPadre: new FormControl(itemComboRawValue.productoPadre),
    });
  }

  getItemCombo(form: ItemComboFormGroup): IItemCombo | NewItemCombo {
    return form.getRawValue() as IItemCombo | NewItemCombo;
  }

  resetForm(form: ItemComboFormGroup, itemCombo: ItemComboFormGroupInput): void {
    const itemComboRawValue = { ...this.getFormDefaults(), ...itemCombo };
    form.reset(
      {
        ...itemComboRawValue,
        id: { value: itemComboRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ItemComboFormDefaults {
    return {
      id: null,
    };
  }
}
