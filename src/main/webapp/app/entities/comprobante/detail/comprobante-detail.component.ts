import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { IComprobante } from '../comprobante.model';

@Component({
  selector: 'jhi-comprobante-detail',
  templateUrl: './comprobante-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class ComprobanteDetailComponent {
  comprobante = input<IComprobante | null>(null);

  previousState(): void {
    window.history.back();
  }
}
