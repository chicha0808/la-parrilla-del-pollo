import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IInsumo } from '../insumo.model';
import { InsumoService } from '../service/insumo.service';

const insumoResolve = (route: ActivatedRouteSnapshot): Observable<null | IInsumo> => {
  const id = route.params.id;
  if (id) {
    return inject(InsumoService)
      .find(id)
      .pipe(
        mergeMap((insumo: HttpResponse<IInsumo>) => {
          if (insumo.body) {
            return of(insumo.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default insumoResolve;
