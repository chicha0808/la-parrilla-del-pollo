import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ITurnoCaja, NewTurnoCaja } from '../turno-caja.model';

export type PartialUpdateTurnoCaja = Partial<ITurnoCaja> & Pick<ITurnoCaja, 'id'>;

type RestOf<T extends ITurnoCaja | NewTurnoCaja> = Omit<T, 'fechaApertura' | 'fechaCierre' | 'fechaCreacion' | 'fechaActualizacion'> & {
  fechaApertura?: string | null;
  fechaCierre?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestTurnoCaja = RestOf<ITurnoCaja>;

export type NewRestTurnoCaja = RestOf<NewTurnoCaja>;

export type PartialUpdateRestTurnoCaja = RestOf<PartialUpdateTurnoCaja>;

export type EntityResponseType = HttpResponse<ITurnoCaja>;
export type EntityArrayResponseType = HttpResponse<ITurnoCaja[]>;

@Injectable({ providedIn: 'root' })
export class TurnoCajaService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/turno-cajas');

  create(turnoCaja: NewTurnoCaja): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(turnoCaja);
    return this.http
      .post<RestTurnoCaja>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(turnoCaja: ITurnoCaja): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(turnoCaja);
    return this.http
      .put<RestTurnoCaja>(`${this.resourceUrl}/${this.getTurnoCajaIdentifier(turnoCaja)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(turnoCaja: PartialUpdateTurnoCaja): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(turnoCaja);
    return this.http
      .patch<RestTurnoCaja>(`${this.resourceUrl}/${this.getTurnoCajaIdentifier(turnoCaja)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestTurnoCaja>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestTurnoCaja[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getTurnoCajaIdentifier(turnoCaja: Pick<ITurnoCaja, 'id'>): number {
    return turnoCaja.id;
  }

  compareTurnoCaja(o1: Pick<ITurnoCaja, 'id'> | null, o2: Pick<ITurnoCaja, 'id'> | null): boolean {
    return o1 && o2 ? this.getTurnoCajaIdentifier(o1) === this.getTurnoCajaIdentifier(o2) : o1 === o2;
  }

  addTurnoCajaToCollectionIfMissing<Type extends Pick<ITurnoCaja, 'id'>>(
    turnoCajaCollection: Type[],
    ...turnoCajasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const turnoCajas: Type[] = turnoCajasToCheck.filter(isPresent);
    if (turnoCajas.length > 0) {
      const turnoCajaCollectionIdentifiers = turnoCajaCollection.map(turnoCajaItem => this.getTurnoCajaIdentifier(turnoCajaItem));
      const turnoCajasToAdd = turnoCajas.filter(turnoCajaItem => {
        const turnoCajaIdentifier = this.getTurnoCajaIdentifier(turnoCajaItem);
        if (turnoCajaCollectionIdentifiers.includes(turnoCajaIdentifier)) {
          return false;
        }
        turnoCajaCollectionIdentifiers.push(turnoCajaIdentifier);
        return true;
      });
      return [...turnoCajasToAdd, ...turnoCajaCollection];
    }
    return turnoCajaCollection;
  }

  protected convertDateFromClient<T extends ITurnoCaja | NewTurnoCaja | PartialUpdateTurnoCaja>(turnoCaja: T): RestOf<T> {
    return {
      ...turnoCaja,
      fechaApertura: turnoCaja.fechaApertura?.toJSON() ?? null,
      fechaCierre: turnoCaja.fechaCierre?.toJSON() ?? null,
      fechaCreacion: turnoCaja.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: turnoCaja.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restTurnoCaja: RestTurnoCaja): ITurnoCaja {
    return {
      ...restTurnoCaja,
      fechaApertura: restTurnoCaja.fechaApertura ? dayjs(restTurnoCaja.fechaApertura) : undefined,
      fechaCierre: restTurnoCaja.fechaCierre ? dayjs(restTurnoCaja.fechaCierre) : undefined,
      fechaCreacion: restTurnoCaja.fechaCreacion ? dayjs(restTurnoCaja.fechaCreacion) : undefined,
      fechaActualizacion: restTurnoCaja.fechaActualizacion ? dayjs(restTurnoCaja.fechaActualizacion) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestTurnoCaja>): HttpResponse<ITurnoCaja> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestTurnoCaja[]>): HttpResponse<ITurnoCaja[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
