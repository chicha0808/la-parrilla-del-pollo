import dayjs from 'dayjs/esm';

export interface ICategoria {
  id: number;
  nombre?: string | null;
  descripcion?: string | null;
  icono?: string | null;
  orden?: number | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
}

export type NewCategoria = Omit<ICategoria, 'id'> & { id: null };
