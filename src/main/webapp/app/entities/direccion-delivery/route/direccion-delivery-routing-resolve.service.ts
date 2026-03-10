import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IDireccionDelivery } from '../direccion-delivery.model';
import { DireccionDeliveryService } from '../service/direccion-delivery.service';

const direccionDeliveryResolve = (route: ActivatedRouteSnapshot): Observable<null | IDireccionDelivery> => {
  const id = route.params.id;
  if (id) {
    return inject(DireccionDeliveryService)
      .find(id)
      .pipe(
        mergeMap((direccionDelivery: HttpResponse<IDireccionDelivery>) => {
          if (direccionDelivery.body) {
            return of(direccionDelivery.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default direccionDeliveryResolve;
