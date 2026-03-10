import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IItemCombo } from '../item-combo.model';

@Component({
  selector: 'jhi-item-combo-detail',
  templateUrl: './item-combo-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ItemComboDetailComponent {
  itemCombo = input<IItemCombo | null>(null);

  previousState(): void {
    window.history.back();
  }
}
