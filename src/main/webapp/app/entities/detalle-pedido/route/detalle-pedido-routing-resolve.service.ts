import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IDetallePedido } from '../detalle-pedido.model';
import { DetallePedidoService } from '../service/detalle-pedido.service';

const detallePedidoResolve = (route: ActivatedRouteSnapshot): Observable<null | IDetallePedido> => {
  const id = route.params.id;
  if (id) {
    return inject(DetallePedidoService)
      .find(id)
      .pipe(
        mergeMap((detallePedido: HttpResponse<IDetallePedido>) => {
          if (detallePedido.body) {
            return of(detallePedido.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default detallePedidoResolve;
