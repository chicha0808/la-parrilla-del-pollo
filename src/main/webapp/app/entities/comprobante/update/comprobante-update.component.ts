import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IPedido } from 'app/entities/pedido/pedido.model';
import { PedidoService } from 'app/entities/pedido/service/pedido.service';
import { TipoComprobante } from 'app/entities/enumerations/tipo-comprobante.model';
import { EstadoSunat } from 'app/entities/enumerations/estado-sunat.model';
import { ComprobanteService } from '../service/comprobante.service';
import { IComprobante } from '../comprobante.model';
import { ComprobanteFormGroup, ComprobanteFormService } from './comprobante-form.service';

@Component({
  selector: 'jhi-comprobante-update',
  templateUrl: './comprobante-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class ComprobanteUpdateComponent implements OnInit {
  isSaving = false;
  comprobante: IComprobante | null = null;
  tipoComprobanteValues = Object.keys(TipoComprobante);
  estadoSunatValues = Object.keys(EstadoSunat);

  pedidosCollection: IPedido[] = [];

  protected comprobanteService = inject(ComprobanteService);
  protected comprobanteFormService = inject(ComprobanteFormService);
  protected pedidoService = inject(PedidoService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: ComprobanteFormGroup = this.comprobanteFormService.createComprobanteFormGroup();

  comparePedido = (o1: IPedido | null, o2: IPedido | null): boolean => this.pedidoService.comparePedido(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ comprobante }) => {
      this.comprobante = comprobante;
      if (comprobante) {
        this.updateForm(comprobante);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const comprobante = this.comprobanteFormService.getComprobante(this.editForm);
    if (comprobante.id !== null) {
      this.subscribeToSaveResponse(this.comprobanteService.update(comprobante));
    } else {
      this.subscribeToSaveResponse(this.comprobanteService.create(comprobante));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IComprobante>>): void {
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

  protected updateForm(comprobante: IComprobante): void {
    this.comprobante = comprobante;
    this.comprobanteFormService.resetForm(this.editForm, comprobante);

    this.pedidosCollection = this.pedidoService.addPedidoToCollectionIfMissing<IPedido>(this.pedidosCollection, comprobante.pedido);
  }

  protected loadRelationshipsOptions(): void {
    this.pedidoService
      .query({ 'comprobanteId.specified': 'false' })
      .pipe(map((res: HttpResponse<IPedido[]>) => res.body ?? []))
      .pipe(map((pedidos: IPedido[]) => this.pedidoService.addPedidoToCollectionIfMissing<IPedido>(pedidos, this.comprobante?.pedido)))
      .subscribe((pedidos: IPedido[]) => (this.pedidosCollection = pedidos));
  }
}
