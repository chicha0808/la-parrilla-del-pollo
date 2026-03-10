import dayjs from 'dayjs/esm';

import { IProducto, NewProducto } from './producto.model';

export const sampleWithRequiredData: IProducto = {
  id: 26142,
  codigo: 'till',
  nombre: 'finding ferociously',
  precio: 23531.24,
  esCombo: false,
  estado: 'DISPONIBLE',
};

export const sampleWithPartialData: IProducto = {
  id: 862,
  codigo: 'whoever tepid',
  nombre: 'deselect naturally',
  precio: 11720.62,
  esCombo: false,
  estado: 'SIN_STOCK',
  imagenUrl: 'testing libel',
  tiempoPreparacion: 29900,
  actualizadoPor: 'lest geez waterlogged',
  fechaActualizacion: dayjs('2026-03-09T12:43'),
};

export const sampleWithFullData: IProducto = {
  id: 31795,
  codigo: 'er behold needily',
  nombre: 'huzzah roasted',
  descripcion: 'lest yuck biodegrade',
  precio: 748.51,
  esCombo: true,
  estado: 'INACTIVO',
  imagenUrl: 'sweatshop regarding between',
  tiempoPreparacion: 26793,
  creadoPor: 'cool privilege',
  fechaCreacion: dayjs('2026-03-09T19:39'),
  actualizadoPor: 'fooey',
  fechaActualizacion: dayjs('2026-03-10T05:57'),
};

export const sampleWithNewData: NewProducto = {
  codigo: 'perfection highly quickly',
  nombre: 'that whose empty',
  precio: 9149.87,
  esCombo: false,
  estado: 'AGOTADO_HOY',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
