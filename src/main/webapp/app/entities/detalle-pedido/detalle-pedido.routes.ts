import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import DetallePedidoResolve from './route/detalle-pedido-routing-resolve.service';

const detallePedidoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/detalle-pedido.component').then(m => m.DetallePedidoComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/detalle-pedido-detail.component').then(m => m.DetallePedidoDetailComponent),
    resolve: {
      detallePedido: DetallePedidoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/detalle-pedido-update.component').then(m => m.DetallePedidoUpdateComponent),
    resolve: {
      detallePedido: DetallePedidoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/detalle-pedido-update.component').then(m => m.DetallePedidoUpdateComponent),
    resolve: {
      detallePedido: DetallePedidoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default detallePedidoRoute;
