import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IProducto } from 'app/entities/producto/producto.model';
import { ProductoService } from 'app/entities/producto/service/producto.service';
import { ItemComboService } from '../service/item-combo.service';
import { IItemCombo } from '../item-combo.model';
import { ItemComboFormService } from './item-combo-form.service';

import { ItemComboUpdateComponent } from './item-combo-update.component';

describe('ItemCombo Management Update Component', () => {
  let comp: ItemComboUpdateComponent;
  let fixture: ComponentFixture<ItemComboUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let itemComboFormService: ItemComboFormService;
  let itemComboService: ItemComboService;
  let productoService: ProductoService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ItemComboUpdateComponent],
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
      .overrideTemplate(ItemComboUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ItemComboUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    itemComboFormService = TestBed.inject(ItemComboFormService);
    itemComboService = TestBed.inject(ItemComboService);
    productoService = TestBed.inject(ProductoService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Producto query and add missing value', () => {
      const itemCombo: IItemCombo = { id: 5039 };
      const productoHijo: IProducto = { id: 1896 };
      itemCombo.productoHijo = productoHijo;
      const productoPadre: IProducto = { id: 1896 };
      itemCombo.productoPadre = productoPadre;

      const productoCollection: IProducto[] = [{ id: 1896 }];
      jest.spyOn(productoService, 'query').mockReturnValue(of(new HttpResponse({ body: productoCollection })));
      const additionalProductos = [productoHijo, productoPadre];
      const expectedCollection: IProducto[] = [...additionalProductos, ...productoCollection];
      jest.spyOn(productoService, 'addProductoToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ itemCombo });
      comp.ngOnInit();

      expect(productoService.query).toHaveBeenCalled();
      expect(productoService.addProductoToCollectionIfMissing).toHaveBeenCalledWith(
        productoCollection,
        ...additionalProductos.map(expect.objectContaining),
      );
      expect(comp.productosSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const itemCombo: IItemCombo = { id: 5039 };
      const productoHijo: IProducto = { id: 1896 };
      itemCombo.productoHijo = productoHijo;
      const productoPadre: IProducto = { id: 1896 };
      itemCombo.productoPadre = productoPadre;

      activatedRoute.data = of({ itemCombo });
      comp.ngOnInit();

      expect(comp.productosSharedCollection).toContainEqual(productoHijo);
      expect(comp.productosSharedCollection).toContainEqual(productoPadre);
      expect(comp.itemCombo).toEqual(itemCombo);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IItemCombo>>();
      const itemCombo = { id: 24071 };
      jest.spyOn(itemComboFormService, 'getItemCombo').mockReturnValue(itemCombo);
      jest.spyOn(itemComboService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ itemCombo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: itemCombo }));
      saveSubject.complete();

      // THEN
      expect(itemComboFormService.getItemCombo).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(itemComboService.update).toHaveBeenCalledWith(expect.objectContaining(itemCombo));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IItemCombo>>();
      const itemCombo = { id: 24071 };
      jest.spyOn(itemComboFormService, 'getItemCombo').mockReturnValue({ id: null });
      jest.spyOn(itemComboService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ itemCombo: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: itemCombo }));
      saveSubject.complete();

      // THEN
      expect(itemComboFormService.getItemCombo).toHaveBeenCalled();
      expect(itemComboService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IItemCombo>>();
      const itemCombo = { id: 24071 };
      jest.spyOn(itemComboService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ itemCombo });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(itemComboService.update).toHaveBeenCalled();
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
