import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import VarianteProductoResolve from './route/variante-producto-routing-resolve.service';

const varianteProductoRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/variante-producto.component').then(m => m.VarianteProductoComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/variante-producto-detail.component').then(m => m.VarianteProductoDetailComponent),
    resolve: {
      varianteProducto: VarianteProductoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/variante-producto-update.component').then(m => m.VarianteProductoUpdateComponent),
    resolve: {
      varianteProducto: VarianteProductoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/variante-producto-update.component').then(m => m.VarianteProductoUpdateComponent),
    resolve: {
      varianteProducto: VarianteProductoResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default varianteProductoRoute;
