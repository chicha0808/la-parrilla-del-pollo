import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { UsuarioSistemaService } from 'app/entities/usuario-sistema/service/usuario-sistema.service';
import { ITurnoCaja } from 'app/entities/turno-caja/turno-caja.model';
import { TurnoCajaService } from 'app/entities/turno-caja/service/turno-caja.service';
import { IMovimientoCaja } from '../movimiento-caja.model';
import { MovimientoCajaService } from '../service/movimiento-caja.service';
import { MovimientoCajaFormService } from './movimiento-caja-form.service';

import { MovimientoCajaUpdateComponent } from './movimiento-caja-update.component';

describe('MovimientoCaja Management Update Component', () => {
  let comp: MovimientoCajaUpdateComponent;
  let fixture: ComponentFixture<MovimientoCajaUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let movimientoCajaFormService: MovimientoCajaFormService;
  let movimientoCajaService: MovimientoCajaService;
  let usuarioSistemaService: UsuarioSistemaService;
  let turnoCajaService: TurnoCajaService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [MovimientoCajaUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(MovimientoCajaUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(MovimientoCajaUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    movimientoCajaFormService = TestBed.inject(MovimientoCajaFormService);
    movimientoCajaService = TestBed.inject(MovimientoCajaService);
    usuarioSistemaService = TestBed.inject(UsuarioSistemaService);
    turnoCajaService = TestBed.inject(TurnoCajaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call UsuarioSistema query and add missing value', () => {
      const movimientoCaja: IMovimientoCaja = { id: 5623 };
      const cajero: IUsuarioSistema = { id: 25846 };
      movimientoCaja.cajero = cajero;

      const usuarioSistemaCollection: IUsuarioSistema[] = [{ id: 25846 }];
      jest.spyOn(usuarioSistemaService, 'query').mockReturnValue(of(new HttpResponse({ body: usuarioSistemaCollection })));
      const additionalUsuarioSistemas = [cajero];
      const expectedCollection: IUsuarioSistema[] = [...additionalUsuarioSistemas, ...usuarioSistemaCollection];
      jest.spyOn(usuarioSistemaService, 'addUsuarioSistemaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ movimientoCaja });
      comp.ngOnInit();

      expect(usuarioSistemaService.query).toHaveBeenCalled();
      expect(usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing).toHaveBeenCalledWith(
        usuarioSistemaCollection,
        ...additionalUsuarioSistemas.map(expect.objectContaining),
      );
      expect(comp.usuarioSistemasSharedCollection).toEqual(expectedCollection);
    });

    it('should call TurnoCaja query and add missing value', () => {
      const movimientoCaja: IMovimientoCaja = { id: 5623 };
      const turnoCaja: ITurnoCaja = { id: 22448 };
      movimientoCaja.turnoCaja = turnoCaja;

      const turnoCajaCollection: ITurnoCaja[] = [{ id: 22448 }];
      jest.spyOn(turnoCajaService, 'query').mockReturnValue(of(new HttpResponse({ body: turnoCajaCollection })));
      const additionalTurnoCajas = [turnoCaja];
      const expectedCollection: ITurnoCaja[] = [...additionalTurnoCajas, ...turnoCajaCollection];
      jest.spyOn(turnoCajaService, 'addTurnoCajaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ movimientoCaja });
      comp.ngOnInit();

      expect(turnoCajaService.query).toHaveBeenCalled();
      expect(turnoCajaService.addTurnoCajaToCollectionIfMissing).toHaveBeenCalledWith(
        turnoCajaCollection,
        ...additionalTurnoCajas.map(expect.objectContaining),
      );
      expect(comp.turnoCajasSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const movimientoCaja: IMovimientoCaja = { id: 5623 };
      const cajero: IUsuarioSistema = { id: 25846 };
      movimientoCaja.cajero = cajero;
      const turnoCaja: ITurnoCaja = { id: 22448 };
      movimientoCaja.turnoCaja = turnoCaja;

      activatedRoute.data = of({ movimientoCaja });
      comp.ngOnInit();

      expect(comp.usuarioSistemasSharedCollection).toContainEqual(cajero);
      expect(comp.turnoCajasSharedCollection).toContainEqual(turnoCaja);
      expect(comp.movimientoCaja).toEqual(movimientoCaja);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMovimientoCaja>>();
      const movimientoCaja = { id: 3059 };
      jest.spyOn(movimientoCajaFormService, 'getMovimientoCaja').mockReturnValue(movimientoCaja);
      jest.spyOn(movimientoCajaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ movimientoCaja });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: movimientoCaja }));
      saveSubject.complete();

      // THEN
      expect(movimientoCajaFormService.getMovimientoCaja).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(movimientoCajaService.update).toHaveBeenCalledWith(expect.objectContaining(movimientoCaja));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMovimientoCaja>>();
      const movimientoCaja = { id: 3059 };
      jest.spyOn(movimientoCajaFormService, 'getMovimientoCaja').mockReturnValue({ id: null });
      jest.spyOn(movimientoCajaService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ movimientoCaja: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: movimientoCaja }));
      saveSubject.complete();

      // THEN
      expect(movimientoCajaFormService.getMovimientoCaja).toHaveBeenCalled();
      expect(movimientoCajaService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IMovimientoCaja>>();
      const movimientoCaja = { id: 3059 };
      jest.spyOn(movimientoCajaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ movimientoCaja });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(movimientoCajaService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareUsuarioSistema', () => {
      it('should forward to usuarioSistemaService', () => {
        const entity = { id: 25846 };
        const entity2 = { id: 17567 };
        jest.spyOn(usuarioSistemaService, 'compareUsuarioSistema');
        comp.compareUsuarioSistema(entity, entity2);
        expect(usuarioSistemaService.compareUsuarioSistema).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareTurnoCaja', () => {
      it('should forward to turnoCajaService', () => {
        const entity = { id: 22448 };
        const entity2 = { id: 531 };
        jest.spyOn(turnoCajaService, 'compareTurnoCaja');
        comp.compareTurnoCaja(entity, entity2);
        expect(turnoCajaService.compareTurnoCaja).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
