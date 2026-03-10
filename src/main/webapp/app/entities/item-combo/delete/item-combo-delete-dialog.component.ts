import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IItemCombo } from '../item-combo.model';
import { ItemComboService } from '../service/item-combo.service';

@Component({
  templateUrl: './item-combo-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class ItemComboDeleteDialogComponent {
  itemCombo?: IItemCombo;

  protected itemComboService = inject(ItemComboService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.itemComboService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
