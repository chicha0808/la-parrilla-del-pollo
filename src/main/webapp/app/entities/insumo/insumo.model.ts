import dayjs from 'dayjs/esm';

export interface IInsumo {
  id: number;
  nombre?: string | null;
  unidadMedida?: string | null;
  stockActual?: number | null;
  stockMinimo?: number | null;
  costoUnitario?: number | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
}

export type NewInsumo = Omit<IInsumo, 'id'> & { id: null };
