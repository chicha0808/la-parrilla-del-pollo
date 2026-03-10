import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { ICliente, NewCliente } from '../cliente.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts ICliente for edit and NewClienteFormGroupInput for create.
 */
type ClienteFormGroupInput = ICliente | PartialWithRequiredKeyOf<NewCliente>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends ICliente | NewCliente> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type ClienteFormRawValue = FormValueOf<ICliente>;

type NewClienteFormRawValue = FormValueOf<NewCliente>;

type ClienteFormDefaults = Pick<NewCliente, 'id' | 'fechaCreacion' | 'fechaActualizacion'>;

type ClienteFormGroupContent = {
  id: FormControl<ClienteFormRawValue['id'] | NewCliente['id']>;
  nombres: FormControl<ClienteFormRawValue['nombres']>;
  apellidos: FormControl<ClienteFormRawValue['apellidos']>;
  dni: FormControl<ClienteFormRawValue['dni']>;
  ruc: FormControl<ClienteFormRawValue['ruc']>;
  telefono: FormControl<ClienteFormRawValue['telefono']>;
  correo: FormControl<ClienteFormRawValue['correo']>;
  direccion: FormControl<ClienteFormRawValue['direccion']>;
  puntosFidelidad: FormControl<ClienteFormRawValue['puntosFidelidad']>;
  fechaRegistro: FormControl<ClienteFormRawValue['fechaRegistro']>;
  creadoPor: FormControl<ClienteFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<ClienteFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<ClienteFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<ClienteFormRawValue['fechaActualizacion']>;
};

export type ClienteFormGroup = FormGroup<ClienteFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ClienteFormService {
  createClienteFormGroup(cliente: ClienteFormGroupInput = { id: null }): ClienteFormGroup {
    const clienteRawValue = this.convertClienteToClienteRawValue({
      ...this.getFormDefaults(),
      ...cliente,
    });
    return new FormGroup<ClienteFormGroupContent>({
      id: new FormControl(
        { value: clienteRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      nombres: new FormControl(clienteRawValue.nombres, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      apellidos: new FormControl(clienteRawValue.apellidos, {
        validators: [Validators.required, Validators.maxLength(100)],
      }),
      dni: new FormControl(clienteRawValue.dni, {
        validators: [Validators.minLength(8), Validators.maxLength(8)],
      }),
      ruc: new FormControl(clienteRawValue.ruc, {
        validators: [Validators.minLength(11), Validators.maxLength(11)],
      }),
      telefono: new FormControl(clienteRawValue.telefono, {
        validators: [Validators.maxLength(15)],
      }),
      correo: new FormControl(clienteRawValue.correo, {
        validators: [Validators.maxLength(100)],
      }),
      direccion: new FormControl(clienteRawValue.direccion, {
        validators: [Validators.maxLength(255)],
      }),
      puntosFidelidad: new FormControl(clienteRawValue.puntosFidelidad, {
        validators: [Validators.min(0)],
      }),
      fechaRegistro: new FormControl(clienteRawValue.fechaRegistro, {
        validators: [Validators.required],
      }),
      creadoPor: new FormControl(clienteRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(clienteRawValue.fechaCreacion),
      actualizadoPor: new FormControl(clienteRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(clienteRawValue.fechaActualizacion),
    });
  }

  getCliente(form: ClienteFormGroup): ICliente | NewCliente {
    return this.convertClienteRawValueToCliente(form.getRawValue() as ClienteFormRawValue | NewClienteFormRawValue);
  }

  resetForm(form: ClienteFormGroup, cliente: ClienteFormGroupInput): void {
    const clienteRawValue = this.convertClienteToClienteRawValue({ ...this.getFormDefaults(), ...cliente });
    form.reset(
      {
        ...clienteRawValue,
        id: { value: clienteRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ClienteFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertClienteRawValueToCliente(rawCliente: ClienteFormRawValue | NewClienteFormRawValue): ICliente | NewCliente {
    return {
      ...rawCliente,
      fechaCreacion: dayjs(rawCliente.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawCliente.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertClienteToClienteRawValue(
    cliente: ICliente | (Partial<NewCliente> & ClienteFormDefaults),
  ): ClienteFormRawValue | PartialWithRequiredKeyOf<NewClienteFormRawValue> {
    return {
      ...cliente,
      fechaCreacion: cliente.fechaCreacion ? cliente.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: cliente.fechaActualizacion ? cliente.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
