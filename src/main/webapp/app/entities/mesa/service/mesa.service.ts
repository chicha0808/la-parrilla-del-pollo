import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IMesa, NewMesa } from '../mesa.model';

export type PartialUpdateMesa = Partial<IMesa> & Pick<IMesa, 'id'>;

type RestOf<T extends IMesa | NewMesa> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestMesa = RestOf<IMesa>;

export type NewRestMesa = RestOf<NewMesa>;

export type PartialUpdateRestMesa = RestOf<PartialUpdateMesa>;

export type EntityResponseType = HttpResponse<IMesa>;
export type EntityArrayResponseType = HttpResponse<IMesa[]>;

@Injectable({ providedIn: 'root' })
export class MesaService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/mesas');

  create(mesa: NewMesa): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(mesa);
    return this.http.post<RestMesa>(this.resourceUrl, copy, { observe: 'response' }).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(mesa: IMesa): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(mesa);
    return this.http
      .put<RestMesa>(`${this.resourceUrl}/${this.getMesaIdentifier(mesa)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(mesa: PartialUpdateMesa): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(mesa);
    return this.http
      .patch<RestMesa>(`${this.resourceUrl}/${this.getMesaIdentifier(mesa)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestMesa>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestMesa[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getMesaIdentifier(mesa: Pick<IMesa, 'id'>): number {
    return mesa.id;
  }

  compareMesa(o1: Pick<IMesa, 'id'> | null, o2: Pick<IMesa, 'id'> | null): boolean {
    return o1 && o2 ? this.getMesaIdentifier(o1) === this.getMesaIdentifier(o2) : o1 === o2;
  }

  addMesaToCollectionIfMissing<Type extends Pick<IMesa, 'id'>>(
    mesaCollection: Type[],
    ...mesasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const mesas: Type[] = mesasToCheck.filter(isPresent);
    if (mesas.length > 0) {
      const mesaCollectionIdentifiers = mesaCollection.map(mesaItem => this.getMesaIdentifier(mesaItem));
      const mesasToAdd = mesas.filter(mesaItem => {
        const mesaIdentifier = this.getMesaIdentifier(mesaItem);
        if (mesaCollectionIdentifiers.includes(mesaIdentifier)) {
          return false;
        }
        mesaCollectionIdentifiers.push(mesaIdentifier);
        return true;
      });
      return [...mesasToAdd, ...mesaCollection];
    }
    return mesaCollection;
  }

  protected convertDateFromClient<T extends IMesa | NewMesa | PartialUpdateMesa>(mesa: T): RestOf<T> {
    return {
      ...mesa,
      fechaCreacion: mesa.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: mesa.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restMesa: RestMesa): IMesa {
    return {
      ...restMesa,
      fechaCreacion: restMesa.fechaCreacion ? dayjs(restMesa.fechaCreacion) : undefined,
      fechaActualizacion: restMesa.fechaActualizacion ? dayjs(restMesa.fechaActualizacion) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestMesa>): HttpResponse<IMesa> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestMesa[]>): HttpResponse<IMesa[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
