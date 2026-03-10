import { Injectable } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';

import dayjs from 'dayjs/esm';
import { DATE_TIME_FORMAT } from 'app/config/input.constants';
import { IProducto, NewProducto } from '../producto.model';

/**
 * A partial Type with required key is used as form input.
 */
type PartialWithRequiredKeyOf<T extends { id: unknown }> = Partial<Omit<T, 'id'>> & { id: T['id'] };

/**
 * Type for createFormGroup and resetForm argument.
 * It accepts IProducto for edit and NewProductoFormGroupInput for create.
 */
type ProductoFormGroupInput = IProducto | PartialWithRequiredKeyOf<NewProducto>;

/**
 * Type that converts some properties for forms.
 */
type FormValueOf<T extends IProducto | NewProducto> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

type ProductoFormRawValue = FormValueOf<IProducto>;

type NewProductoFormRawValue = FormValueOf<NewProducto>;

type ProductoFormDefaults = Pick<NewProducto, 'id' | 'esCombo' | 'fechaCreacion' | 'fechaActualizacion'>;

type ProductoFormGroupContent = {
  id: FormControl<ProductoFormRawValue['id'] | NewProducto['id']>;
  codigo: FormControl<ProductoFormRawValue['codigo']>;
  nombre: FormControl<ProductoFormRawValue['nombre']>;
  descripcion: FormControl<ProductoFormRawValue['descripcion']>;
  precio: FormControl<ProductoFormRawValue['precio']>;
  esCombo: FormControl<ProductoFormRawValue['esCombo']>;
  estado: FormControl<ProductoFormRawValue['estado']>;
  imagenUrl: FormControl<ProductoFormRawValue['imagenUrl']>;
  tiempoPreparacion: FormControl<ProductoFormRawValue['tiempoPreparacion']>;
  creadoPor: FormControl<ProductoFormRawValue['creadoPor']>;
  fechaCreacion: FormControl<ProductoFormRawValue['fechaCreacion']>;
  actualizadoPor: FormControl<ProductoFormRawValue['actualizadoPor']>;
  fechaActualizacion: FormControl<ProductoFormRawValue['fechaActualizacion']>;
  categoria: FormControl<ProductoFormRawValue['categoria']>;
};

export type ProductoFormGroup = FormGroup<ProductoFormGroupContent>;

@Injectable({ providedIn: 'root' })
export class ProductoFormService {
  createProductoFormGroup(producto: ProductoFormGroupInput = { id: null }): ProductoFormGroup {
    const productoRawValue = this.convertProductoToProductoRawValue({
      ...this.getFormDefaults(),
      ...producto,
    });
    return new FormGroup<ProductoFormGroupContent>({
      id: new FormControl(
        { value: productoRawValue.id, disabled: true },
        {
          nonNullable: true,
          validators: [Validators.required],
        },
      ),
      codigo: new FormControl(productoRawValue.codigo, {
        validators: [Validators.required, Validators.maxLength(30)],
      }),
      nombre: new FormControl(productoRawValue.nombre, {
        validators: [Validators.required, Validators.maxLength(150)],
      }),
      descripcion: new FormControl(productoRawValue.descripcion, {
        validators: [Validators.maxLength(500)],
      }),
      precio: new FormControl(productoRawValue.precio, {
        validators: [Validators.required, Validators.min(0)],
      }),
      esCombo: new FormControl(productoRawValue.esCombo, {
        validators: [Validators.required],
      }),
      estado: new FormControl(productoRawValue.estado, {
        validators: [Validators.required],
      }),
      imagenUrl: new FormControl(productoRawValue.imagenUrl, {
        validators: [Validators.maxLength(500)],
      }),
      tiempoPreparacion: new FormControl(productoRawValue.tiempoPreparacion, {
        validators: [Validators.min(0)],
      }),
      creadoPor: new FormControl(productoRawValue.creadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaCreacion: new FormControl(productoRawValue.fechaCreacion),
      actualizadoPor: new FormControl(productoRawValue.actualizadoPor, {
        validators: [Validators.maxLength(50)],
      }),
      fechaActualizacion: new FormControl(productoRawValue.fechaActualizacion),
      categoria: new FormControl(productoRawValue.categoria),
    });
  }

  getProducto(form: ProductoFormGroup): IProducto | NewProducto {
    return this.convertProductoRawValueToProducto(form.getRawValue() as ProductoFormRawValue | NewProductoFormRawValue);
  }

  resetForm(form: ProductoFormGroup, producto: ProductoFormGroupInput): void {
    const productoRawValue = this.convertProductoToProductoRawValue({ ...this.getFormDefaults(), ...producto });
    form.reset(
      {
        ...productoRawValue,
        id: { value: productoRawValue.id, disabled: true },
      } as any /* cast to workaround https://github.com/angular/angular/issues/46458 */,
    );
  }

  private getFormDefaults(): ProductoFormDefaults {
    const currentTime = dayjs();

    return {
      id: null,
      esCombo: false,
      fechaCreacion: currentTime,
      fechaActualizacion: currentTime,
    };
  }

  private convertProductoRawValueToProducto(rawProducto: ProductoFormRawValue | NewProductoFormRawValue): IProducto | NewProducto {
    return {
      ...rawProducto,
      fechaCreacion: dayjs(rawProducto.fechaCreacion, DATE_TIME_FORMAT),
      fechaActualizacion: dayjs(rawProducto.fechaActualizacion, DATE_TIME_FORMAT),
    };
  }

  private convertProductoToProductoRawValue(
    producto: IProducto | (Partial<NewProducto> & ProductoFormDefaults),
  ): ProductoFormRawValue | PartialWithRequiredKeyOf<NewProductoFormRawValue> {
    return {
      ...producto,
      fechaCreacion: producto.fechaCreacion ? producto.fechaCreacion.format(DATE_TIME_FORMAT) : undefined,
      fechaActualizacion: producto.fechaActualizacion ? producto.fechaActualizacion.format(DATE_TIME_FORMAT) : undefined,
    };
  }
}
