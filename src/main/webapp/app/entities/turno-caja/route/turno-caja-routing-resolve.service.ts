import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ITurnoCaja } from '../turno-caja.model';
import { TurnoCajaService } from '../service/turno-caja.service';

const turnoCajaResolve = (route: ActivatedRouteSnapshot): Observable<null | ITurnoCaja> => {
  const id = route.params.id;
  if (id) {
    return inject(TurnoCajaService)
      .find(id)
      .pipe(
        mergeMap((turnoCaja: HttpResponse<ITurnoCaja>) => {
          if (turnoCaja.body) {
            return of(turnoCaja.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default turnoCajaResolve;
