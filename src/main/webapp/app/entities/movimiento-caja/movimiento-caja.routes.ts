import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import MovimientoCajaResolve from './route/movimiento-caja-routing-resolve.service';

const movimientoCajaRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/movimiento-caja.component').then(m => m.MovimientoCajaComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/movimiento-caja-detail.component').then(m => m.MovimientoCajaDetailComponent),
    resolve: {
      movimientoCaja: MovimientoCajaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/movimiento-caja-update.component').then(m => m.MovimientoCajaUpdateComponent),
    resolve: {
      movimientoCaja: MovimientoCajaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/movimiento-caja-update.component').then(m => m.MovimientoCajaUpdateComponent),
    resolve: {
      movimientoCaja: MovimientoCajaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default movimientoCajaRoute;
