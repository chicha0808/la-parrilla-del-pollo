import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IVarianteProducto } from '../variante-producto.model';
import { VarianteProductoService } from '../service/variante-producto.service';

const varianteProductoResolve = (route: ActivatedRouteSnapshot): Observable<null | IVarianteProducto> => {
  const id = route.params.id;
  if (id) {
    return inject(VarianteProductoService)
      .find(id)
      .pipe(
        mergeMap((varianteProducto: HttpResponse<IVarianteProducto>) => {
          if (varianteProducto.body) {
            return of(varianteProducto.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default varianteProductoResolve;
