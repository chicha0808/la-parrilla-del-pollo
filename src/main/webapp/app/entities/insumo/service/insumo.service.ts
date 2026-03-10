import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IInsumo, NewInsumo } from '../insumo.model';

export type PartialUpdateInsumo = Partial<IInsumo> & Pick<IInsumo, 'id'>;

type RestOf<T extends IInsumo | NewInsumo> = Omit<T, 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestInsumo = RestOf<IInsumo>;

export type NewRestInsumo = RestOf<NewInsumo>;

export type PartialUpdateRestInsumo = RestOf<PartialUpdateInsumo>;

export type EntityResponseType = HttpResponse<IInsumo>;
export type EntityArrayResponseType = HttpResponse<IInsumo[]>;

@Injectable({ providedIn: 'root' })
export class InsumoService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/insumos');

  create(insumo: NewInsumo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(insumo);
    return this.http
      .post<RestInsumo>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(insumo: IInsumo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(insumo);
    return this.http
      .put<RestInsumo>(`${this.resourceUrl}/${this.getInsumoIdentifier(insumo)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(insumo: PartialUpdateInsumo): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(insumo);
    return this.http
      .patch<RestInsumo>(`${this.resourceUrl}/${this.getInsumoIdentifier(insumo)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestInsumo>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestInsumo[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getInsumoIdentifier(insumo: Pick<IInsumo, 'id'>): number {
    return insumo.id;
  }

  compareInsumo(o1: Pick<IInsumo, 'id'> | null, o2: Pick<IInsumo, 'id'> | null): boolean {
    return o1 && o2 ? this.getInsumoIdentifier(o1) === this.getInsumoIdentifier(o2) : o1 === o2;
  }

  addInsumoToCollectionIfMissing<Type extends Pick<IInsumo, 'id'>>(
    insumoCollection: Type[],
    ...insumosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const insumos: Type[] = insumosToCheck.filter(isPresent);
    if (insumos.length > 0) {
      const insumoCollectionIdentifiers = insumoCollection.map(insumoItem => this.getInsumoIdentifier(insumoItem));
      const insumosToAdd = insumos.filter(insumoItem => {
        const insumoIdentifier = this.getInsumoIdentifier(insumoItem);
        if (insumoCollectionIdentifiers.includes(insumoIdentifier)) {
          return false;
        }
        insumoCollectionIdentifiers.push(insumoIdentifier);
        return true;
      });
      return [...insumosToAdd, ...insumoCollection];
    }
    return insumoCollection;
  }

  protected convertDateFromClient<T extends IInsumo | NewInsumo | PartialUpdateInsumo>(insumo: T): RestOf<T> {
    return {
      ...insumo,
      fechaCreacion: insumo.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: insumo.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restInsumo: RestInsumo): IInsumo {
    return {
      ...restInsumo,
      fechaCreacion: restInsumo.fechaCreacion ? dayjs(restInsumo.fechaCreacion) : undefined,
      fechaActualizacion: restInsumo.fechaActualizacion ? dayjs(restInsumo.fechaActualizacion) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestInsumo>): HttpResponse<IInsumo> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestInsumo[]>): HttpResponse<IInsumo[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
