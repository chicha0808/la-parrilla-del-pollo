import { IAmbiente, NewAmbiente } from './ambiente.model';

export const sampleWithRequiredData: IAmbiente = {
  id: 3267,
  nombre: 'famously fooey executor',
};

export const sampleWithPartialData: IAmbiente = {
  id: 17318,
  nombre: 'divert',
};

export const sampleWithFullData: IAmbiente = {
  id: 16143,
  nombre: 'if',
  descripcion: 'inasmuch bah',
};

export const sampleWithNewData: NewAmbiente = {
  nombre: 'beneath lumpy',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
