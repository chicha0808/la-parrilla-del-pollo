import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IItemCombo } from '../item-combo.model';
import { ItemComboService } from '../service/item-combo.service';

const itemComboResolve = (route: ActivatedRouteSnapshot): Observable<null | IItemCombo> => {
  const id = route.params.id;
  if (id) {
    return inject(ItemComboService)
      .find(id)
      .pipe(
        mergeMap((itemCombo: HttpResponse<IItemCombo>) => {
          if (itemCombo.body) {
            return of(itemCombo.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default itemComboResolve;
