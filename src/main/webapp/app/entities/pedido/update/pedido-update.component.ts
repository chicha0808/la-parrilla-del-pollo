import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IDireccionDelivery } from 'app/entities/direccion-delivery/direccion-delivery.model';
import { DireccionDeliveryService } from 'app/entities/direccion-delivery/service/direccion-delivery.service';
import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { UsuarioSistemaService } from 'app/entities/usuario-sistema/service/usuario-sistema.service';
import { IMesa } from 'app/entities/mesa/mesa.model';
import { MesaService } from 'app/entities/mesa/service/mesa.service';
import { ICliente } from 'app/entities/cliente/cliente.model';
import { ClienteService } from 'app/entities/cliente/service/cliente.service';
import { ITurnoCaja } from 'app/entities/turno-caja/turno-caja.model';
import { TurnoCajaService } from 'app/entities/turno-caja/service/turno-caja.service';
import { IPromocion } from 'app/entities/promocion/promocion.model';
import { PromocionService } from 'app/entities/promocion/service/promocion.service';
import { TipoPedido } from 'app/entities/enumerations/tipo-pedido.model';
import { EstadoPedido } from 'app/entities/enumerations/estado-pedido.model';
import { PedidoService } from '../service/pedido.service';
import { IPedido } from '../pedido.model';
import { PedidoFormGroup, PedidoFormService } from './pedido-form.service';

