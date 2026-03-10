import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IComprobante, NewComprobante } from '../comprobante.model';

export type PartialUpdateComprobante = Partial<IComprobante> & Pick<IComprobante, 'id'>;

type RestOf<T extends IComprobante | NewComprobante> = Omit<T, 'emitidoEn' | 'fechaCreacion' | 'fechaActualizacion'> & {
  emitidoEn?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestComprobante = RestOf<IComprobante>;

export type NewRestComprobante = RestOf<NewComprobante>;

export type PartialUpdateRestComprobante = RestOf<PartialUpdateComprobante>;

export type EntityResponseType = HttpResponse<IComprobante>;
export type EntityArrayResponseType = HttpResponse<IComprobante[]>;

@Injectable({ providedIn: 'root' })
export class ComprobanteService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/comprobantes');

  create(comprobante: NewComprobante): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(comprobante);
    return this.http
      .post<RestComprobante>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(comprobante: IComprobante): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(comprobante);
    return this.http
      .put<RestComprobante>(`${this.resourceUrl}/${this.getComprobanteIdentifier(comprobante)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(comprobante: PartialUpdateComprobante): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(comprobante);
    return this.http
      .patch<RestComprobante>(`${this.resourceUrl}/${this.getComprobanteIdentifier(comprobante)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestComprobante>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestComprobante[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getComprobanteIdentifier(comprobante: Pick<IComprobante, 'id'>): number {
    return comprobante.id;
  }

  compareComprobante(o1: Pick<IComprobante, 'id'> | null, o2: Pick<IComprobante, 'id'> | null): boolean {
    return o1 && o2 ? this.getComprobanteIdentifier(o1) === this.getComprobanteIdentifier(o2) : o1 === o2;
  }

  addComprobanteToCollectionIfMissing<Type extends Pick<IComprobante, 'id'>>(
    comprobanteCollection: Type[],
    ...comprobantesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const comprobantes: Type[] = comprobantesToCheck.filter(isPresent);
    if (comprobantes.length > 0) {
      const comprobanteCollectionIdentifiers = comprobanteCollection.map(comprobanteItem => this.getComprobanteIdentifier(comprobanteItem));
      const comprobantesToAdd = comprobantes.filter(comprobanteItem => {
        const comprobanteIdentifier = this.getComprobanteIdentifier(comprobanteItem);
        if (comprobanteCollectionIdentifiers.includes(comprobanteIdentifier)) {
          return false;
        }
        comprobanteCollectionIdentifiers.push(comprobanteIdentifier);
        return true;
      });
      return [...comprobantesToAdd, ...comprobanteCollection];
    }
    return comprobanteCollection;
  }

  protected convertDateFromClient<T extends IComprobante | NewComprobante | PartialUpdateComprobante>(comprobante: T): RestOf<T> {
    return {
      ...comprobante,
      emitidoEn: comprobante.emitidoEn?.toJSON() ?? null,
      fechaCreacion: comprobante.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: comprobante.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restComprobante: RestComprobante): IComprobante {
    return {
      ...restComprobante,
      emitidoEn: restComprobante.emitidoEn ? dayjs(restComprobante.emitidoEn) : undefined,
      fechaCreacion: restComprobante.fechaCreacion ? dayjs(restComprobante.fechaCreacion) : undefined,
      fechaActualizacion: restComprobante.fechaActualizacion ? dayjs(restComprobante.fechaActualizacion) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestComprobante>): HttpResponse<IComprobante> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestComprobante[]>): HttpResponse<IComprobante[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
