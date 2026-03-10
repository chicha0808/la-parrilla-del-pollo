import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IProducto } from 'app/entities/producto/producto.model';
import { ProductoService } from 'app/entities/producto/service/producto.service';
import { VarianteProductoService } from '../service/variante-producto.service';
import { IVarianteProducto } from '../variante-producto.model';
import { VarianteProductoFormService } from './variante-producto-form.service';

import { VarianteProductoUpdateComponent } from './variante-producto-update.component';

describe('VarianteProducto Management Update Component', () => {
  let comp: VarianteProductoUpdateComponent;
  let fixture: ComponentFixture<VarianteProductoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let varianteProductoFormService: VarianteProductoFormService;
  let varianteProductoService: VarianteProductoService;
  let productoService: ProductoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [VarianteProductoUpdateComponent],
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
      .overrideTemplate(VarianteProductoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(VarianteProductoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    varianteProductoFormService = TestBed.inject(VarianteProductoFormService);
    varianteProductoService = TestBed.inject(VarianteProductoService);
    productoService = TestBed.inject(ProductoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Producto query and add missing value', () => {
      const varianteProducto: IVarianteProducto = { id: 17617 };
      const producto: IProducto = { id: 1896 };
      varianteProducto.producto = producto;

      const productoCollection: IProducto[] = [{ id: 1896 }];
      jest.spyOn(productoService, 'query').mockReturnValue(of(new HttpResponse({ body: productoCollection })));
      const additionalProductos = [producto];
      const expectedCollection: IProducto[] = [...additionalProductos, ...productoCollection];
      jest.spyOn(productoService, 'addProductoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ varianteProducto });
      comp.ngOnInit();

      expect(productoService.query).toHaveBeenCalled();
      expect(productoService.addProductoToCollectionIfMissing).toHaveBeenCalledWith(
        productoCollection,
        ...additionalProductos.map(expect.objectContaining),
      );
      expect(comp.productosSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const varianteProducto: IVarianteProducto = { id: 17617 };
      const producto: IProducto = { id: 1896 };
      varianteProducto.producto = producto;

      activatedRoute.data = of({ varianteProducto });
      comp.ngOnInit();

      expect(comp.productosSharedCollection).toContainEqual(producto);
      expect(comp.varianteProducto).toEqual(varianteProducto);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IVarianteProducto>>();
      const varianteProducto = { id: 15548 };
      jest.spyOn(varianteProductoFormService, 'getVarianteProducto').mockReturnValue(varianteProducto);
      jest.spyOn(varianteProductoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ varianteProducto });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: varianteProducto }));
      saveSubject.complete();

      // THEN
      expect(varianteProductoFormService.getVarianteProducto).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(varianteProductoService.update).toHaveBeenCalledWith(expect.objectContaining(varianteProducto));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IVarianteProducto>>();
      const varianteProducto = { id: 15548 };
      jest.spyOn(varianteProductoFormService, 'getVarianteProducto').mockReturnValue({ id: null });
      jest.spyOn(varianteProductoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ varianteProducto: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: varianteProducto }));
      saveSubject.complete();

      // THEN
      expect(varianteProductoFormService.getVarianteProducto).toHaveBeenCalled();
      expect(varianteProductoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IVarianteProducto>>();
      const varianteProducto = { id: 15548 };
      jest.spyOn(varianteProductoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ varianteProducto });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(varianteProductoService.update).toHaveBeenCalled();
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
  });
});
