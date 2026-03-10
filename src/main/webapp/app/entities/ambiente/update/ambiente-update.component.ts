import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IAmbiente } from '../ambiente.model';
import { AmbienteService } from '../service/ambiente.service';
import { AmbienteFormGroup, AmbienteFormService } from './ambiente-form.service';

@Component({
  selector: 'jhi-ambiente-update',
  templateUrl: './ambiente-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class AmbienteUpdateComponent implements OnInit {
  isSaving = false;
  ambiente: IAmbiente | null = null;

  protected ambienteService = inject(AmbienteService);
  protected ambienteFormService = inject(AmbienteFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: AmbienteFormGroup = this.ambienteFormService.createAmbienteFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ ambiente }) => {
      this.ambiente = ambiente;
      if (ambiente) {
        this.updateForm(ambiente);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const ambiente = this.ambienteFormService.getAmbiente(this.editForm);
    if (ambiente.id !== null) {
      this.subscribeToSaveResponse(this.ambienteService.update(ambiente));
    } else {
      this.subscribeToSaveResponse(this.ambienteService.create(ambiente));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IAmbiente>>): void {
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

  protected updateForm(ambiente: IAmbiente): void {
    this.ambiente = ambiente;
    this.ambienteFormService.resetForm(this.editForm, ambiente);
  }
}
