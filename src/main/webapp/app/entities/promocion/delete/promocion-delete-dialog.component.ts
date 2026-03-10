import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IPromocion } from '../promocion.model';
import { PromocionService } from '../service/promocion.service';

@Component({
  templateUrl: './promocion-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class PromocionDeleteDialogComponent {
  promocion?: IPromocion;

  protected promocionService = inject(PromocionService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.promocionService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
