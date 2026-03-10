import { IProducto } from 'app/entities/producto/producto.model';
import { IVarianteProducto } from 'app/entities/variante-producto/variante-producto.model';
import { IPedido } from 'app/entities/pedido/pedido.model';

export interface IDetallePedido {
  id: number;
  cantidad?: number | null;
  precioUnitario?: number | null;
  subtotal?: number | null;
  descuento?: number | null;
  nota?: string | null;
  producto?: Pick<IProducto, 'id'> | null;
  variante?: Pick<IVarianteProducto, 'id'> | null;
  pedido?: Pick<IPedido, 'id'> | null;
}

export type NewDetallePedido = Omit<IDetallePedido, 'id'> & { id: null };
