import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import UsuarioSistemaResolve from './route/usuario-sistema-routing-resolve.service';

const usuarioSistemaRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/usuario-sistema.component').then(m => m.UsuarioSistemaComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/usuario-sistema-detail.component').then(m => m.UsuarioSistemaDetailComponent),
    resolve: {
      usuarioSistema: UsuarioSistemaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/usuario-sistema-update.component').then(m => m.UsuarioSistemaUpdateComponent),
    resolve: {
      usuarioSistema: UsuarioSistemaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/usuario-sistema-update.component').then(m => m.UsuarioSistemaUpdateComponent),
    resolve: {
      usuarioSistema: UsuarioSistemaResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default usuarioSistemaRoute;
