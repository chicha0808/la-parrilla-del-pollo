import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IVarianteProducto, NewVarianteProducto } from '../variante-producto.model';

export type PartialUpdateVarianteProducto = Partial<IVarianteProducto> & Pick<IVarianteProducto, 'id'>;

export type EntityResponseType = HttpResponse<IVarianteProducto>;
export type EntityArrayResponseType = HttpResponse<IVarianteProducto[]>;

@Injectable({ providedIn: 'root' })
export class VarianteProductoService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/variante-productos');

  create(varianteProducto: NewVarianteProducto): Observable<EntityResponseType> {
    return this.http.post<IVarianteProducto>(this.resourceUrl, varianteProducto, { observe: 'response' });
  }

  update(varianteProducto: IVarianteProducto): Observable<EntityResponseType> {
    return this.http.put<IVarianteProducto>(
      `${this.resourceUrl}/${this.getVarianteProductoIdentifier(varianteProducto)}`,
      varianteProducto,
      { observe: 'response' },
    );
  }

  partialUpdate(varianteProducto: PartialUpdateVarianteProducto): Observable<EntityResponseType> {
    return this.http.patch<IVarianteProducto>(
      `${this.resourceUrl}/${this.getVarianteProductoIdentifier(varianteProducto)}`,
      varianteProducto,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IVarianteProducto>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IVarianteProducto[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getVarianteProductoIdentifier(varianteProducto: Pick<IVarianteProducto, 'id'>): number {
    return varianteProducto.id;
  }

  compareVarianteProducto(o1: Pick<IVarianteProducto, 'id'> | null, o2: Pick<IVarianteProducto, 'id'> | null): boolean {
    return o1 && o2 ? this.getVarianteProductoIdentifier(o1) === this.getVarianteProductoIdentifier(o2) : o1 === o2;
  }

  addVarianteProductoToCollectionIfMissing<Type extends Pick<IVarianteProducto, 'id'>>(
    varianteProductoCollection: Type[],
    ...varianteProductosToCheck: (Type | null | undefined)[]
  ): Type[] {
    const varianteProductos: Type[] = varianteProductosToCheck.filter(isPresent);
    if (varianteProductos.length > 0) {
      const varianteProductoCollectionIdentifiers = varianteProductoCollection.map(varianteProductoItem =>
        this.getVarianteProductoIdentifier(varianteProductoItem),
      );
      const varianteProductosToAdd = varianteProductos.filter(varianteProductoItem => {
        const varianteProductoIdentifier = this.getVarianteProductoIdentifier(varianteProductoItem);
        if (varianteProductoCollectionIdentifiers.includes(varianteProductoIdentifier)) {
          return false;
        }
        varianteProductoCollectionIdentifiers.push(varianteProductoIdentifier);
        return true;
      });
      return [...varianteProductosToAdd, ...varianteProductoCollection];
    }
    return varianteProductoCollection;
  }
}
