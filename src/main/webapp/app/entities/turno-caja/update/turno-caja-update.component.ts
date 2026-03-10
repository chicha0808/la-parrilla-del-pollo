import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { UsuarioSistemaService } from 'app/entities/usuario-sistema/service/usuario-sistema.service';
import { EstadoTurno } from 'app/entities/enumerations/estado-turno.model';
import { TurnoCajaService } from '../service/turno-caja.service';
import { ITurnoCaja } from '../turno-caja.model';
import { TurnoCajaFormGroup, TurnoCajaFormService } from './turno-caja-form.service';

@Component({
  selector: 'jhi-turno-caja-update',
  templateUrl: './turno-caja-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class TurnoCajaUpdateComponent implements OnInit {
  isSaving = false;
  turnoCaja: ITurnoCaja | null = null;
  estadoTurnoValues = Object.keys(EstadoTurno);

  usuarioSistemasSharedCollection: IUsuarioSistema[] = [];

  protected turnoCajaService = inject(TurnoCajaService);
  protected turnoCajaFormService = inject(TurnoCajaFormService);
  protected usuarioSistemaService = inject(UsuarioSistemaService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: TurnoCajaFormGroup = this.turnoCajaFormService.createTurnoCajaFormGroup();

  compareUsuarioSistema = (o1: IUsuarioSistema | null, o2: IUsuarioSistema | null): boolean =>
    this.usuarioSistemaService.compareUsuarioSistema(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ turnoCaja }) => {
      this.turnoCaja = turnoCaja;
      if (turnoCaja) {
        this.updateForm(turnoCaja);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const turnoCaja = this.turnoCajaFormService.getTurnoCaja(this.editForm);
    if (turnoCaja.id !== null) {
      this.subscribeToSaveResponse(this.turnoCajaService.update(turnoCaja));
    } else {
      this.subscribeToSaveResponse(this.turnoCajaService.create(turnoCaja));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ITurnoCaja>>): void {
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

  protected updateForm(turnoCaja: ITurnoCaja): void {
    this.turnoCaja = turnoCaja;
    this.turnoCajaFormService.resetForm(this.editForm, turnoCaja);

    this.usuarioSistemasSharedCollection = this.usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing<IUsuarioSistema>(
      this.usuarioSistemasSharedCollection,
      turnoCaja.cajero,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.usuarioSistemaService
      .query()
      .pipe(map((res: HttpResponse<IUsuarioSistema[]>) => res.body ?? []))
      .pipe(
        map((usuarioSistemas: IUsuarioSistema[]) =>
          this.usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing<IUsuarioSistema>(usuarioSistemas, this.turnoCaja?.cajero),
        ),
      )
      .subscribe((usuarioSistemas: IUsuarioSistema[]) => (this.usuarioSistemasSharedCollection = usuarioSistemas));
  }
}
