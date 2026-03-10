import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IDetallePedido } from '../detalle-pedido.model';

@Component({
  selector: 'jhi-detalle-pedido-detail',
  templateUrl: './detalle-pedido-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class DetallePedidoDetailComponent {
  detallePedido = input<IDetallePedido | null>(null);

  previousState(): void {
    window.history.back();
  }
}
