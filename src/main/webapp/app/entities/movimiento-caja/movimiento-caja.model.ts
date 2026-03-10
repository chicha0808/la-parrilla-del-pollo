import dayjs from 'dayjs/esm';
import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { ITurnoCaja } from 'app/entities/turno-caja/turno-caja.model';
import { TipoMovimiento } from 'app/entities/enumerations/tipo-movimiento.model';

export interface IMovimientoCaja {
  id: number;
  tipo?: keyof typeof TipoMovimiento | null;
  monto?: number | null;
  descripcion?: string | null;
  fechaHora?: dayjs.Dayjs | null;
  comprobante?: string | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  cajero?: Pick<IUsuarioSistema, 'id'> | null;
  turnoCaja?: Pick<ITurnoCaja, 'id'> | null;
}

export type NewMovimientoCaja = Omit<IMovimientoCaja, 'id'> & { id: null };
