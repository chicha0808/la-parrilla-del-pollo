import dayjs from 'dayjs/esm';

import { IPedido, NewPedido } from './pedido.model';

export const sampleWithRequiredData: IPedido = {
  id: 18617,
  numeroPedido: 'how fidget that',
  fechaHora: dayjs('2026-03-09T20:02'),
  tipoPedido: 'DELIVERY',
  estadoPedido: 'LISTO_PARA_ENTREGAR',
  subtotal: 26869.42,
  total: 1066.69,
};

export const sampleWithPartialData: IPedido = {
  id: 26900,
  numeroPedido: 'ha',
  fechaHora: dayjs('2026-03-10T06:27'),
  tipoPedido: 'PARA_LLEVAR',
  estadoPedido: 'LISTO_PARA_ENTREGAR',
  subtotal: 12901.83,
  descuento: 13367.93,
  total: 32590.09,
  observaciones: 'scared instead grandiose',
  numeroPax: 21042,
  actualizadoPor: 'traditionalism',
  fechaActualizacion: dayjs('2026-03-10T02:09'),
};

export const sampleWithFullData: IPedido = {
  id: 29823,
  numeroPedido: 'into soulful',
  fechaHora: dayjs('2026-03-10T01:22'),
  tipoPedido: 'DELIVERY',
  estadoPedido: 'EN_PREPARACION',
  subtotal: 13799.69,
  descuento: 6934.69,
  total: 15303.18,
  observaciones: 'whoa',
  numeroPax: 32582,
  horaEntrega: dayjs('2026-03-10T03:24'),
  creadoPor: 'gladly warmly however',
  fechaCreacion: dayjs('2026-03-10T00:51'),
  actualizadoPor: 'microblog jive',
  fechaActualizacion: dayjs('2026-03-09T18:14'),
};

export const sampleWithNewData: NewPedido = {
  numeroPedido: 'pillbox clear self-r',
  fechaHora: dayjs('2026-03-10T05:26'),
  tipoPedido: 'PARA_LLEVAR',
  estadoPedido: 'ENTREGADO',
  subtotal: 28130.2,
  total: 1356.79,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
