import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IProducto } from 'app/entities/producto/producto.model';
import { ProductoService } from 'app/entities/producto/service/producto.service';
import { IItemCombo } from '../item-combo.model';
import { ItemComboService } from '../service/item-combo.service';
import { ItemComboFormGroup, ItemComboFormService } from './item-combo-form.service';

@Component({
  selector: 'jhi-item-combo-update',
  templateUrl: './item-combo-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ItemComboUpdateComponent implements OnInit {
  isSaving = false;
  itemCombo: IItemCombo | null = null;

  productosSharedCollection: IProducto[] = [];

  protected itemComboService = inject(ItemComboService);
  protected itemComboFormService = inject(ItemComboFormService);
  protected productoService = inject(ProductoService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ItemComboFormGroup = this.itemComboFormService.createItemComboFormGroup();

  compareProducto = (o1: IProducto | null, o2: IProducto | null): boolean => this.productoService.compareProducto(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ itemCombo }) => {
      this.itemCombo = itemCombo;
      if (itemCombo) {
        this.updateForm(itemCombo);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const itemCombo = this.itemComboFormService.getItemCombo(this.editForm);
    if (itemCombo.id !== null) {
      this.subscribeToSaveResponse(this.itemComboService.update(itemCombo));
    } else {
      this.subscribeToSaveResponse(this.itemComboService.create(itemCombo));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IItemCombo>>): void {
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

  protected updateForm(itemCombo: IItemCombo): void {
    this.itemCombo = itemCombo;
    this.itemComboFormService.resetForm(this.editForm, itemCombo);

    this.productosSharedCollection = this.productoService.addProductoToCollectionIfMissing<IProducto>(
      this.productosSharedCollection,
      itemCombo.productoHijo,
      itemCombo.productoPadre,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.productoService
      .query()
      .pipe(map((res: HttpResponse<IProducto[]>) => res.body ?? []))
      .pipe(
        map((productos: IProducto[]) =>
          this.productoService.addProductoToCollectionIfMissing<IProducto>(
            productos,
            this.itemCombo?.productoHijo,
            this.itemCombo?.productoPadre,
          ),
        ),
      )
      .subscribe((productos: IProducto[]) => (this.productosSharedCollection = productos));
  }
}
