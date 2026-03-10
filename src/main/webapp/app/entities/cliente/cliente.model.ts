import dayjs from 'dayjs/esm';

export interface ICliente {
  id: number;
  nombres?: string | null;
  apellidos?: string | null;
  dni?: string | null;
  ruc?: string | null;
  telefono?: string | null;
  correo?: string | null;
  direccion?: string | null;
  puntosFidelidad?: number | null;
  fechaRegistro?: dayjs.Dayjs | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
}

export type NewCliente = Omit<ICliente, 'id'> & { id: null };
