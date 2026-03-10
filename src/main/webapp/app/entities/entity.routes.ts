import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'ejemplo07App.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'empleado',
    data: { pageTitle: 'ejemplo07App.empleado.home.title' },
    loadChildren: () => import('./empleado/empleado.routes'),
  },
  {
    path: 'usuario-sistema',
    data: { pageTitle: 'ejemplo07App.usuarioSistema.home.title' },
    loadChildren: () => import('./usuario-sistema/usuario-sistema.routes'),
  },
  {
    path: 'cliente',
    data: { pageTitle: 'ejemplo07App.cliente.home.title' },
    loadChildren: () => import('./cliente/cliente.routes'),
  },
  {
    path: 'categoria',
    data: { pageTitle: 'ejemplo07App.categoria.home.title' },
    loadChildren: () => import('./categoria/categoria.routes'),
  },
  {
    path: 'producto',
    data: { pageTitle: 'ejemplo07App.producto.home.title' },
    loadChildren: () => import('./producto/producto.routes'),
  },
  {
    path: 'item-combo',
    data: { pageTitle: 'ejemplo07App.itemCombo.home.title' },
    loadChildren: () => import('./item-combo/item-combo.routes'),
  },
  {
    path: 'variante-producto',
    data: { pageTitle: 'ejemplo07App.varianteProducto.home.title' },
    loadChildren: () => import('./variante-producto/variante-producto.routes'),
  },
  {
    path: 'insumo',
    data: { pageTitle: 'ejemplo07App.insumo.home.title' },
    loadChildren: () => import('./insumo/insumo.routes'),
  },
  {
    path: 'ambiente',
    data: { pageTitle: 'ejemplo07App.ambiente.home.title' },
    loadChildren: () => import('./ambiente/ambiente.routes'),
  },
  {
    path: 'mesa',
    data: { pageTitle: 'ejemplo07App.mesa.home.title' },
    loadChildren: () => import('./mesa/mesa.routes'),
  },
  {
    path: 'promocion',
    data: { pageTitle: 'ejemplo07App.promocion.home.title' },
    loadChildren: () => import('./promocion/promocion.routes'),
  },
  {
    path: 'pedido',
    data: { pageTitle: 'ejemplo07App.pedido.home.title' },
    loadChildren: () => import('./pedido/pedido.routes'),
  },
  {
    path: 'detalle-pedido',
    data: { pageTitle: 'ejemplo07App.detallePedido.home.title' },
    loadChildren: () => import('./detalle-pedido/detalle-pedido.routes'),
  },
  {
    path: 'direccion-delivery',
    data: { pageTitle: 'ejemplo07App.direccionDelivery.home.title' },
    loadChildren: () => import('./direccion-delivery/direccion-delivery.routes'),
  },
  {
    path: 'turno-caja',
    data: { pageTitle: 'ejemplo07App.turnoCaja.home.title' },
    loadChildren: () => import('./turno-caja/turno-caja.routes'),
  },
  {
    path: 'movimiento-caja',
    data: { pageTitle: 'ejemplo07App.movimientoCaja.home.title' },
    loadChildren: () => import('./movimiento-caja/movimiento-caja.routes'),
  },
  {
    path: 'pago',
    data: { pageTitle: 'ejemplo07App.pago.home.title' },
    loadChildren: () => import('./pago/pago.routes'),
  },
  {
    path: 'comprobante',
    data: { pageTitle: 'ejemplo07App.comprobante.home.title' },
    loadChildren: () => import('./comprobante/comprobante.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
