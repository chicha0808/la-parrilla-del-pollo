export interface IDireccionDelivery {
  id: number;
  direccion?: string | null;
  referencia?: string | null;
  distrito?: string | null;
  telefono?: string | null;
  nombreReceptor?: string | null;
}

export type NewDireccionDelivery = Omit<IDireccionDelivery, 'id'> & { id: null };
