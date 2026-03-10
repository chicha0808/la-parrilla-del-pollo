import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IVarianteProducto } from '../variante-producto.model';
import { VarianteProductoService } from '../service/variante-producto.service';

@Component({
  templateUrl: './variante-producto-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class VarianteProductoDeleteDialogComponent {
  varianteProducto?: IVarianteProducto;

  protected varianteProductoService = inject(VarianteProductoService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.varianteProductoService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
