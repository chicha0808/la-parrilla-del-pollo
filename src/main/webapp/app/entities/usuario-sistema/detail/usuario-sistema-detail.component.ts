import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IUsuarioSistema } from '../usuario-sistema.model';

@Component({
  selector: 'jhi-usuario-sistema-detail',
  templateUrl: './usuario-sistema-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class UsuarioSistemaDetailComponent {
  usuarioSistema = input<IUsuarioSistema | null>(null);

  previousState(): void {
    window.history.back();
  }
}
