import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IUsuarioSistema, NewUsuarioSistema } from '../usuario-sistema.model';

export type PartialUpdateUsuarioSistema = Partial<IUsuarioSistema> & Pick<IUsuarioSistema, 'id'>;

type RestOf<T extends IUsuarioSistema | NewUsuarioSistema> = Omit<T, 'ultimoAcceso' | 'fechaCreacion' | 'fechaActualizacion'> & {
  ultimoAcceso?: string | null;
  fechaCreacion?: string | null;
  fechaActualizacion?: string | null;
};

export type RestUsuarioSistema = RestOf<IUsuarioSistema>;

export type NewRestUsuarioSistema = RestOf<NewUsuarioSistema>;

export type PartialUpdateRestUsuarioSistema = RestOf<PartialUpdateUsuarioSistema>;

export type EntityResponseType = HttpResponse<IUsuarioSistema>;
export type EntityArrayResponseType = HttpResponse<IUsuarioSistema[]>;

@Injectable({ providedIn: 'root' })
export class UsuarioSistemaService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/usuario-sistemas');

  create(usuarioSistema: NewUsuarioSistema): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(usuarioSistema);
    return this.http
      .post<RestUsuarioSistema>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(usuarioSistema: IUsuarioSistema): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(usuarioSistema);
    return this.http
      .put<RestUsuarioSistema>(`${this.resourceUrl}/${this.getUsuarioSistemaIdentifier(usuarioSistema)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(usuarioSistema: PartialUpdateUsuarioSistema): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(usuarioSistema);
    return this.http
      .patch<RestUsuarioSistema>(`${this.resourceUrl}/${this.getUsuarioSistemaIdentifier(usuarioSistema)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestUsuarioSistema>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestUsuarioSistema[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getUsuarioSistemaIdentifier(usuarioSistema: Pick<IUsuarioSistema, 'id'>): number {
    return usuarioSistema.id;
  }

  compareUsuarioSistema(o1: Pick<IUsuarioSistema, 'id'> | null, o2: Pick<IUsuarioSistema, 'id'> | null): boolean {
    return o1 && o2 ? this.getUsuarioSistemaIdentifier(o1) === this.getUsuarioSistemaIdentifier(o2) : o1 === o2;
  }

  addUsuarioSistemaToCollectionIfMissing<Type extends Pick<IUsuarioSistema, 'id'>>(
    usuarioSistemaCollection: Type[],
    ...usuarioSistemasToCheck: (Type | null | undefined)[]
  ): Type[] {
    const usuarioSistemas: Type[] = usuarioSistemasToCheck.filter(isPresent);
    if (usuarioSistemas.length > 0) {
      const usuarioSistemaCollectionIdentifiers = usuarioSistemaCollection.map(usuarioSistemaItem =>
        this.getUsuarioSistemaIdentifier(usuarioSistemaItem),
      );
      const usuarioSistemasToAdd = usuarioSistemas.filter(usuarioSistemaItem => {
        const usuarioSistemaIdentifier = this.getUsuarioSistemaIdentifier(usuarioSistemaItem);
        if (usuarioSistemaCollectionIdentifiers.includes(usuarioSistemaIdentifier)) {
          return false;
        }
        usuarioSistemaCollectionIdentifiers.push(usuarioSistemaIdentifier);
        return true;
      });
      return [...usuarioSistemasToAdd, ...usuarioSistemaCollection];
    }
    return usuarioSistemaCollection;
  }

  protected convertDateFromClient<T extends IUsuarioSistema | NewUsuarioSistema | PartialUpdateUsuarioSistema>(
    usuarioSistema: T,
  ): RestOf<T> {
    return {
      ...usuarioSistema,
      ultimoAcceso: usuarioSistema.ultimoAcceso?.toJSON() ?? null,
      fechaCreacion: usuarioSistema.fechaCreacion?.toJSON() ?? null,
      fechaActualizacion: usuarioSistema.fechaActualizacion?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restUsuarioSistema: RestUsuarioSistema): IUsuarioSistema {
    return {
      ...restUsuarioSistema,
      ultimoAcceso: restUsuarioSistema.ultimoAcceso ? dayjs(restUsuarioSistema.ultimoAcceso) : undefined,
      fechaCreacion: restUsuarioSistema.fechaCreacion ? dayjs(restUsuarioSistema.fechaCreacion) : undefined,
      fechaActualizacion: restUsuarioSistema.fechaActualizacion ? dayjs(restUsuarioSistema.fechaActualizacion) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestUsuarioSistema>): HttpResponse<IUsuarioSistema> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestUsuarioSistema[]>): HttpResponse<IUsuarioSistema[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
