import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { UsuarioSistemaService } from 'app/entities/usuario-sistema/service/usuario-sistema.service';
import { TurnoCajaService } from '../service/turno-caja.service';
import { ITurnoCaja } from '../turno-caja.model';
import { TurnoCajaFormService } from './turno-caja-form.service';

import { TurnoCajaUpdateComponent } from './turno-caja-update.component';

describe('TurnoCaja Management Update Component', () => {
  let comp: TurnoCajaUpdateComponent;
  let fixture: ComponentFixture<TurnoCajaUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let turnoCajaFormService: TurnoCajaFormService;
  let turnoCajaService: TurnoCajaService;
  let usuarioSistemaService: UsuarioSistemaService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [TurnoCajaUpdateComponent],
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
      .overrideTemplate(TurnoCajaUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(TurnoCajaUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    turnoCajaFormService = TestBed.inject(TurnoCajaFormService);
    turnoCajaService = TestBed.inject(TurnoCajaService);
    usuarioSistemaService = TestBed.inject(UsuarioSistemaService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call UsuarioSistema query and add missing value', () => {
      const turnoCaja: ITurnoCaja = { id: 531 };
      const cajero: IUsuarioSistema = { id: 25846 };
      turnoCaja.cajero = cajero;

      const usuarioSistemaCollection: IUsuarioSistema[] = [{ id: 25846 }];
      jest.spyOn(usuarioSistemaService, 'query').mockReturnValue(of(new HttpResponse({ body: usuarioSistemaCollection })));
      const additionalUsuarioSistemas = [cajero];
      const expectedCollection: IUsuarioSistema[] = [...additionalUsuarioSistemas, ...usuarioSistemaCollection];
      jest.spyOn(usuarioSistemaService, 'addUsuarioSistemaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ turnoCaja });
      comp.ngOnInit();

      expect(usuarioSistemaService.query).toHaveBeenCalled();
      expect(usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing).toHaveBeenCalledWith(
        usuarioSistemaCollection,
        ...additionalUsuarioSistemas.map(expect.objectContaining),
      );
      expect(comp.usuarioSistemasSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const turnoCaja: ITurnoCaja = { id: 531 };
      const cajero: IUsuarioSistema = { id: 25846 };
      turnoCaja.cajero = cajero;

      activatedRoute.data = of({ turnoCaja });
      comp.ngOnInit();

      expect(comp.usuarioSistemasSharedCollection).toContainEqual(cajero);
      expect(comp.turnoCaja).toEqual(turnoCaja);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITurnoCaja>>();
      const turnoCaja = { id: 22448 };
      jest.spyOn(turnoCajaFormService, 'getTurnoCaja').mockReturnValue(turnoCaja);
      jest.spyOn(turnoCajaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ turnoCaja });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: turnoCaja }));
      saveSubject.complete();

      // THEN
      expect(turnoCajaFormService.getTurnoCaja).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(turnoCajaService.update).toHaveBeenCalledWith(expect.objectContaining(turnoCaja));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITurnoCaja>>();
      const turnoCaja = { id: 22448 };
      jest.spyOn(turnoCajaFormService, 'getTurnoCaja').mockReturnValue({ id: null });
      jest.spyOn(turnoCajaService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ turnoCaja: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: turnoCaja }));
      saveSubject.complete();

      // THEN
      expect(turnoCajaFormService.getTurnoCaja).toHaveBeenCalled();
      expect(turnoCajaService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<ITurnoCaja>>();
      const turnoCaja = { id: 22448 };
      jest.spyOn(turnoCajaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ turnoCaja });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(turnoCajaService.update).toHaveBeenCalled();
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
  });
});
