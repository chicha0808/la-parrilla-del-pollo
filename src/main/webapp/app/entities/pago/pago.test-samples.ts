import dayjs from 'dayjs/esm';

import { IPago, NewPago } from './pago.model';

export const sampleWithRequiredData: IPago = {
  id: 23658,
  monto: 13092.15,
  igv: 25104.7,
  metodoPago: 'TARJETA_DEBITO',
  fechaHora: dayjs('2026-03-09T18:21'),
};

export const sampleWithPartialData: IPago = {
  id: 7190,
  monto: 23290.31,
  igv: 28028.12,
  metodoPago: 'TARJETA_DEBITO',
  referencia: 'dense rewarding',
  fechaHora: dayjs('2026-03-09T23:08'),
  fechaCreacion: dayjs('2026-03-09T13:01'),
  actualizadoPor: 'pace inasmuch shanghai',
};

export const sampleWithFullData: IPago = {
  id: 9975,
  monto: 19892,
  igv: 10466.1,
  metodoPago: 'EFECTIVO',
  referencia: 'easily',
  fechaHora: dayjs('2026-03-09T10:36'),
  vuelto: 3527.38,
  creadoPor: 'habit necessary',
  fechaCreacion: dayjs('2026-03-10T06:40'),
  actualizadoPor: 'microchip ha',
  fechaActualizacion: dayjs('2026-03-10T06:25'),
};

export const sampleWithNewData: NewPago = {
  monto: 1927.72,
  igv: 18242.35,
  metodoPago: 'TRANSFERENCIA',
  fechaHora: dayjs('2026-03-09T21:31'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
