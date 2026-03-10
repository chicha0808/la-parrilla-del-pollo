import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IDireccionDelivery, NewDireccionDelivery } from '../direccion-delivery.model';

export type PartialUpdateDireccionDelivery = Partial<IDireccionDelivery> & Pick<IDireccionDelivery, 'id'>;

export type EntityResponseType = HttpResponse<IDireccionDelivery>;
export type EntityArrayResponseType = HttpResponse<IDireccionDelivery[]>;

@Injectable({ providedIn: 'root' })
export class DireccionDeliveryService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/direccion-deliveries');

  create(direccionDelivery: NewDireccionDelivery): Observable<EntityResponseType> {
    return this.http.post<IDireccionDelivery>(this.resourceUrl, direccionDelivery, { observe: 'response' });
  }

  update(direccionDelivery: IDireccionDelivery): Observable<EntityResponseType> {
    return this.http.put<IDireccionDelivery>(
      `${this.resourceUrl}/${this.getDireccionDeliveryIdentifier(direccionDelivery)}`,
      direccionDelivery,
      { observe: 'response' },
    );
  }

  partialUpdate(direccionDelivery: PartialUpdateDireccionDelivery): Observable<EntityResponseType> {
    return this.http.patch<IDireccionDelivery>(
      `${this.resourceUrl}/${this.getDireccionDeliveryIdentifier(direccionDelivery)}`,
      direccionDelivery,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IDireccionDelivery>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IDireccionDelivery[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getDireccionDeliveryIdentifier(direccionDelivery: Pick<IDireccionDelivery, 'id'>): number {
    return direccionDelivery.id;
  }

  compareDireccionDelivery(o1: Pick<IDireccionDelivery, 'id'> | null, o2: Pick<IDireccionDelivery, 'id'> | null): boolean {
    return o1 && o2 ? this.getDireccionDeliveryIdentifier(o1) === this.getDireccionDeliveryIdentifier(o2) : o1 === o2;
  }

  addDireccionDeliveryToCollectionIfMissing<Type extends Pick<IDireccionDelivery, 'id'>>(
    direccionDeliveryCollection: Type[],
    ...direccionDeliveriesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const direccionDeliveries: Type[] = direccionDeliveriesToCheck.filter(isPresent);
    if (direccionDeliveries.length > 0) {
      const direccionDeliveryCollectionIdentifiers = direccionDeliveryCollection.map(direccionDeliveryItem =>
        this.getDireccionDeliveryIdentifier(direccionDeliveryItem),
      );
      const direccionDeliveriesToAdd = direccionDeliveries.filter(direccionDeliveryItem => {
        const direccionDeliveryIdentifier = this.getDireccionDeliveryIdentifier(direccionDeliveryItem);
        if (direccionDeliveryCollectionIdentifiers.includes(direccionDeliveryIdentifier)) {
          return false;
        }
        direccionDeliveryCollectionIdentifiers.push(direccionDeliveryIdentifier);
        return true;
      });
      return [...direccionDeliveriesToAdd, ...direccionDeliveryCollection];
    }
    return direccionDeliveryCollection;
  }
}
