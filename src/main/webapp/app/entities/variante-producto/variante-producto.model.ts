import { IProducto } from 'app/entities/producto/producto.model';

export interface IVarianteProducto {
  id: number;
  nombre?: string | null;
  precio?: number | null;
  disponible?: boolean | null;
  producto?: Pick<IProducto, 'id'> | null;
}

export type NewVarianteProducto = Omit<IVarianteProducto, 'id'> & { id: null };
