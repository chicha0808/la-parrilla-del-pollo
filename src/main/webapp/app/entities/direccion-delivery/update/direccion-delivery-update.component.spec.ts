import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { DireccionDeliveryService } from '../service/direccion-delivery.service';
import { IDireccionDelivery } from '../direccion-delivery.model';
import { DireccionDeliveryFormService } from './direccion-delivery-form.service';

import { DireccionDeliveryUpdateComponent } from './direccion-delivery-update.component';

describe('DireccionDelivery Management Update Component', () => {
  let comp: DireccionDeliveryUpdateComponent;
  let fixture: ComponentFixture<DireccionDeliveryUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let direccionDeliveryFormService: DireccionDeliveryFormService;
  let direccionDeliveryService: DireccionDeliveryService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DireccionDeliveryUpdateComponent],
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
      .overrideTemplate(DireccionDeliveryUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(DireccionDeliveryUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    direccionDeliveryFormService = TestBed.inject(DireccionDeliveryFormService);
    direccionDeliveryService = TestBed.inject(DireccionDeliveryService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should update editForm', () => {
      const direccionDelivery: IDireccionDelivery = { id: 26860 };

      activatedRoute.data = of({ direccionDelivery });
      comp.ngOnInit();

      expect(comp.direccionDelivery).toEqual(direccionDelivery);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDireccionDelivery>>();
      const direccionDelivery = { id: 1050 };
      jest.spyOn(direccionDeliveryFormService, 'getDireccionDelivery').mockReturnValue(direccionDelivery);
      jest.spyOn(direccionDeliveryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ direccionDelivery });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: direccionDelivery }));
      saveSubject.complete();

      // THEN
      expect(direccionDeliveryFormService.getDireccionDelivery).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(direccionDeliveryService.update).toHaveBeenCalledWith(expect.objectContaining(direccionDelivery));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDireccionDelivery>>();
      const direccionDelivery = { id: 1050 };
      jest.spyOn(direccionDeliveryFormService, 'getDireccionDelivery').mockReturnValue({ id: null });
      jest.spyOn(direccionDeliveryService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ direccionDelivery: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: direccionDelivery }));
      saveSubject.complete();

      // THEN
      expect(direccionDeliveryFormService.getDireccionDelivery).toHaveBeenCalled();
      expect(direccionDeliveryService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDireccionDelivery>>();
      const direccionDelivery = { id: 1050 };
      jest.spyOn(direccionDeliveryService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ direccionDelivery });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(direccionDeliveryService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });
});
