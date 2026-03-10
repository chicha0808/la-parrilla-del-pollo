import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IMovimientoCaja } from '../movimiento-caja.model';
import { MovimientoCajaService } from '../service/movimiento-caja.service';

const movimientoCajaResolve = (route: ActivatedRouteSnapshot): Observable<null | IMovimientoCaja> => {
  const id = route.params.id;
  if (id) {
    return inject(MovimientoCajaService)
      .find(id)
      .pipe(
        mergeMap((movimientoCaja: HttpResponse<IMovimientoCaja>) => {
          if (movimientoCaja.body) {
            return of(movimientoCaja.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default movimientoCajaResolve;
