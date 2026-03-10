import dayjs from 'dayjs/esm';

import { ICategoria, NewCategoria } from './categoria.model';

export const sampleWithRequiredData: ICategoria = {
  id: 16672,
  nombre: 'clavicle',
};

export const sampleWithPartialData: ICategoria = {
  id: 26256,
  nombre: 'boo wonderfully',
  creadoPor: 'curry train even',
  actualizadoPor: 'underpants',
  fechaActualizacion: dayjs('2026-03-10T00:00'),
};

export const sampleWithFullData: ICategoria = {
  id: 12751,
  nombre: 'what unlucky yowza',
  descripcion: 'respray',
  icono: 'astride',
  orden: 13670,
  creadoPor: 'positively huzzah till',
  fechaCreacion: dayjs('2026-03-09T12:50'),
  actualizadoPor: 'perp',
  fechaActualizacion: dayjs('2026-03-09T17:13'),
};

export const sampleWithNewData: NewCategoria = {
  nombre: 'unbalance delightfully like',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
