import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IInsumo } from '../insumo.model';

@Component({
  selector: 'jhi-insumo-detail',
  templateUrl: './insumo-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class InsumoDetailComponent {
  insumo = input<IInsumo | null>(null);

  previousState(): void {
    window.history.back();
  }
}
