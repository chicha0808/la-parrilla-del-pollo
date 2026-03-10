import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import TurnoCajaResolve from './route/turno-caja-routing-resolve.service';

const turnoCajaRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/turno-caja.component').then(m => m.TurnoCajaComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/turno-caja-detail.component').then(m => m.TurnoCajaDetailComponent),
    resolve: {
      turnoCaja: TurnoCajaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/turno-caja-update.component').then(m => m.TurnoCajaUpdateComponent),
    resolve: {
      turnoCaja: TurnoCajaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/turno-caja-update.component').then(m => m.TurnoCajaUpdateComponent),
    resolve: {
      turnoCaja: TurnoCajaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default turnoCajaRoute;
