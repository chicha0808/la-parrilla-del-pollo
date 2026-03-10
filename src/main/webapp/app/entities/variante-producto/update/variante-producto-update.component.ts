import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IProducto } from 'app/entities/producto/producto.model';
import { ProductoService } from 'app/entities/producto/service/producto.service';
import { IVarianteProducto } from '../variante-producto.model';
import { VarianteProductoService } from '../service/variante-producto.service';
import { VarianteProductoFormGroup, VarianteProductoFormService } from './variante-producto-form.service';

@Component({
  selector: 'jhi-variante-producto-update',
  templateUrl: './variante-producto-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class VarianteProductoUpdateComponent implements OnInit {
  isSaving = false;
  varianteProducto: IVarianteProducto | null = null;

  productosSharedCollection: IProducto[] = [];

  protected varianteProductoService = inject(VarianteProductoService);
  protected varianteProductoFormService = inject(VarianteProductoFormService);
  protected productoService = inject(ProductoService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: VarianteProductoFormGroup = this.varianteProductoFormService.createVarianteProductoFormGroup();

  compareProducto = (o1: IProducto | null, o2: IProducto | null): boolean => this.productoService.compareProducto(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ varianteProducto }) => {
      this.varianteProducto = varianteProducto;
      if (varianteProducto) {
        this.updateForm(varianteProducto);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const varianteProducto = this.varianteProductoFormService.getVarianteProducto(this.editForm);
    if (varianteProducto.id !== null) {
      this.subscribeToSaveResponse(this.varianteProductoService.update(varianteProducto));
    } else {
      this.subscribeToSaveResponse(this.varianteProductoService.create(varianteProducto));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IVarianteProducto>>): void {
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

  protected updateForm(varianteProducto: IVarianteProducto): void {
    this.varianteProducto = varianteProducto;
    this.varianteProductoFormService.resetForm(this.editForm, varianteProducto);

    this.productosSharedCollection = this.productoService.addProductoToCollectionIfMissing<IProducto>(
      this.productosSharedCollection,
      varianteProducto.producto,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.productoService
      .query()
      .pipe(map((res: HttpResponse<IProducto[]>) => res.body ?? []))
      .pipe(
        map((productos: IProducto[]) =>
          this.productoService.addProductoToCollectionIfMissing<IProducto>(productos, this.varianteProducto?.producto),
        ),
      )
      .subscribe((productos: IProducto[]) => (this.productosSharedCollection = productos));
  }
}
