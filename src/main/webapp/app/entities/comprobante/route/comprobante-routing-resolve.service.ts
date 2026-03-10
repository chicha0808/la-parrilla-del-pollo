import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IComprobante } from '../comprobante.model';
import { ComprobanteService } from '../service/comprobante.service';

const comprobanteResolve = (route: ActivatedRouteSnapshot): Observable<null | IComprobante> => {
  const id = route.params.id;
  if (id) {
    return inject(ComprobanteService)
      .find(id)
      .pipe(
        mergeMap((comprobante: HttpResponse<IComprobante>) => {
          if (comprobante.body) {
            return of(comprobante.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default comprobanteResolve;
