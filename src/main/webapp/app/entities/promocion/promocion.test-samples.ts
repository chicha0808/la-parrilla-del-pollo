import dayjs from 'dayjs/esm';

import { IPromocion, NewPromocion } from './promocion.model';

export const sampleWithRequiredData: IPromocion = {
  id: 21038,
  nombre: 'glittering',
  tipoDescuento: 'PORCENTAJE',
  valorDescuento: 10265.69,
  fechaInicio: dayjs('2026-03-09T23:43'),
  fechaFin: dayjs('2026-03-09T08:02'),
  soloParaLlevar: true,
  activo: true,
};

export const sampleWithPartialData: IPromocion = {
  id: 22950,
  codigo: 'jiggle aha',
  nombre: 'off deck',
  descripcion: 'antelope',
  tipoDescuento: 'MONTO_FIJO',
  valorDescuento: 21099.91,
  montoMinimo: 31814.42,
  fechaInicio: dayjs('2026-03-10T05:05'),
  fechaFin: dayjs('2026-03-09T18:19'),
  soloParaLlevar: false,
  activo: false,
  fechaCreacion: dayjs('2026-03-10T03:03'),
  actualizadoPor: 'times openly but',
  fechaActualizacion: dayjs('2026-03-10T02:27'),
};

export const sampleWithFullData: IPromocion = {
  id: 9521,
  codigo: 'glaring tune gallery',
  nombre: 'delicious unabashedly',
  descripcion: 'whose above',
  tipoDescuento: 'PORCENTAJE',
  valorDescuento: 2284.96,
  montoMinimo: 21201.54,
  fechaInicio: dayjs('2026-03-10T00:10'),
  fechaFin: dayjs('2026-03-10T03:49'),
  soloParaLlevar: true,
  activo: false,
  creadoPor: 'finally',
  fechaCreacion: dayjs('2026-03-10T07:07'),
  actualizadoPor: 'justly privilege',
  fechaActualizacion: dayjs('2026-03-10T03:44'),
};

export const sampleWithNewData: NewPromocion = {
  nombre: 'or',
  tipoDescuento: 'PORCENTAJE',
  valorDescuento: 804.58,
  fechaInicio: dayjs('2026-03-09T08:18'),
  fechaFin: dayjs('2026-03-09T18:17'),
  soloParaLlevar: true,
  activo: true,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
