import dayjs from 'dayjs/esm';

import { ICliente, NewCliente } from './cliente.model';

export const sampleWithRequiredData: ICliente = {
  id: 2897,
  nombres: 'wherever alongside per',
  apellidos: 'for blank above',
  fechaRegistro: dayjs('2026-03-09'),
};

export const sampleWithPartialData: ICliente = {
  id: 4407,
  nombres: 'bob',
  apellidos: 'veg whoa',
  ruc: 'ugh nearlyX',
  telefono: 'where psst fore',
  puntosFidelidad: 22984,
  fechaRegistro: dayjs('2026-03-10'),
  creadoPor: 'apropos',
  fechaCreacion: dayjs('2026-03-10T06:44'),
  actualizadoPor: 'unethically next since',
  fechaActualizacion: dayjs('2026-03-09T12:24'),
};

export const sampleWithFullData: ICliente = {
  id: 17129,
  nombres: 'circumference',
  apellidos: 'categorise council',
  dni: 'blah rel',
  ruc: 'afore conse',
  telefono: 'during',
  correo: 'ha',
  direccion: 'longingly tidy by',
  puntosFidelidad: 23752,
  fechaRegistro: dayjs('2026-03-10'),
  creadoPor: 'oof abaft',
  fechaCreacion: dayjs('2026-03-09T23:44'),
  actualizadoPor: 'per meh um',
  fechaActualizacion: dayjs('2026-03-10T05:16'),
};

export const sampleWithNewData: NewCliente = {
  nombres: 'under',
  apellidos: 'gratefully',
  fechaRegistro: dayjs('2026-03-09'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
