import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IInsumo } from '../insumo.model';
import { InsumoService } from '../service/insumo.service';
import { InsumoFormGroup, InsumoFormService } from './insumo-form.service';

@Component({
  selector: 'jhi-insumo-update',
  templateUrl: './insumo-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class InsumoUpdateComponent implements OnInit {
  isSaving = false;
  insumo: IInsumo | null = null;

  protected insumoService = inject(InsumoService);
  protected insumoFormService = inject(InsumoFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: InsumoFormGroup = this.insumoFormService.createInsumoFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ insumo }) => {
      this.insumo = insumo;
      if (insumo) {
        this.updateForm(insumo);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const insumo = this.insumoFormService.getInsumo(this.editForm);
    if (insumo.id !== null) {
      this.subscribeToSaveResponse(this.insumoService.update(insumo));
    } else {
      this.subscribeToSaveResponse(this.insumoService.create(insumo));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IInsumo>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(insumo: IInsumo): void {
    this.insumo = insumo;
    this.insumoFormService.resetForm(this.editForm, insumo);
  }
}
