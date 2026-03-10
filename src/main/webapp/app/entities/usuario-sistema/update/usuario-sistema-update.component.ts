import { Component, OnInit, inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import SharedModule from 'app/shared/shared.module';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';

import { IEmpleado } from 'app/entities/empleado/empleado.model';
import { EmpleadoService } from 'app/entities/empleado/service/empleado.service';
import { IUsuarioSistema } from '../usuario-sistema.model';
import { UsuarioSistemaService } from '../service/usuario-sistema.service';
import { UsuarioSistemaFormGroup, UsuarioSistemaFormService } from './usuario-sistema-form.service';

@Component({
  selector: 'jhi-usuario-sistema-update',
  templateUrl: './usuario-sistema-update.component.html',
  imports: [SharedModule, FormsModule, ReactiveFormsModule],
})
export class UsuarioSistemaUpdateComponent implements OnInit {
  isSaving = false;
  usuarioSistema: IUsuarioSistema | null = null;

  empleadosCollection: IEmpleado[] = [];

  protected usuarioSistemaService = inject(UsuarioSistemaService);
  protected usuarioSistemaFormService = inject(UsuarioSistemaFormService);
  protected empleadoService = inject(EmpleadoService);
  protected activatedRoute = inject(ActivatedRoute);

  // eslint-disable-next-line @typescript-eslint/member-ordering
  editForm: UsuarioSistemaFormGroup = this.usuarioSistemaFormService.createUsuarioSistemaFormGroup();

  compareEmpleado = (o1: IEmpleado | null, o2: IEmpleado | null): boolean => this.empleadoService.compareEmpleado(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ usuarioSistema }) => {
      this.usuarioSistema = usuarioSistema;
      if (usuarioSistema) {
        this.updateForm(usuarioSistema);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const usuarioSistema = this.usuarioSistemaFormService.getUsuarioSistema(this.editForm);
    if (usuarioSistema.id !== null) {
      this.subscribeToSaveResponse(this.usuarioSistemaService.update(usuarioSistema));
    } else {
      this.subscribeToSaveResponse(this.usuarioSistemaService.create(usuarioSistema));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IUsuarioSistema>>): void {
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

  protected updateForm(usuarioSistema: IUsuarioSistema): void {
    this.usuarioSistema = usuarioSistema;
    this.usuarioSistemaFormService.resetForm(this.editForm, usuarioSistema);

    this.empleadosCollection = this.empleadoService.addEmpleadoToCollectionIfMissing<IEmpleado>(
      this.empleadosCollection,
      usuarioSistema.empleado,
    );
  }

  protected loadRelationshipsOptions(): void {
    this.empleadoService
      .query({ filter: 'usuario-is-null' })
      .pipe(map((res: HttpResponse<IEmpleado[]>) => res.body ?? []))
      .pipe(
        map((empleados: IEmpleado[]) =>
          this.empleadoService.addEmpleadoToCollectionIfMissing<IEmpleado>(empleados, this.usuarioSistema?.empleado),
        ),
      )
      .subscribe((empleados: IEmpleado[]) => (this.empleadosCollection = empleados));
  }
}
