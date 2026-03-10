import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IAmbiente } from '../ambiente.model';

@Component({
  selector: 'jhi-ambiente-detail',
  templateUrl: './ambiente-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class AmbienteDetailComponent {
  ambiente = input<IAmbiente | null>(null);

  previousState(): void {
    window.history.back();
  }
}
