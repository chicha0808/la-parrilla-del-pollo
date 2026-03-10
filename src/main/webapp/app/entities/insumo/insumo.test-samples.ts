import dayjs from 'dayjs/esm';

import { IInsumo, NewInsumo } from './insumo.model';

export const sampleWithRequiredData: IInsumo = {
  id: 3239,
  nombre: 'lest',
  unidadMedida: 'what whoever across',
  stockActual: 12673.33,
  stockMinimo: 2507.07,
};

export const sampleWithPartialData: IInsumo = {
  id: 30409,
  nombre: 'unfortunately worse dime',
  unidadMedida: 'unibody incidentally',
  stockActual: 32588.51,
  stockMinimo: 25240.1,
  costoUnitario: 32759.18,
};

export const sampleWithFullData: IInsumo = {
  id: 12840,
  nombre: 'sorrowful gleefully',
  unidadMedida: 'reproachfully horn',
  stockActual: 5557.72,
  stockMinimo: 13518.98,
  costoUnitario: 32088.52,
  creadoPor: 'stark er',
  fechaCreacion: dayjs('2026-03-09T22:24'),
  actualizadoPor: 'ew kissingly',
  fechaActualizacion: dayjs('2026-03-09T14:20'),
};

export const sampleWithNewData: NewInsumo = {
  nombre: 'maestro',
  unidadMedida: 'clone aftermath',
  stockActual: 26058.32,
  stockMinimo: 1320.1,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
