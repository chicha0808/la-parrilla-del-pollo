import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDireccionDelivery } from '../direccion-delivery.model';
import { DireccionDeliveryService } from '../service/direccion-delivery.service';
import { DireccionDeliveryFormGroup, DireccionDeliveryFormService } from './direccion-delivery-form.service';

@Component({
  selector: 'jhi-direccion-delivery-update',
  templateUrl: './direccion-delivery-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DireccionDeliveryUpdateComponent implements OnInit {
  isSaving = false;
  direccionDelivery: IDireccionDelivery | null = null;

  protected direccionDeliveryService = inject(DireccionDeliveryService);
  protected direccionDeliveryFormService = inject(DireccionDeliveryFormService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DireccionDeliveryFormGroup = this.direccionDeliveryFormService.createDireccionDeliveryFormGroup();

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ direccionDelivery }) => {
      this.direccionDelivery = direccionDelivery;
      if (direccionDelivery) {
        this.updateForm(direccionDelivery);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const direccionDelivery = this.direccionDeliveryFormService.getDireccionDelivery(this.editForm);
    if (direccionDelivery.id !== null) {
      this.subscribeToSaveResponse(this.direccionDeliveryService.update(direccionDelivery));
    } else {
      this.subscribeToSaveResponse(this.direccionDeliveryService.create(direccionDelivery));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDireccionDelivery>>): void {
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

  protected updateForm(direccionDelivery: IDireccionDelivery): void {
    this.direccionDelivery = direccionDelivery;
    this.direccionDeliveryFormService.resetForm(this.editForm, direccionDelivery);
  }
}
