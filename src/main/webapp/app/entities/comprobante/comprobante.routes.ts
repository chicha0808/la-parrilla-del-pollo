import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ComprobanteResolve from './route/comprobante-routing-resolve.service';

const comprobanteRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/comprobante.component').then(m => m.ComprobanteComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/comprobante-detail.component').then(m => m.ComprobanteDetailComponent),
    resolve: {
      comprobante: ComprobanteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/comprobante-update.component').then(m => m.ComprobanteUpdateComponent),
    resolve: {
      comprobante: ComprobanteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/comprobante-update.component').then(m => m.ComprobanteUpdateComponent),
    resolve: {
      comprobante: ComprobanteResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default comprobanteRoute;
