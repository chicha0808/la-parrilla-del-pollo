import dayjs from 'dayjs/esm';
import { IAmbiente } from 'app/entities/ambiente/ambiente.model';
import { EstadoMesa } from 'app/entities/enumerations/estado-mesa.model';

export interface IMesa {
  id: number;
  numero?: number | null;
  capacidad?: number | null;
  estado?: keyof typeof EstadoMesa | null;
  qrCode?: string | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  ambiente?: Pick<IAmbiente, 'id'> | null;
}

export type NewMesa = Omit<IMesa, 'id'> & { id: null };
