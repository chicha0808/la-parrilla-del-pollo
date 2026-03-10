import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import SharedModule from 'app/shared/shared.module';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';
import { IUsuarioSistema } from '../usuario-sistema.model';
import { UsuarioSistemaService } from '../service/usuario-sistema.service';

@Component({
  templateUrl: './usuario-sistema-delete-dialog.component.html',
  imports: [SharedModule, FormsModule],
})
export class UsuarioSistemaDeleteDialogComponent {
  usuarioSistema?: IUsuarioSistema;

  protected usuarioSistemaService = inject(UsuarioSistemaService);
  protected activeModal = inject(NgbActiveModal);

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.usuarioSistemaService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
