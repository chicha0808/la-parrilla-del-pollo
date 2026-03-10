import { IProducto } from 'app/entities/producto/producto.model';

export interface IItemCombo {
  id: number;
  cantidad?: number | null;
  descripcionOpcional?: string | null;
  productoHijo?: Pick<IProducto, 'id'> | null;
  productoPadre?: Pick<IProducto, 'id'> | null;
}

export type NewItemCombo = Omit<IItemCombo, 'id'> & { id: null };
