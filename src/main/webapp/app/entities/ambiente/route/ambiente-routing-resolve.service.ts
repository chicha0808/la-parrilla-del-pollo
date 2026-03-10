import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAmbiente } from '../ambiente.model';
import { AmbienteService } from '../service/ambiente.service';

const ambienteResolve = (route: ActivatedRouteSnapshot): Observable<null | IAmbiente> => {
  const id = route.params.id;
  if (id) {
    return inject(AmbienteService)
      .find(id)
      .pipe(
        mergeMap((ambiente: HttpResponse<IAmbiente>) => {
          if (ambiente.body) {
            return of(ambiente.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default ambienteResolve;
