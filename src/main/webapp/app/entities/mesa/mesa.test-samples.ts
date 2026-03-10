import dayjs from 'dayjs/esm';

import { IMesa, NewMesa } from './mesa.model';

export const sampleWithRequiredData: IMesa = {
  id: 31066,
  numero: 6904,
  capacidad: 12973,
  estado: 'LIBRE',
};

export const sampleWithPartialData: IMesa = {
  id: 7276,
  numero: 26873,
  capacidad: 8221,
  estado: 'LIBRE',
  qrCode: 'till',
  creadoPor: 'along insignificant',
  actualizadoPor: 'yowza yippee when',
  fechaActualizacion: dayjs('2026-03-10T06:00'),
};

export const sampleWithFullData: IMesa = {
  id: 26759,
  numero: 11540,
  capacidad: 29252,
  estado: 'LIBRE',
  qrCode: 'healthily',
  creadoPor: 'however',
  fechaCreacion: dayjs('2026-03-09T19:32'),
  actualizadoPor: 'aha',
  fechaActualizacion: dayjs('2026-03-10T00:38'),
};

export const sampleWithNewData: NewMesa = {
  numero: 8757,
  capacidad: 10371,
  estado: 'EN_LIMPIEZA',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
