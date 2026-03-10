import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IMovimientoCaja, NewMovimientoCaja } from '../movimiento-caja.model';

export type PartialUpdateMovimientoCaja = Partial<IMovimientoCaja> & Pick<IMovimientoCaja, 'id'>;

type RestOf<T extends IMovimientoCaja | NewMovimientoCaja> = Omit<T, 'fechaHora' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaHora?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestMovimientoCaja = RestOf<IMovimientoCaja>;

export type NewRestMovimientoCaja = RestOf<NewMovimientoCaja>;

export type PartialUpdateRestMovimientoCaja = RestOf<PartialUpdateMovimientoCaja>;

export type EntityResponseType = HttpResponse<IMovimientoCaja>;
export type EntityArrayResponseType = HttpResponse<IMovimientoCaja[]>;

@Injectable({ providedIn: 'root' })
export class MovimientoCajaService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/movimiento-cajas');

  create(movimientoCaja: NewMovimientoCaja): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(movimientoCaja);
    return this.http
      .post<RestMovimientoCaja>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(movimientoCaja: IMovimientoCaja): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(movimientoCaja);
    return this.http
      .put<RestMovimientoCaja>(`${this.resourceUrl}/${this.getMovimientoCajaIdentifier(movimientoCaja)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(movimientoCaja: PartialUpdateMovimientoCaja): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(movimientoCaja);
    return this.http
      .patch<RestMovimientoCaja>(`${this.resourceUrl}/${this.getMovimientoCajaIdentifier(movimientoCaja)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestMovimientoCaja>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMovimientoCaja[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getMovimientoCajaIdentifier(movimientoCaja: Pick<IMovimientoCaja, 'id'>): number {
    return movimientoCaja.id;
  }

  compareMovimientoCaja(o1: Pick<IMovimientoCaja, 'id'> | null, o2: Pick<IMovimientoCaja, 'id'> | null): boolean {
    return o1 && o2 ? this.getMovimientoCajaIdentifier(o1) === this.getMovimientoCajaIdentifier(o2) : o1 === o2;
  }

  addMovimientoCajaToCollectionIfMissing<Type extends Pick<IMovimientoCaja, 'id'>>(
    movimientoCajaCollection: Type[],
    ...movimientoCajasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const movimientoCajas: Type[] = movimientoCajasToCheck.filter(isPresent);
    if (movimientoCajas.length > 0) {
      const movimientoCajaCollectionIdentifiers = movimientoCajaCollection.map(movimientoCajaItem =>
        this.getMovimientoCajaIdentifier(movimientoCajaItem),
      );
      const movimientoCajasToAdd = movimientoCajas.filter(movimientoCajaItem => {
        const movimientoCajaIdentifier = this.getMovimientoCajaIdentifier(movimientoCajaItem);
        if (movimientoCajaCollectionIdentifiers.includes(movimientoCajaIdentifier)) {
          return false;
        }
        movimientoCajaCollectionIdentifiers.push(movimientoCajaIdentifier);
        return true;
      });
      return [...movimientoCajasToAdd, ...movimientoCajaCollection];
    }
    return movimientoCajaCollection;
  }

  protected convertDateFromClient<T extends IMovimientoCaja | NewMovimientoCaja | PartialUpdateMovimientoCaja>(
    movimientoCaja: T,
  ): RestOf<T> {
    return {
      ...movimientoCaja,
      fechaHora: movimientoCaja.fechaHora?.toJSON() ?? null,
      fechaCreacion: movimientoCaja.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: movimientoCaja.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restMovimientoCaja: RestMovimientoCaja): IMovimientoCaja {
    return {
      ...restMovimientoCaja,
      fechaHora: restMovimientoCaja.fechaHora ? dayjs(restMovimientoCaja.fechaHora) : undefined,
      fechaCreacion: restMovimientoCaja.fechaCreacion ? dayjs(restMovimientoCaja.fechaCreacion) : undefined,
      fechaActualizacion: restMovimientoCaja.fechaActualizacion ? dayjs(restMovimientoCaja.fechaActualizacion) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestMovimientoCaja>): HttpResponse<IMovimientoCaja> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestMovimientoCaja[]>): HttpResponse<IMovimientoCaja[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
