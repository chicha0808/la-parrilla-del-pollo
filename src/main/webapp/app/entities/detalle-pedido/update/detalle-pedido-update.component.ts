import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IProducto } from 'app/entities/producto/producto.model';
import { ProductoService } from 'app/entities/producto/service/producto.service';
import { IVarianteProducto } from 'app/entities/variante-producto/variante-producto.model';
import { VarianteProductoService } from 'app/entities/variante-producto/service/variante-producto.service';
import { IPedido } from 'app/entities/pedido/pedido.model';
import { PedidoService } from 'app/entities/pedido/service/pedido.service';
import { DetallePedidoService } from '../service/detalle-pedido.service';
import { IDetallePedido } from '../detalle-pedido.model';
import { DetallePedidoFormGroup, DetallePedidoFormService } from './detalle-pedido-form.service';

@Component({
  selector: 'jhi-detalle-pedido-update',
  templateUrl: './detalle-pedido-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class DetallePedidoUpdateComponent implements OnInit {
  isSaving = false;
  detallePedido: IDetallePedido | null = null;

  productosSharedCollection: IProducto[] = [];
  varianteProductosSharedCollection: IVarianteProducto[] = [];
  pedidosSharedCollection: IPedido[] = [];

  protected detallePedidoService = inject(DetallePedidoService);
  protected detallePedidoFormService = inject(DetallePedidoFormService);
  protected productoService = inject(ProductoService);
  protected varianteProductoService = inject(VarianteProductoService);
  protected pedidoService = inject(PedidoService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: DetallePedidoFormGroup = this.detallePedidoFormService.createDetallePedidoFormGroup();

  compareProducto = (o1: IProducto | null, o2: IProducto | null): boolean => this.productoService.compareProducto(o1, o2);

  compareVarianteProducto = (o1: IVarianteProducto | null, o2: IVarianteProducto | null): boolean =>
    this.varianteProductoService.compareVarianteProducto(o1, o2);

  comparePedido = (o1: IPedido | null, o2: IPedido | null): boolean => this.pedidoService.comparePedido(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ detallePedido }) => {
      this.detallePedido = detallePedido;
      if (detallePedido) {
        this.updateForm(detallePedido);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const detallePedido = this.detallePedidoFormService.getDetallePedido(this.editForm);
    if (detallePedido.id !== null) {
      this.subscribeToSaveResponse(this.detallePedidoService.update(detallePedido));
    } else {
      this.subscribeToSaveResponse(this.detallePedidoService.create(detallePedido));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IDetallePedido>>): void {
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

  protected updateForm(detallePedido: IDetallePedido): void {
    this.detallePedido = detallePedido;
    this.detallePedidoFormService.resetForm(this.editForm, detallePedido);

    this.productosSharedCollection = this.productoService.addProductoToCollectionIfMissing<IProducto>(
      this.productosSharedCollection,
      detallePedido.producto,
    );
    this.varianteProductosSharedCollection = this.varianteProductoService.addVarianteProductoToCollectionIfMissing<IVarianteProducto>(
      this.varianteProductosSharedCollection,
      detallePedido.variante,
    );
    this.pedidosSharedCollection = this.pedidoService.addPedidoToCollectionIfMissing<IPedido>(
      this.pedidosSharedCollection,
      detallePedido.pedido,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.productoService
      .query()
      .pipe(map((res: HttpResponse<IProducto[]>) => res.body ?? []))
      .pipe(
        map((productos: IProducto[]) =>
          this.productoService.addProductoToCollectionIfMissing<IProducto>(productos, this.detallePedido?.producto),
        ),
      )
      .subscribe((productos: IProducto[]) => (this.productosSharedCollection = productos));

    this.varianteProductoService
      .query()
      .pipe(map((res: HttpResponse<IVarianteProducto[]>) => res.body ?? []))
      .pipe(
        map((varianteProductos: IVarianteProducto[]) =>
          this.varianteProductoService.addVarianteProductoToCollectionIfMissing<IVarianteProducto>(
            varianteProductos,
            this.detallePedido?.variante,
          ),
        ),
      )
      .subscribe((varianteProductos: IVarianteProducto[]) => (this.varianteProductosSharedCollection = varianteProductos));

    this.pedidoService
      .query()
      .pipe(map((res: HttpResponse<IPedido[]>) => res.body ?? []))
      .pipe(map((pedidos: IPedido[]) => this.pedidoService.addPedidoToCollectionIfMissing<IPedido>(pedidos, this.detallePedido?.pedido)))
      .subscribe((pedidos: IPedido[]) => (this.pedidosSharedCollection = pedidos));
  }
}
