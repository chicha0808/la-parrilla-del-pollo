export interface IAmbiente {
  id: number;
  nombre?: string | null;
  descripcion?: string | null;
}

export type NewAmbiente = Omit<IAmbiente, 'id'> & { id: null };
