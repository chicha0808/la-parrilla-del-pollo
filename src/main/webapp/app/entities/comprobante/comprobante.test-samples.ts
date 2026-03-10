import dayjs from 'dayjs/esm';

import { IComprobante, NewComprobante } from './comprobante.model';

export const sampleWithRequiredData: IComprobante = {
  id: 29614,
  serie: 'whene',
  correlativo: 1373,
  tipo: 'FACTURA',
  rucEmisor: 'till',
  razonSocialEmisor: 'majestically besides gracefully',
  subtotal: 31464.84,
  igv: 20503.91,
  total: 31062.1,
  estadoSunat: 'ACEPTADO',
  emitidoEn: dayjs('2026-03-09T21:27'),
};

export const sampleWithPartialData: IComprobante = {
  id: 27815,
  serie: 'duh b',
  correlativo: 32263,
  tipo: 'BOLETA',
  rucEmisor: 'greedily si',
  razonSocialEmisor: 'by',
  subtotal: 29108.12,
  igv: 26552.39,
  total: 252.3,
  hashSunat: 'brand',
  xmlSunat: 'reborn close onto',
  estadoSunat: 'BAJA',
  emitidoEn: dayjs('2026-03-09T16:23'),
  creadoPor: 'ah yowza',
};

export const sampleWithFullData: IComprobante = {
  id: 27197,
  serie: 'behin',
  correlativo: 4822,
  tipo: 'TICKET_NO_FISCAL',
  rucEmisor: 'provision',
  razonSocialEmisor: 'lanky actually mystify',
  subtotal: 7768.58,
  igv: 11149.51,
  total: 21932.58,
  hashSunat: 'until upright costume',
  xmlSunat: 'naturally',
  estadoSunat: 'ACEPTADO',
  emitidoEn: dayjs('2026-03-09T15:03'),
  creadoPor: 'nor whereas grown',
  fechaCreacion: dayjs('2026-03-09T16:36'),
  actualizadoPor: 'follower neatly subexpression',
  fechaActualizacion: dayjs('2026-03-09T23:34'),
};

export const sampleWithNewData: NewComprobante = {
  serie: 'afore',
  correlativo: 5406,
  tipo: 'TICKET_NO_FISCAL',
  rucEmisor: 'defrag',
  razonSocialEmisor: 'reluctantly minor',
  subtotal: 19094.12,
  igv: 23285.8,
  total: 15376.24,
  estadoSunat: 'ACEPTADO',
  emitidoEn: dayjs('2026-03-10T02:45'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
