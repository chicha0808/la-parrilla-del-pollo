import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import InsumoResolve from './route/insumo-routing-resolve.service';

const insumoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/insumo.component').then(m => m.InsumoComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/insumo-detail.component').then(m => m.InsumoDetailComponent),
    resolve: {
      insumo: InsumoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/insumo-update.component').then(m => m.InsumoUpdateComponent),
    resolve: {
      insumo: InsumoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/insumo-update.component').then(m => m.InsumoUpdateComponent),
    resolve: {
      insumo: InsumoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default insumoRoute;
