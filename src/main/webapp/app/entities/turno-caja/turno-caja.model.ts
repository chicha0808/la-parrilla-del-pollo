import dayjs from 'dayjs/esm';
import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { EstadoTurno } from 'app/entities/enumerations/estado-turno.model';

export interface ITurnoCaja {
  id: number;
  fechaApertura?: dayjs.Dayjs | null;
  montoApertura?: number | null;
  fechaCierre?: dayjs.Dayjs | null;
  montoEfectivoReal?: number | null;
  montoEsperado?: number | null;
  diferencia?: number | null;
  observaciones?: string | null;
  estado?: keyof typeof EstadoTurno | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  cajero?: Pick<IUsuarioSistema, 'id'> | null;
}

export type NewTurnoCaja = Omit<ITurnoCaja, 'id'> & { id: null };
