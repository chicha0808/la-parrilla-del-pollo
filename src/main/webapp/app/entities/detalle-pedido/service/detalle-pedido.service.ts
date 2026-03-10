import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IDetallePedido, NewDetallePedido } from '../detalle-pedido.model';

export type PartialUpdateDetallePedido = Partial<IDetallePedido> & Pick<IDetallePedido, 'id'>;

export type EntityResponseType = HttpResponse<IDetallePedido>;
export type EntityArrayResponseType = HttpResponse<IDetallePedido[]>;

@Injectable({ providedIn: 'root' })
export class DetallePedidoService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/detalle-pedidos');

  create(detallePedido: NewDetallePedido): Observable<EntityResponseType> {
    return this.http.post<IDetallePedido>(this.resourceUrl, detallePedido, { observe: 'response' });
  }

  update(detallePedido: IDetallePedido): Observable<EntityResponseType> {
    return this.http.put<IDetallePedido>(`${this.resourceUrl}/${this.getDetallePedidoIdentifier(detallePedido)}`, detallePedido, {
      observe: 'response',
    });
  }

  partialUpdate(detallePedido: PartialUpdateDetallePedido): Observable<EntityResponseType> {
    return this.http.patch<IDetallePedido>(`${this.resourceUrl}/${this.getDetallePedidoIdentifier(detallePedido)}`, detallePedido, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IDetallePedido>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IDetallePedido[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getDetallePedidoIdentifier(detallePedido: Pick<IDetallePedido, 'id'>): number {
    return detallePedido.id;
  }

  compareDetallePedido(o1: Pick<IDetallePedido, 'id'> | null, o2: Pick<IDetallePedido, 'id'> | null): boolean {
    return o1 && o2 ? this.getDetallePedidoIdentifier(o1) === this.getDetallePedidoIdentifier(o2) : o1 === o2;
  }

  addDetallePedidoToCollectionIfMissing<Type extends Pick<IDetallePedido, 'id'>>(
    detallePedidoCollection: Type[],
    ...detallePedidosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const detallePedidos: Type[] = detallePedidosToCheck.filter(isPresent);
    if (detallePedidos.length > 0) {
      const detallePedidoCollectionIdentifiers = detallePedidoCollection.map(detallePedidoItem =>
        this.getDetallePedidoIdentifier(detallePedidoItem),
      );
      const detallePedidosToAdd = detallePedidos.filter(detallePedidoItem => {
        const detallePedidoIdentifier = this.getDetallePedidoIdentifier(detallePedidoItem);
        if (detallePedidoCollectionIdentifiers.includes(detallePedidoIdentifier)) {
          return false;
        }
        detallePedidoCollectionIdentifiers.push(detallePedidoIdentifier);
        return true;
      });
      return [...detallePedidosToAdd, ...detallePedidoCollection];
    }
    return detallePedidoCollection;
  }
}
