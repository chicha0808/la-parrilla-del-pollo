import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ItemComboResolve from './route/item-combo-routing-resolve.service';

const itemComboRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/item-combo.component').then(m => m.ItemComboComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/item-combo-detail.component').then(m => m.ItemComboDetailComponent),
    resolve: {
      itemCombo: ItemComboResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/item-combo-update.component').then(m => m.ItemComboUpdateComponent),
    resolve: {
      itemCombo: ItemComboResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/item-combo-update.component').then(m => m.ItemComboUpdateComponent),
    resolve: {
      itemCombo: ItemComboResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default itemComboRoute;
