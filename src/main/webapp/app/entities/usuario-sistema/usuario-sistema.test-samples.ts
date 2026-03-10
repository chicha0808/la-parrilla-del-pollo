import dayjs from 'dayjs/esm';

import { IUsuarioSistema, NewUsuarioSistema } from './usuario-sistema.model';

export const sampleWithRequiredData: IUsuarioSistema = {
  id: 8441,
  nombreUsuario: 'hm yahoo supposing',
  contrasena: 'per basic lovable',
  activo: false,
};

export const sampleWithPartialData: IUsuarioSistema = {
  id: 10646,
  nombreUsuario: 'or throughout fashion',
  contrasena: 'tidy yahoo',
  activo: false,
  actualizadoPor: 'oof',
};

export const sampleWithFullData: IUsuarioSistema = {
  id: 30002,
  nombreUsuario: 'inwardly between consequently',
  contrasena: 'why appropriate',
  activo: false,
  ultimoAcceso: dayjs('2026-03-09T07:31'),
  creadoPor: 'daintily',
  fechaCreacion: dayjs('2026-03-09T15:03'),
  actualizadoPor: 'when meh',
  fechaActualizacion: dayjs('2026-03-09T14:23'),
};

export const sampleWithNewData: NewUsuarioSistema = {
  nombreUsuario: 'when ouch coaxingly',
  contrasena: 'in concentration',
  activo: true,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