@Component({
  selector: 'jhi-pedido-update',
  templateUrl: './pedido-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class PedidoUpdateComponent implements OnInit {
  isSaving = false;
  pedido: IPedido | null = null;
  tipoPedidoValues = Object.keys(TipoPedido);
  estadoPedidoValues = Object.keys(EstadoPedido);

  direccionDeliveriesCollection: IDireccionDelivery[] = [];
  usuarioSistemasSharedCollection: IUsuarioSistema[] = [];
  mesasSharedCollection: IMesa[] = [];
  clientesSharedCollection: ICliente[] = [];
  turnoCajasSharedCollection: ITurnoCaja[] = [];
  promocionsSharedCollection: IPromocion[] = [];

  protected pedidoService = inject(PedidoService);
  protected pedidoFormService = inject(PedidoFormService);
  protected direccionDeliveryService = inject(DireccionDeliveryService);
  protected usuarioSistemaService = inject(UsuarioSistemaService);
  protected mesaService = inject(MesaService);
  protected clienteService = inject(ClienteService);
  protected turnoCajaService = inject(TurnoCajaService);
  protected promocionService = inject(PromocionService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: PedidoFormGroup = this.pedidoFormService.createPedidoFormGroup();

  compareDireccionDelivery = (o1: IDireccionDelivery | null, o2: IDireccionDelivery | null): boolean =>
    this.direccionDeliveryService.compareDireccionDelivery(o1, o2);

  compareUsuarioSistema = (o1: IUsuarioSistema | null, o2: IUsuarioSistema | null): boolean =>
    this.usuarioSistemaService.compareUsuarioSistema(o1, o2);

  compareMesa = (o1: IMesa | null, o2: IMesa | null): boolean => this.mesaService.compareMesa(o1, o2);

  compareCliente = (o1: ICliente | null, o2: ICliente | null): boolean => this.clienteService.compareCliente(o1, o2);

  compareTurnoCaja = (o1: ITurnoCaja | null, o2: ITurnoCaja | null): boolean => this.turnoCajaService.compareTurnoCaja(o1, o2);

  comparePromocion = (o1: IPromocion | null, o2: IPromocion | null): boolean => this.promocionService.comparePromocion(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ pedido }) => {
      this.pedido = pedido;
      if (pedido) {
        this.updateForm(pedido);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const pedido = this.pedidoFormService.getPedido(this.editForm);
    if (pedido.id !== null) {
      this.subscribeToSaveResponse(this.pedidoService.update(pedido));
    } else {
      this.subscribeToSaveResponse(this.pedidoService.create(pedido));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IPedido>>): void {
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

  protected updateForm(pedido: IPedido): void {
    this.pedido = pedido;
    this.pedidoFormService.resetForm(this.editForm, pedido);

    this.direccionDeliveriesCollection = this.direccionDeliveryService.addDireccionDeliveryToCollectionIfMissing<IDireccionDelivery>(
      this.direccionDeliveriesCollection,
      pedido.direccionDelivery,
    );
    this.usuarioSistemasSharedCollection = this.usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing<IUsuarioSistema>(
      this.usuarioSistemasSharedCollection,
      pedido.cajero,
    );
    this.mesasSharedCollection = this.mesaService.addMesaToCollectionIfMissing<IMesa>(this.mesasSharedCollection, pedido.mesa);
    this.clientesSharedCollection = this.clienteService.addClienteToCollectionIfMissing<ICliente>(
      this.clientesSharedCollection,
      pedido.cliente,
    );
    this.turnoCajasSharedCollection = this.turnoCajaService.addTurnoCajaToCollectionIfMissing<ITurnoCaja>(
      this.turnoCajasSharedCollection,
      pedido.turnoCaja,
    );
    this.promocionsSharedCollection = this.promocionService.addPromocionToCollectionIfMissing<IPromocion>(
      this.promocionsSharedCollection,
      ...(pedido.promociones ?? []),
    );
  }

  protected loadRelationshipsOptions(): void {
    this.direccionDeliveryService
      .query({ filter: 'pedido-is-null' })
      .pipe(map((res: HttpResponse<IDireccionDelivery[]>) => res.body ?? []))
      .pipe(
        map((direccionDeliveries: IDireccionDelivery[]) =>
          this.direccionDeliveryService.addDireccionDeliveryToCollectionIfMissing<IDireccionDelivery>(
            direccionDeliveries,
            this.pedido?.direccionDelivery,
          ),
        ),
      )
      .subscribe((direccionDeliveries: IDireccionDelivery[]) => (this.direccionDeliveriesCollection = direccionDeliveries));

    this.usuarioSistemaService
      .query()
      .pipe(map((res: HttpResponse<IUsuarioSistema[]>) => res.body ?? []))
      .pipe(
        map((usuarioSistemas: IUsuarioSistema[]) =>
          this.usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing<IUsuarioSistema>(usuarioSistemas, this.pedido?.cajero),
        ),
      )
      .subscribe((usuarioSistemas: IUsuarioSistema[]) => (this.usuarioSistemasSharedCollection = usuarioSistemas));

    this.mesaService
      .query()
      .pipe(map((res: HttpResponse<IMesa[]>) => res.body ?? []))
      .pipe(map((mesas: IMesa[]) => this.mesaService.addMesaToCollectionIfMissing<IMesa>(mesas, this.pedido?.mesa)))
      .subscribe((mesas: IMesa[]) => (this.mesasSharedCollection = mesas));

    this.clienteService
      .query()
      .pipe(map((res: HttpResponse<ICliente[]>) => res.body ?? []))
      .pipe(map((clientes: ICliente[]) => this.clienteService.addClienteToCollectionIfMissing<ICliente>(clientes, this.pedido?.cliente)))
      .subscribe((clientes: ICliente[]) => (this.clientesSharedCollection = clientes));

    this.turnoCajaService
      .query()
      .pipe(map((res: HttpResponse<ITurnoCaja[]>) => res.body ?? []))
      .pipe(
        map((turnoCajas: ITurnoCaja[]) =>
          this.turnoCajaService.addTurnoCajaToCollectionIfMissing<ITurnoCaja>(turnoCajas, this.pedido?.turnoCaja),
        ),
      )
      .subscribe((turnoCajas: ITurnoCaja[]) => (this.turnoCajasSharedCollection = turnoCajas));

    this.promocionService
      .query()
      .pipe(map((res: HttpResponse<IPromocion[]>) => res.body ?? []))
      .pipe(
        map((promocions: IPromocion[]) =>
          this.promocionService.addPromocionToCollectionIfMissing<IPromocion>(promocions, ...(this.pedido?.promociones ?? [])),
        ),
      )
      .subscribe((promocions: IPromocion[]) => (this.promocionsSharedCollection = promocions));
  }
}
