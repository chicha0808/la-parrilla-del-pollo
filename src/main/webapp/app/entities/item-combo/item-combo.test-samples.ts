import { IItemCombo, NewItemCombo } from './item-combo.model';

export const sampleWithRequiredData: IItemCombo = {
  id: 18021,
  cantidad: 3549,
};

export const sampleWithPartialData: IItemCombo = {
  id: 28572,
  cantidad: 479,
};

export const sampleWithFullData: IItemCombo = {
  id: 24504,
  cantidad: 21276,
  descripcionOpcional: 'dirty so trash',
};

export const sampleWithNewData: NewItemCombo = {
  cantidad: 5057,
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
