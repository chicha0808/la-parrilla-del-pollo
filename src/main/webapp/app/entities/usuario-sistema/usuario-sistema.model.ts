import dayjs from 'dayjs/esm';
import { IEmpleado } from 'app/entities/empleado/empleado.model';

export interface IUsuarioSistema {
  id: number;
  nombreUsuario?: string | null;
  contrasena?: string | null;
  activo?: boolean | null;
  ultimoAcceso?: dayjs.Dayjs | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  empleado?: Pick<IEmpleado, 'id'> | null;
}

export type NewUsuarioSistema = Omit<IUsuarioSistema, 'id'> & { id: null };
