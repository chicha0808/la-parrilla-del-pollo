import dayjs from 'dayjs/esm';

import { IEmpleado, NewEmpleado } from './empleado.model';

export const sampleWithRequiredData: IEmpleado = {
  id: 9977,
  nombres: 'diversity capitalise',
  apellidos: 'brown hmph',
  dni: 'same sol',
  cargo: 'REPARTIDOR',
  activo: false,
  fechaIngreso: dayjs('2026-03-10'),
};

export const sampleWithPartialData: IEmpleado = {
  id: 18310,
  nombres: 'well-lit compromise jubilantly',
  apellidos: 'phew elegant',
  dni: 'giant ug',
  telefono: 'drat',
  cargo: 'LIMPIEZA',
  activo: true,
  fechaIngreso: dayjs('2026-03-09'),
  creadoPor: 'if',
};

export const sampleWithFullData: IEmpleado = {
  id: 30067,
  nombres: 'sweetly metallic',
  apellidos: 'singing tinderbox',
  dni: 'as water',
  telefono: 'fun',
  cargo: 'LIMPIEZA',
  activo: false,
  fechaIngreso: dayjs('2026-03-09'),
  creadoPor: 'bony',
  fechaCreacion: dayjs('2026-03-09T19:38'),
  actualizadoPor: 'overconfidently carelessly urgently',
  fechaActualizacion: dayjs('2026-03-09T20:26'),
};

export const sampleWithNewData: NewEmpleado = {
  nombres: 'gee tough',
  apellidos: 'around ouch',
  dni: 'fake pff',
  cargo: 'REPARTIDOR',
  activo: false,
  fechaIngreso: dayjs('2026-03-09'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
