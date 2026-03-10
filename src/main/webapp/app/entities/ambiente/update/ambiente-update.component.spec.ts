import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { AmbienteService } from '../service/ambiente.service';
import { IAmbiente } from '../ambiente.model';
import { AmbienteFormService } from './ambiente-form.service';

import { AmbienteUpdateComponent } from './ambiente-update.component';

describe('Ambiente Management Update Component', () => {
  let comp: AmbienteUpdateComponent;
  let fixture: ComponentFixture<AmbienteUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let ambienteFormService: AmbienteFormService;
  let ambienteService: AmbienteService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AmbienteUpdateComponent],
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
      .overrideTemplate(AmbienteUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AmbienteUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    ambienteFormService = TestBed.inject(AmbienteFormService);
    ambienteService = TestBed.inject(AmbienteService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const ambiente: IAmbiente = { id: 10440 };

      activatedRoute.data = of({ ambiente });
      comp.ngOnInit();

      expect(comp.ambiente).toEqual(ambiente);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAmbiente>>();
      const ambiente = { id: 15482 };
      jest.spyOn(ambienteFormService, 'getAmbiente').mockReturnValue(ambiente);
      jest.spyOn(ambienteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ ambiente });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: ambiente }));
      saveSubject.complete();

      // THEN
      expect(ambienteFormService.getAmbiente).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(ambienteService.update).toHaveBeenCalledWith(expect.objectContaining(ambiente));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAmbiente>>();
      const ambiente = { id: 15482 };
      jest.spyOn(ambienteFormService, 'getAmbiente').mockReturnValue({ id: null });
      jest.spyOn(ambienteService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ ambiente: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: ambiente }));
      saveSubject.complete();

      // THEN
      expect(ambienteFormService.getAmbiente).toHaveBeenCalled();
      expect(ambienteService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAmbiente>>();
      const ambiente = { id: 15482 };
      jest.spyOn(ambienteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ ambiente });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(ambienteService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
