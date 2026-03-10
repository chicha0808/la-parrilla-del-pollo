import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import { IAmbiente, NewAmbiente } from '../ambiente.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IAmbiente for edit and NewAmbienteFormGroupInput for create.
 */
type AmbienteFormGroupInput = IAmbiente | PartialWithRequiredKeyOf<NewAmbiente>;

type AmbienteFormDefaults = Pick<NewAmbiente, 'id'>;

type AmbienteFormGroupContent = {
  id: FormControl<IAmbiente['id'] | NewAmbiente['id']>;
  nombre: FormControl<IAmbiente['nombre']>;
  descripcion: FormControl<IAmbiente['descripcion']>;
};

export type AmbienteFormGroup = FormGroup<AmbienteFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class AmbienteFormService {
  createAmbienteFormGroup(ambiente: AmbienteFormGroupInput = { id: null }): AmbienteFormGroup {
    const ambienteRawValue = {
      ...this.getFormDefaults(),
      ...ambiente,
    };
    return new FormGroup<AmbienteFormGroupContent>({
      id: new FormControl(
        { value: ambienteRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombre: new FormControl(ambienteRawValue.nombre, {
        validators: [Validators.required, Validators.maxLength(80)],
      }),
      descripcion: new FormControl(ambienteRawValue.descripcion, {
        validators: [Validators.maxLength(200)],
      }),
    });
  }

  getAmbiente(form: AmbienteFormGroup): IAmbiente | NewAmbiente {
    return form.getRawValue() as IAmbiente | NewAmbiente;
  }

  resetForm(form: AmbienteFormGroup, ambiente: AmbienteFormGroupInput): void {
    const ambienteRawValue = { ...this.getFormDefaults(), ...ambiente };
    form.reset(
      {
        ...ambienteRawValue,
        id: { value: ambienteRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): AmbienteFormDefaults {
    return {
      id: null,
    };
  }
}
