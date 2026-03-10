import dayjs from 'dayjs/esm';
import { CargoEmpleado } from 'app/entities/enumerations/cargo-empleado.model';

export interface IEmpleado {
  id: number;
  nombres?: string | null;
  apellidos?: string | null;
  dni?: string | null;
  telefono?: string | null;
  cargo?: keyof typeof CargoEmpleado | null;
  activo?: boolean | null;
  fechaIngreso?: dayjs.Dayjs | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
}

export type NewEmpleado = Omit<IEmpleado, 'id'> & { id: null };
