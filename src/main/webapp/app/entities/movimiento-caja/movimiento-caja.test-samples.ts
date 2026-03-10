import dayjs from 'dayjs/esm';

import { IMovimientoCaja, NewMovimientoCaja } from './movimiento-caja.model';

export const sampleWithRequiredData: IMovimientoCaja = {
  id: 4384,
  tipo: 'EGRESO',
  monto: 28076.18,
  descripcion: 'eek',
  fechaHora: dayjs('2026-03-09T11:12'),
};

export const sampleWithPartialData: IMovimientoCaja = {
  id: 1639,
  tipo: 'INGRESO',
  monto: 9258.22,
  descripcion: 'allocation',
  fechaHora: dayjs('2026-03-10T02:19'),
  fechaActualizacion: dayjs('2026-03-10T03:21'),
};

export const sampleWithFullData: IMovimientoCaja = {
  id: 24588,
  tipo: 'EGRESO',
  monto: 19792.18,
  descripcion: 'punctually ew overwork',
  fechaHora: dayjs('2026-03-10T07:19'),
  comprobante: 'catalyst',
  creadoPor: 'grubby',
  fechaCreacion: dayjs('2026-03-09T08:37'),
  actualizadoPor: 'rough',
  fechaActualizacion: dayjs('2026-03-09T12:17'),
};

export const sampleWithNewData: NewMovimientoCaja = {
  tipo: 'EGRESO',
  monto: 31570.61,
  descripcion: 'whoa than',
  fechaHora: dayjs('2026-03-09T14:37'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
