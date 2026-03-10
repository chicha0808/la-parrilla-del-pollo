import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IUsuarioSistema } from '../usuario-sistema.model';
import { UsuarioSistemaService } from '../service/usuario-sistema.service';

const usuarioSistemaResolve = (route: ActivatedRouteSnapshot): Observable<null | IUsuarioSistema> => {
  const id = route.params.id;
  if (id) {
    return inject(UsuarioSistemaService)
      .find(id)
      .pipe(
        mergeMap((usuarioSistema: HttpResponse<IUsuarioSistema>) => {
          if (usuarioSistema.body) {
            return of(usuarioSistema.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default usuarioSistemaResolve;
