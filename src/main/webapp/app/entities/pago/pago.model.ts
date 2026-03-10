import dayjs from 'dayjs/esm';
import { IPedido } from 'app/entities/pedido/pedido.model';
import { MetodoPago } from 'app/entities/enumerations/metodo-pago.model';

export interface IPago {
  id: number;
  monto?: number | null;
  igv?: number | null;
  metodoPago?: keyof typeof MetodoPago | null;
  referencia?: string | null;
  fechaHora?: dayjs.Dayjs | null;
  vuelto?: number | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  pedido?: Pick<IPedido, 'id'> | null;
}

export type NewPago = Omit<IPago, 'id'> & { id: null };
