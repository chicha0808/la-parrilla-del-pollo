import dayjs from 'dayjs/esm';
import { IPedido } from 'app/entities/pedido/pedido.model';
import { TipoDescuento } from 'app/entities/enumerations/tipo-descuento.model';

export interface IPromocion {
  id: number;
  codigo?: string | null;
  nombre?: string | null;
  descripcion?: string | null;
  tipoDescuento?: keyof typeof TipoDescuento | null;
  valorDescuento?: number | null;
  montoMinimo?: number | null;
  fechaInicio?: dayjs.Dayjs | null;
  fechaFin?: dayjs.Dayjs | null;
  soloParaLlevar?: boolean | null;
  activo?: boolean | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  pedidos?: Pick<IPedido, 'id'>[] | null;
}

export type NewPromocion = Omit<IPromocion, 'id'> & { id: null };
