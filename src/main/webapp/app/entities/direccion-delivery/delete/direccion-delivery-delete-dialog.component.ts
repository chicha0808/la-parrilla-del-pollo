import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IDireccionDelivery } from '../direccion-delivery.model';
import { DireccionDeliveryService } from '../service/direccion-delivery.service';

@Component({
  templateUrl: './direccion-delivery-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class DireccionDeliveryDeleteDialogComponent {
  direccionDelivery?: IDireccionDelivery;

  protected direccionDeliveryService = inject(DireccionDeliveryService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.direccionDeliveryService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
