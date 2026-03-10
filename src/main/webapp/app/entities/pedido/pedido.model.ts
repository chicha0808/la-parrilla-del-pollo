import dayjs from 'dayjs/esm';
import { IDireccionDelivery } from 'app/entities/direccion-delivery/direccion-delivery.model';
import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { IMesa } from 'app/entities/mesa/mesa.model';
import { ICliente } from 'app/entities/cliente/cliente.model';
import { ITurnoCaja } from 'app/entities/turno-caja/turno-caja.model';
import { IPromocion } from 'app/entities/promocion/promocion.model';
import { TipoPedido } from 'app/entities/enumerations/tipo-pedido.model';
import { EstadoPedido } from 'app/entities/enumerations/estado-pedido.model';

export interface IPedido {
  id: number;
  numeroPedido?: string | null;
  fechaHora?: dayjs.Dayjs | null;
  tipoPedido?: keyof typeof TipoPedido | null;
  estadoPedido?: keyof typeof EstadoPedido | null;
  subtotal?: number | null;
  descuento?: number | null;
  total?: number | null;
  observaciones?: string | null;
  numeroPax?: number | null;
  horaEntrega?: dayjs.Dayjs | null;
  creadoPor?: string | null;
  fechaCreacion?: dayjs.Dayjs | null;
  actualizadoPor?: string | null;
  fechaActualizacion?: dayjs.Dayjs | null;
  direccionDelivery?: Pick<IDireccionDelivery, 'id'> | null;
  cajero?: Pick<IUsuarioSistema, 'id'> | null;
  mesa?: Pick<IMesa, 'id'> | null;
  cliente?: Pick<ICliente, 'id'> | null;
  turnoCaja?: Pick<ITurnoCaja, 'id'> | null;
  promociones?: Pick<IPromocion, 'id'>[] | null;
}

export type NewPedido = Omit<IPedido, 'id'> & { id: null };
