import dayjs from 'dayjs/esm';

import { ITurnoCaja, NewTurnoCaja } from './turno-caja.model';

export const sampleWithRequiredData: ITurnoCaja = {
  id: 18689,
  fechaApertura: dayjs('2026-03-09T15:40'),
  montoApertura: 30785.72,
  estado: 'ABIERTO',
};

export const sampleWithPartialData: ITurnoCaja = {
  id: 10211,
  fechaApertura: dayjs('2026-03-10T01:04'),
  montoApertura: 2306.77,
  montoEsperado: 27781.09,
  diferencia: 31665.33,
  observaciones: 'physical',
  estado: 'CERRADO',
};

export const sampleWithFullData: ITurnoCaja = {
  id: 22150,
  fechaApertura: dayjs('2026-03-09T21:32'),
  montoApertura: 29489.75,
  fechaCierre: dayjs('2026-03-09T23:19'),
  montoEfectivoReal: 9773.3,
  montoEsperado: 17119.83,
  diferencia: 26609.24,
  observaciones: 'instead joyously quicker',
  estado: 'ABIERTO',
  creadoPor: 'forgery about',
  fechaCreacion: dayjs('2026-03-09T09:50'),
  actualizadoPor: 'now yet',
  fechaActualizacion: dayjs('2026-03-10T04:57'),
};

export const sampleWithNewData: NewTurnoCaja = {
  fechaApertura: dayjs('2026-03-09T20:09'),
  montoApertura: 962.23,
  estado: 'ABIERTO',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
