import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { FormatMediumDatetimePipe } from 'app/shared/date';
import { ITurnoCaja } from '../turno-caja.model';

@Component({
  selector: 'jhi-turno-caja-detail',
  templateUrl: './turno-caja-detail.component.html',
  imports: [SharedModule, RouterModule, FormatMediumDatetimePipe],
})
export class TurnoCajaDetailComponent {
  turnoCaja = input<ITurnoCaja | null>(null);

  previousState(): void {
    window.history.back();
  }
}
