import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAmbiente, NewAmbiente } from '../ambiente.model';

export type PartialUpdateAmbiente = Partial<IAmbiente> & Pick<IAmbiente, 'id'>;

export type EntityResponseType = HttpResponse<IAmbiente>;
export type EntityArrayResponseType = HttpResponse<IAmbiente[]>;

@Injectable({ providedIn: 'root' })
export class AmbienteService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/ambientes');

  create(ambiente: NewAmbiente): Observable<EntityResponseType> {
    return this.http.post<IAmbiente>(this.resourceUrl, ambiente, { observe: 'response' });
  }

  update(ambiente: IAmbiente): Observable<EntityResponseType> {
    return this.http.put<IAmbiente>(`${this.resourceUrl}/${this.getAmbienteIdentifier(ambiente)}`, ambiente, { observe: 'response' });
  }

  partialUpdate(ambiente: PartialUpdateAmbiente): Observable<EntityResponseType> {
    return this.http.patch<IAmbiente>(`${this.resourceUrl}/${this.getAmbienteIdentifier(ambiente)}`, ambiente, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAmbiente>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAmbiente[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAmbienteIdentifier(ambiente: Pick<IAmbiente, 'id'>): number {
    return ambiente.id;
  }

  compareAmbiente(o1: Pick<IAmbiente, 'id'> | null, o2: Pick<IAmbiente, 'id'> | null): boolean {
    return o1 && o2 ? this.getAmbienteIdentifier(o1) === this.getAmbienteIdentifier(o2) : o1 === o2;
  }

  addAmbienteToCollectionIfMissing<Type extends Pick<IAmbiente, 'id'>>(
    ambienteCollection: Type[],
    ...ambientesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const ambientes: Type[] = ambientesToCheck.filter(isPresent);
    if (ambientes.length > 0) {
      const ambienteCollectionIdentifiers = ambienteCollection.map(ambienteItem => this.getAmbienteIdentifier(ambienteItem));
      const ambientesToAdd = ambientes.filter(ambienteItem => {
        const ambienteIdentifier = this.getAmbienteIdentifier(ambienteItem);
        if (ambienteCollectionIdentifiers.includes(ambienteIdentifier)) {
          return false;
        }
        ambienteCollectionIdentifiers.push(ambienteIdentifier);
        return true;
      });
      return [...ambientesToAdd, ...ambienteCollection];
    }
    return ambienteCollection;
  }
}
