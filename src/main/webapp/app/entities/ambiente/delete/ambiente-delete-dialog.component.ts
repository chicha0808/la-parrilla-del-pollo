import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IAmbiente } from '../ambiente.model';
import { AmbienteService } from '../service/ambiente.service';

@Component({
  templateUrl: './ambiente-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class AmbienteDeleteDialogComponent {
  ambiente?: IAmbiente;

  protected ambienteService = inject(AmbienteService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.ambienteService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
