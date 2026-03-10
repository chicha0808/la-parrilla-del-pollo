import { IDetallePedido, NewDetallePedido } from './detalle-pedido.model';

export const sampleWithRequiredData: IDetallePedido = {
  id: 4111,
  cantidad: 11080,
  precioUnitario: 22264.64,
  subtotal: 400.05,
};

export const sampleWithPartialData: IDetallePedido = {
  id: 21574,
  cantidad: 31913,
  precioUnitario: 31997.65,
  subtotal: 10806.48,
  descuento: 27327,
  nota: 'for',
};

export const sampleWithFullData: IDetallePedido = {
  id: 1984,
  cantidad: 15469,
  precioUnitario: 29252.3,
  subtotal: 12368.69,
  descuento: 18149.49,
  nota: 'for regal',
};

export const sampleWithNewData: NewDetallePedido = {
  cantidad: 28526,
  precioUnitario: 11145.47,
  subtotal: 28354.39,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
