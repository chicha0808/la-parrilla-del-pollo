import dayjs from 'dayjs/esm';
import { ICategoria } from 'app/entities/categoria/categoria.model';
import { EstadoProducto } from 'app/entities/enumerations/estado-producto.model';

export interface IProducto {
  id: number;
  codigo?: string | null;
  nombre?: string | null;
  descripcion?: string | null;
  precio?: number | null;
  esCombo?: boolean | null;
  estado?: keyof typeof EstadoProducto | null;
  imagenUrl?: string | null;
  tiempoPreparacion?: number | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  categoria?: Pick<ICategoria, 'id'> | null;
}

export type NewProducto = Omit<IProducto, 'id'> & { id: null };
