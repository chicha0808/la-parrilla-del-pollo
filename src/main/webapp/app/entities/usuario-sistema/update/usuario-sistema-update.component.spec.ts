import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IEmpleado } from 'app/entities/empleado/empleado.model';
import { EmpleadoService } from 'app/entities/empleado/service/empleado.service';
import { UsuarioSistemaService } from '../service/usuario-sistema.service';
import { IUsuarioSistema } from '../usuario-sistema.model';
import { UsuarioSistemaFormService } from './usuario-sistema-form.service';

import { UsuarioSistemaUpdateComponent } from './usuario-sistema-update.component';

describe('UsuarioSistema Management Update Component', () => {
  let comp: UsuarioSistemaUpdateComponent;
  let fixture: ComponentFixture<UsuarioSistemaUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let usuarioSistemaFormService: UsuarioSistemaFormService;
  let usuarioSistemaService: UsuarioSistemaService;
  let empleadoService: EmpleadoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [UsuarioSistemaUpdateComponent],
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
      .overrideTemplate(UsuarioSistemaUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(UsuarioSistemaUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    usuarioSistemaFormService = TestBed.inject(UsuarioSistemaFormService);
    usuarioSistemaService = TestBed.inject(UsuarioSistemaService);
    empleadoService = TestBed.inject(EmpleadoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call empleado query and add missing value', () => {
      const usuarioSistema: IUsuarioSistema = { id: 17567 };
      const empleado: IEmpleado = { id: 11214 };
      usuarioSistema.empleado = empleado;

      const empleadoCollection: IEmpleado[] = [{ id: 11214 }];
      jest.spyOn(empleadoService, 'query').mockReturnValue(of(new HttpResponse({ body: empleadoCollection })));
      const expectedCollection: IEmpleado[] = [empleado, ...empleadoCollection];
      jest.spyOn(empleadoService, 'addEmpleadoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ usuarioSistema });
      comp.ngOnInit();

      expect(empleadoService.query).toHaveBeenCalled();
      expect(empleadoService.addEmpleadoToCollectionIfMissing).toHaveBeenCalledWith(empleadoCollection, empleado);
      expect(comp.empleadosCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const usuarioSistema: IUsuarioSistema = { id: 17567 };
      const empleado: IEmpleado = { id: 11214 };
      usuarioSistema.empleado = empleado;

      activatedRoute.data = of({ usuarioSistema });
      comp.ngOnInit();

      expect(comp.empleadosCollection).toContainEqual(empleado);
      expect(comp.usuarioSistema).toEqual(usuarioSistema);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IUsuarioSistema>>();
      const usuarioSistema = { id: 25846 };
      jest.spyOn(usuarioSistemaFormService, 'getUsuarioSistema').mockReturnValue(usuarioSistema);
      jest.spyOn(usuarioSistemaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ usuarioSistema });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: usuarioSistema }));
      saveSubject.complete();

      // THEN
      expect(usuarioSistemaFormService.getUsuarioSistema).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(usuarioSistemaService.update).toHaveBeenCalledWith(expect.objectContaining(usuarioSistema));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IUsuarioSistema>>();
      const usuarioSistema = { id: 25846 };
      jest.spyOn(usuarioSistemaFormService, 'getUsuarioSistema').mockReturnValue({ id: null });
      jest.spyOn(usuarioSistemaService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ usuarioSistema: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: usuarioSistema }));
      saveSubject.complete();

      // THEN
      expect(usuarioSistemaFormService.getUsuarioSistema).toHaveBeenCalled();
      expect(usuarioSistemaService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IUsuarioSistema>>();
      const usuarioSistema = { id: 25846 };
      jest.spyOn(usuarioSistemaService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ usuarioSistema });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(usuarioSistemaService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareEmpleado', () => {
      it('should forward to empleadoService', () => {
        const entity = { id: 11214 };
        const entity2 = { id: 25035 };
        jest.spyOn(empleadoService, 'compareEmpleado');
        comp.compareEmpleado(entity, entity2);
        expect(empleadoService.compareEmpleado).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
