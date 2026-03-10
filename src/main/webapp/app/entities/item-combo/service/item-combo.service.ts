import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IItemCombo, NewItemCombo } from '../item-combo.model';

export type PartialUpdateItemCombo = Partial<IItemCombo> & Pick<IItemCombo, 'id'>;

export type EntityResponseType = HttpResponse<IItemCombo>;
export type EntityArrayResponseType = HttpResponse<IItemCombo[]>;

@Injectable({ providedIn: 'root' })
export class ItemComboService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/item-combos');

  create(itemCombo: NewItemCombo): Observable<EntityResponseType> {
    return this.http.post<IItemCombo>(this.resourceUrl, itemCombo, { observe: 'response' });
  }

  update(itemCombo: IItemCombo): Observable<EntityResponseType> {
    return this.http.put<IItemCombo>(`${this.resourceUrl}/${this.getItemComboIdentifier(itemCombo)}`, itemCombo, { observe: 'response' });
  }

  partialUpdate(itemCombo: PartialUpdateItemCombo): Observable<EntityResponseType> {
    return this.http.patch<IItemCombo>(`${this.resourceUrl}/${this.getItemComboIdentifier(itemCombo)}`, itemCombo, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IItemCombo>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IItemCombo[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getItemComboIdentifier(itemCombo: Pick<IItemCombo, 'id'>): number {
    return itemCombo.id;
  }

  compareItemCombo(o1: Pick<IItemCombo, 'id'> | null, o2: Pick<IItemCombo, 'id'> | null): boolean {
    return o1 && o2 ? this.getItemComboIdentifier(o1) === this.getItemComboIdentifier(o2) : o1 === o2;
  }

  addItemComboToCollectionIfMissing<Type extends Pick<IItemCombo, 'id'>>(
    itemComboCollection: Type[],
    ...itemCombosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const itemCombos: Type[] = itemCombosToCheck.filter(isPresent);
    if (itemCombos.length > 0) {
      const itemComboCollectionIdentifiers = itemComboCollection.map(itemComboItem => this.getItemComboIdentifier(itemComboItem));
      const itemCombosToAdd = itemCombos.filter(itemComboItem => {
        const itemComboIdentifier = this.getItemComboIdentifier(itemComboItem);
        if (itemComboCollectionIdentifiers.includes(itemComboIdentifier)) {
          return false;
        }
        itemComboCollectionIdentifiers.push(itemComboIdentifier);
        return true;
      });
      return [...itemCombosToAdd, ...itemComboCollection];
    }
    return itemComboCollection;
  }
}
