import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IProducto } from 'app/entities/producto/producto.model';
import { ProductoService } from 'app/entities/producto/service/producto.service';
import { IVarianteProducto } from 'app/entities/variante-producto/variante-producto.model';
import { VarianteProductoService } from 'app/entities/variante-producto/service/variante-producto.service';
import { IPedido } from 'app/entities/pedido/pedido.model';
import { PedidoService } from 'app/entities/pedido/service/pedido.service';
import { IDetallePedido } from '../detalle-pedido.model';
import { DetallePedidoService } from '../service/detalle-pedido.service';
import { DetallePedidoFormService } from './detalle-pedido-form.service';

import { DetallePedidoUpdateComponent } from './detalle-pedido-update.component';

describe('DetallePedido Management Update Component', () => {
  let comp: DetallePedidoUpdateComponent;
  let fixture: ComponentFixture<DetallePedidoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let detallePedidoFormService: DetallePedidoFormService;
  let detallePedidoService: DetallePedidoService;
  let productoService: ProductoService;
  let varianteProductoService: VarianteProductoService;
  let pedidoService: PedidoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [DetallePedidoUpdateComponent],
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
      .overrideTemplate(DetallePedidoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(DetallePedidoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    detallePedidoFormService = TestBed.inject(DetallePedidoFormService);
    detallePedidoService = TestBed.inject(DetallePedidoService);
    productoService = TestBed.inject(ProductoService);
    varianteProductoService = TestBed.inject(VarianteProductoService);
    pedidoService = TestBed.inject(PedidoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Producto query and add missing value', () => {
      const detallePedido: IDetallePedido = { id: 13696 };
      const producto: IProducto = { id: 1896 };
      detallePedido.producto = producto;

      const productoCollection: IProducto[] = [{ id: 1896 }];
      jest.spyOn(productoService, 'query').mockReturnValue(of(new HttpResponse({ body: productoCollection })));
      const additionalProductos = [producto];
      const expectedCollection: IProducto[] = [...additionalProductos, ...productoCollection];
      jest.spyOn(productoService, 'addProductoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ detallePedido });
      comp.ngOnInit();

      expect(productoService.query).toHaveBeenCalled();
      expect(productoService.addProductoToCollectionIfMissing).toHaveBeenCalledWith(
        productoCollection,
        ...additionalProductos.map(expect.objectContaining),
      );
      expect(comp.productosSharedCollection).toEqual(expectedCollection);
    });

    it('should call VarianteProducto query and add missing value', () => {
      const detallePedido: IDetallePedido = { id: 13696 };
      const variante: IVarianteProducto = { id: 15548 };
      detallePedido.variante = variante;

      const varianteProductoCollection: IVarianteProducto[] = [{ id: 15548 }];
      jest.spyOn(varianteProductoService, 'query').mockReturnValue(of(new HttpResponse({ body: varianteProductoCollection })));
      const additionalVarianteProductos = [variante];
      const expectedCollection: IVarianteProducto[] = [...additionalVarianteProductos, ...varianteProductoCollection];
      jest.spyOn(varianteProductoService, 'addVarianteProductoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ detallePedido });
      comp.ngOnInit();

      expect(varianteProductoService.query).toHaveBeenCalled();
      expect(varianteProductoService.addVarianteProductoToCollectionIfMissing).toHaveBeenCalledWith(
        varianteProductoCollection,
        ...additionalVarianteProductos.map(expect.objectContaining),
      );
      expect(comp.varianteProductosSharedCollection).toEqual(expectedCollection);
    });

    it('should call Pedido query and add missing value', () => {
      const detallePedido: IDetallePedido = { id: 13696 };
      const pedido: IPedido = { id: 24162 };
      detallePedido.pedido = pedido;

      const pedidoCollection: IPedido[] = [{ id: 24162 }];
      jest.spyOn(pedidoService, 'query').mockReturnValue(of(new HttpResponse({ body: pedidoCollection })));
      const additionalPedidos = [pedido];
      const expectedCollection: IPedido[] = [...additionalPedidos, ...pedidoCollection];
      jest.spyOn(pedidoService, 'addPedidoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ detallePedido });
      comp.ngOnInit();

      expect(pedidoService.query).toHaveBeenCalled();
      expect(pedidoService.addPedidoToCollectionIfMissing).toHaveBeenCalledWith(
        pedidoCollection,
        ...additionalPedidos.map(expect.objectContaining),
      );
      expect(comp.pedidosSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const detallePedido: IDetallePedido = { id: 13696 };
      const producto: IProducto = { id: 1896 };
      detallePedido.producto = producto;
      const variante: IVarianteProducto = { id: 15548 };
      detallePedido.variante = variante;
      const pedido: IPedido = { id: 24162 };
      detallePedido.pedido = pedido;

      activatedRoute.data = of({ detallePedido });
      comp.ngOnInit();

      expect(comp.productosSharedCollection).toContainEqual(producto);
      expect(comp.varianteProductosSharedCollection).toContainEqual(variante);
      expect(comp.pedidosSharedCollection).toContainEqual(pedido);
      expect(comp.detallePedido).toEqual(detallePedido);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDetallePedido>>();
      const detallePedido = { id: 9096 };
      jest.spyOn(detallePedidoFormService, 'getDetallePedido').mockReturnValue(detallePedido);
      jest.spyOn(detallePedidoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ detallePedido });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: detallePedido }));
      saveSubject.complete();

      // THEN
      expect(detallePedidoFormService.getDetallePedido).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(detallePedidoService.update).toHaveBeenCalledWith(expect.objectContaining(detallePedido));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDetallePedido>>();
      const detallePedido = { id: 9096 };
      jest.spyOn(detallePedidoFormService, 'getDetallePedido').mockReturnValue({ id: null });
      jest.spyOn(detallePedidoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ detallePedido: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: detallePedido }));
      saveSubject.complete();

      // THEN
      expect(detallePedidoFormService.getDetallePedido).toHaveBeenCalled();
      expect(detallePedidoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IDetallePedido>>();
      const detallePedido = { id: 9096 };
      jest.spyOn(detallePedidoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ detallePedido });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(detallePedidoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareProducto', () => {
      it('should forward to productoService', () => {
        const entity = { id: 1896 };
        const entity2 = { id: 15581 };
        jest.spyOn(productoService, 'compareProducto');
        comp.compareProducto(entity, entity2);
        expect(productoService.compareProducto).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareVarianteProducto', () => {
      it('should forward to varianteProductoService', () => {
        const entity = { id: 15548 };
        const entity2 = { id: 17617 };
        jest.spyOn(varianteProductoService, 'compareVarianteProducto');
        comp.compareVarianteProducto(entity, entity2);
        expect(varianteProductoService.compareVarianteProducto).toHaveBeenCalledWith(entity, entity2);
      });
    });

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
