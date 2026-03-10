import dayjs from 'dayjs/esm';
import { IPedido } from 'app/entities/pedido/pedido.model';
import { TipoComprobante } from 'app/entities/enumerations/tipo-comprobante.model';
import { EstadoSunat } from 'app/entities/enumerations/estado-sunat.model';

export interface IComprobante {
  id: number;
  serie?: string | null;
  correlativo?: number | null;
  tipo?: keyof typeof TipoComprobante | null;
  rucEmisor?: string | null;
  razonSocialEmisor?: string | null;
  subtotal?: number | null;
  igv?: number | null;
  total?: number | null;
  hashSunat?: string | null;
  xmlSunat?: string | null;
  estadoSunat?: keyof typeof EstadoSunat | null;
  emitidoEn?: dayjs.Dayjs | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  pedido?: Pick<IPedido, 'id'> | null;
}

export type NewComprobante = Omit<IComprobante, 'id'> & { id: null };
