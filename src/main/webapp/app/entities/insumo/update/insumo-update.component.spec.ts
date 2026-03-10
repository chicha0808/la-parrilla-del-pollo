import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { InsumoService } from '../service/insumo.service';
import { IInsumo } from '../insumo.model';
import { InsumoFormService } from './insumo-form.service';

import { InsumoUpdateComponent } from './insumo-update.component';

describe('Insumo Management Update Component', () => {
  let comp: InsumoUpdateComponent;
  let fixture: ComponentFixture<InsumoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let insumoFormService: InsumoFormService;
  let insumoService: InsumoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [InsumoUpdateComponent],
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
      .overrideTemplate(InsumoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(InsumoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    insumoFormService = TestBed.inject(InsumoFormService);
    insumoService = TestBed.inject(InsumoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const insumo: IInsumo = { id: 13583 };

      activatedRoute.data = of({ insumo });
      comp.ngOnInit();

      expect(comp.insumo).toEqual(insumo);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInsumo>>();
      const insumo = { id: 12940 };
      jest.spyOn(insumoFormService, 'getInsumo').mockReturnValue(insumo);
      jest.spyOn(insumoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ insumo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: insumo }));
      saveSubject.complete();

      // THEN
      expect(insumoFormService.getInsumo).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(insumoService.update).toHaveBeenCalledWith(expect.objectContaining(insumo));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInsumo>>();
      const insumo = { id: 12940 };
      jest.spyOn(insumoFormService, 'getInsumo').mockReturnValue({ id: null });
      jest.spyOn(insumoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ insumo: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: insumo }));
      saveSubject.complete();

      // THEN
      expect(insumoFormService.getInsumo).toHaveBeenCalled();
      expect(insumoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IInsumo>>();
      const insumo = { id: 12940 };
      jest.spyOn(insumoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ insumo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(insumoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
