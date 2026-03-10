import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IVarianteProducto } from '../variante-producto.model';

@Component({
  selector: 'jhi-variante-producto-detail',
  templateUrl: './variante-producto-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class VarianteProductoDetailComponent {
  varianteProducto = input<IVarianteProducto | null>(null);

  previousState(): void {
    window.history.back();
  }
}
