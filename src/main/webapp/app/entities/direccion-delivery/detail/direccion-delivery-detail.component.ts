import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IDireccionDelivery } from '../direccion-delivery.model';

@Component({
  selector: 'jhi-direccion-delivery-detail',
  templateUrl: './direccion-delivery-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class DireccionDeliveryDetailComponent {
  direccionDelivery = input<IDireccionDelivery | null>(null);

  previousState(): void {
    window.history.back();
  }
}
