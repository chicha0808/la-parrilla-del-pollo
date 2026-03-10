import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AmbienteResolve from './route/ambiente-routing-resolve.service';

const ambienteRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/ambiente.component').then(m => m.AmbienteComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/ambiente-detail.component').then(m => m.AmbienteDetailComponent),
    resolve: {
      ambiente: AmbienteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/ambiente-update.component').then(m => m.AmbienteUpdateComponent),
    resolve: {
      ambiente: AmbienteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/ambiente-update.component').then(m => m.AmbienteUpdateComponent),
    resolve: {
      ambiente: AmbienteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default ambienteRoute;
