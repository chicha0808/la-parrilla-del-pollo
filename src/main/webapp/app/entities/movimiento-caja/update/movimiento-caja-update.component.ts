import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { UsuarioSistemaService } from 'app/entities/usuario-sistema/service/usuario-sistema.service';
import { ITurnoCaja } from 'app/entities/turno-caja/turno-caja.model';
import { TurnoCajaService } from 'app/entities/turno-caja/service/turno-caja.service';
import { TipoMovimiento } from 'app/entities/enumerations/tipo-movimiento.model';
import { MovimientoCajaService } from '../service/movimiento-caja.service';
import { IMovimientoCaja } from '../movimiento-caja.model';
import { MovimientoCajaFormGroup, MovimientoCajaFormService } from './movimiento-caja-form.service';

@Component({
  selector: 'jhi-movimiento-caja-update',
  templateUrl: './movimiento-caja-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class MovimientoCajaUpdateComponent implements OnInit {
  isSaving = false;
  movimientoCaja: IMovimientoCaja | null = null;
  tipoMovimientoValues = Object.keys(TipoMovimiento);

  usuarioSistemasSharedCollection: IUsuarioSistema[] = [];
  turnoCajasSharedCollection: ITurnoCaja[] = [];

  protected movimientoCajaService = inject(MovimientoCajaService);
  protected movimientoCajaFormService = inject(MovimientoCajaFormService);
  protected usuarioSistemaService = inject(UsuarioSistemaService);
  protected turnoCajaService = inject(TurnoCajaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: MovimientoCajaFormGroup = this.movimientoCajaFormService.createMovimientoCajaFormGroup();

  compareUsuarioSistema = (o1: IUsuarioSistema | null, o2: IUsuarioSistema | null): boolean =>
    this.usuarioSistemaService.compareUsuarioSistema(o1, o2);

  compareTurnoCaja = (o1: ITurnoCaja | null, o2: ITurnoCaja | null): boolean => this.turnoCajaService.compareTurnoCaja(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ movimientoCaja }) => {
      this.movimientoCaja = movimientoCaja;
      if (movimientoCaja) {
        this.updateForm(movimientoCaja);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const movimientoCaja = this.movimientoCajaFormService.getMovimientoCaja(this.editForm);
    if (movimientoCaja.id !== null) {
      this.subscribeToSaveResponse(this.movimientoCajaService.update(movimientoCaja));
    } else {
      this.subscribeToSaveResponse(this.movimientoCajaService.create(movimientoCaja));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IMovimientoCaja>>): void {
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

  protected updateForm(movimientoCaja: IMovimientoCaja): void {
    this.movimientoCaja = movimientoCaja;
    this.movimientoCajaFormService.resetForm(this.editForm, movimientoCaja);

    this.usuarioSistemasSharedCollection = this.usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing<IUsuarioSistema>(
      this.usuarioSistemasSharedCollection,
      movimientoCaja.cajero,
    );
    this.turnoCajasSharedCollection = this.turnoCajaService.addTurnoCajaToCollectionIfMissing<ITurnoCaja>(
      this.turnoCajasSharedCollection,
      movimientoCaja.turnoCaja,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.usuarioSistemaService
      .query()
      .pipe(map((res: HttpResponse<IUsuarioSistema[]>) => res.body ?? []))
      .pipe(
        map((usuarioSistemas: IUsuarioSistema[]) =>
          this.usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing<IUsuarioSistema>(usuarioSistemas, this.movimientoCaja?.cajero),
        ),
      )
      .subscribe((usuarioSistemas: IUsuarioSistema[]) => (this.usuarioSistemasSharedCollection = usuarioSistemas));

    this.turnoCajaService
      .query()
      .pipe(map((res: HttpResponse<ITurnoCaja[]>) => res.body ?? []))
      .pipe(
        map((turnoCajas: ITurnoCaja[]) =>
          this.turnoCajaService.addTurnoCajaToCollectionIfMissing<ITurnoCaja>(turnoCajas, this.movimientoCaja?.turnoCaja),
        ),
      )
      .subscribe((turnoCajas: ITurnoCaja[]) => (this.turnoCajasSharedCollection = turnoCajas));
  }
}
