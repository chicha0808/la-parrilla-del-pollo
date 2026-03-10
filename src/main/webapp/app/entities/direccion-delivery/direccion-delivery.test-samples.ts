import { IDireccionDelivery, NewDireccionDelivery } from './direccion-delivery.model';

export const sampleWithRequiredData: IDireccionDelivery = {
  id: 25271,
  direccion: 'careless',
  telefono: 'switch remarkab',
  nombreReceptor: 'knife',
};

export const sampleWithPartialData: IDireccionDelivery = {
  id: 13791,
  direccion: 'hm incomplete',
  referencia: 'um',
  telefono: 'gnaw wing sweet',
  nombreReceptor: 'chubby strait but',
};

export const sampleWithFullData: IDireccionDelivery = {
  id: 1184,
  direccion: 'oddly',
  referencia: 'secondary veto absentmindedly',
  distrito: 'jaggedly but',
  telefono: 'short-term dece',
  nombreReceptor: 'snuggle among whenever',
};

export const sampleWithNewData: NewDireccionDelivery = {
  direccion: 'vibrant hm save',
  telefono: 'pfft now',
  nombreReceptor: 'aside trivial',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
