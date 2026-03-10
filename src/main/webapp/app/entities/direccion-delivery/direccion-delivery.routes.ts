import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import DireccionDeliveryResolve from './route/direccion-delivery-routing-resolve.service';

const direccionDeliveryRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/direccion-delivery.component').then(m => m.DireccionDeliveryComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/direccion-delivery-detail.component').then(m => m.DireccionDeliveryDetailComponent),
    resolve: {
      direccionDelivery: DireccionDeliveryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/direccion-delivery-update.component').then(m => m.DireccionDeliveryUpdateComponent),
    resolve: {
      direccionDelivery: DireccionDeliveryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/direccion-delivery-update.component').then(m => m.DireccionDeliveryUpdateComponent),
    resolve: {
      direccionDelivery: DireccionDeliveryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default direccionDeliveryRoute;
