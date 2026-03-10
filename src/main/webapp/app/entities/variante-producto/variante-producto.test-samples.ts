import { IVarianteProducto, NewVarianteProducto } from './variante-producto.model';

export const sampleWithRequiredData: IVarianteProducto = {
  id: 23164,
  nombre: 'vestment',
  precio: 3863.38,
  disponible: true,
};

export const sampleWithPartialData: IVarianteProducto = {
  id: 14619,
  nombre: 'internationalize beyond er',
  precio: 2524.21,
  disponible: false,
};

export const sampleWithFullData: IVarianteProducto = {
  id: 3863,
  nombre: 'uselessly although gadzooks',
  precio: 31085.02,
  disponible: true,
};

export const sampleWithNewData: NewVarianteProducto = {
  nombre: 'though',
  precio: 21005.15,
  disponible: false,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
