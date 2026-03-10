import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IInsumo } from '../insumo.model';
import { InsumoService } from '../service/insumo.service';

@Component({
  templateUrl: './insumo-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class InsumoDeleteDialogComponent {
  insumo?: IInsumo;

  protected insumoService = inject(InsumoService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.insumoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
