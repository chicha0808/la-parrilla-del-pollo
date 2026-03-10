import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IPedido } from 'app/entities/pedido/pedido.model';
import { PedidoService } from 'app/entities/pedido/service/pedido.service';
import { ComprobanteService } from '../service/comprobante.service';
import { IComprobante } from '../comprobante.model';
import { ComprobanteFormService } from './comprobante-form.service';

import { ComprobanteUpdateComponent } from './comprobante-update.component';

describe('Comprobante Management Update Component', () => {
  let comp: ComprobanteUpdateComponent;
  let fixture: ComponentFixture<ComprobanteUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let comprobanteFormService: ComprobanteFormService;
  let comprobanteService: ComprobanteService;
  let pedidoService: PedidoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ComprobanteUpdateComponent],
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
      .overrideTemplate(ComprobanteUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ComprobanteUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    comprobanteFormService = TestBed.inject(ComprobanteFormService);
    comprobanteService = TestBed.inject(ComprobanteService);
    pedidoService = TestBed.inject(PedidoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call pedido query and add missing value', () => {
      const comprobante: IComprobante = { id: 9034 };
      const pedido: IPedido = { id: 24162 };
      comprobante.pedido = pedido;

      const pedidoCollection: IPedido[] = [{ id: 24162 }];
      jest.spyOn(pedidoService, 'query').mockReturnValue(of(new HttpResponse({ body: pedidoCollection })));
      const expectedCollection: IPedido[] = [pedido, ...pedidoCollection];
      jest.spyOn(pedidoService, 'addPedidoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ comprobante });
      comp.ngOnInit();

      expect(pedidoService.query).toHaveBeenCalled();
      expect(pedidoService.addPedidoToCollectionIfMissing).toHaveBeenCalledWith(pedidoCollection, pedido);
      expect(comp.pedidosCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const comprobante: IComprobante = { id: 9034 };
      const pedido: IPedido = { id: 24162 };
      comprobante.pedido = pedido;

      activatedRoute.data = of({ comprobante });
      comp.ngOnInit();

      expect(comp.pedidosCollection).toContainEqual(pedido);
      expect(comp.comprobante).toEqual(comprobante);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IComprobante>>();
      const comprobante = { id: 25288 };
      jest.spyOn(comprobanteFormService, 'getComprobante').mockReturnValue(comprobante);
      jest.spyOn(comprobanteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ comprobante });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: comprobante }));
      saveSubject.complete();

      // THEN
      expect(comprobanteFormService.getComprobante).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(comprobanteService.update).toHaveBeenCalledWith(expect.objectContaining(comprobante));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IComprobante>>();
      const comprobante = { id: 25288 };
      jest.spyOn(comprobanteFormService, 'getComprobante').mockReturnValue({ id: null });
      jest.spyOn(comprobanteService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ comprobante: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: comprobante }));
      saveSubject.complete();

      // THEN
      expect(comprobanteFormService.getComprobante).toHaveBeenCalled();
      expect(comprobanteService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IComprobante>>();
      const comprobante = { id: 25288 };
      jest.spyOn(comprobanteService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ comprobante });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(comprobanteService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('comparePedido', () => {
      it('should forward to pedidoService', () => {
        const entity = { id: 24162 };
        const entity2 = { id: 19016 };
        jest.spyOn(pedidoService, 'comparePedido');
        comp.comparePedido(entity, entity2);
        expect(pedidoService.comparePedido).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
