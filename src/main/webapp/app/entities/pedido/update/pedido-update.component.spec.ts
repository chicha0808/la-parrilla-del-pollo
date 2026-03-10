import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IDireccionDelivery } from 'app/entities/direccion-delivery/direccion-delivery.model';
import { DireccionDeliveryService } from 'app/entities/direccion-delivery/service/direccion-delivery.service';
import { IUsuarioSistema } from 'app/entities/usuario-sistema/usuario-sistema.model';
import { UsuarioSistemaService } from 'app/entities/usuario-sistema/service/usuario-sistema.service';
import { IMesa } from 'app/entities/mesa/mesa.model';
import { MesaService } from 'app/entities/mesa/service/mesa.service';
import { ICliente } from 'app/entities/cliente/cliente.model';
import { ClienteService } from 'app/entities/cliente/service/cliente.service';
import { ITurnoCaja } from 'app/entities/turno-caja/turno-caja.model';
import { TurnoCajaService } from 'app/entities/turno-caja/service/turno-caja.service';
import { IPromocion } from 'app/entities/promocion/promocion.model';
import { PromocionService } from 'app/entities/promocion/service/promocion.service';
import { IPedido } from '../pedido.model';
import { PedidoService } from '../service/pedido.service';
import { PedidoFormService } from './pedido-form.service';

import { PedidoUpdateComponent } from './pedido-update.component';

describe('Pedido Management Update Component', () => {
  let comp: PedidoUpdateComponent;
  let fixture: ComponentFixture<PedidoUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let pedidoFormService: PedidoFormService;
  let pedidoService: PedidoService;
  let direccionDeliveryService: DireccionDeliveryService;
  let usuarioSistemaService: UsuarioSistemaService;
  let mesaService: MesaService;
  let clienteService: ClienteService;
  let turnoCajaService: TurnoCajaService;
  let promocionService: PromocionService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [PedidoUpdateComponent],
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
      .overrideTemplate(PedidoUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(PedidoUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    pedidoFormService = TestBed.inject(PedidoFormService);
    pedidoService = TestBed.inject(PedidoService);
    direccionDeliveryService = TestBed.inject(DireccionDeliveryService);
    usuarioSistemaService = TestBed.inject(UsuarioSistemaService);
    mesaService = TestBed.inject(MesaService);
    clienteService = TestBed.inject(ClienteService);
    turnoCajaService = TestBed.inject(TurnoCajaService);
    promocionService = TestBed.inject(PromocionService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call direccionDelivery query and add missing value', () => {
      const pedido: IPedido = { id: 19016 };
      const direccionDelivery: IDireccionDelivery = { id: 1050 };
      pedido.direccionDelivery = direccionDelivery;

      const direccionDeliveryCollection: IDireccionDelivery[] = [{ id: 1050 }];
      jest.spyOn(direccionDeliveryService, 'query').mockReturnValue(of(new HttpResponse({ body: direccionDeliveryCollection })));
      const expectedCollection: IDireccionDelivery[] = [direccionDelivery, ...direccionDeliveryCollection];
      jest.spyOn(direccionDeliveryService, 'addDireccionDeliveryToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      expect(direccionDeliveryService.query).toHaveBeenCalled();
      expect(direccionDeliveryService.addDireccionDeliveryToCollectionIfMissing).toHaveBeenCalledWith(
        direccionDeliveryCollection,
        direccionDelivery,
      );
      expect(comp.direccionDeliveriesCollection).toEqual(expectedCollection);
    });

    it('should call UsuarioSistema query and add missing value', () => {
      const pedido: IPedido = { id: 19016 };
      const cajero: IUsuarioSistema = { id: 25846 };
      pedido.cajero = cajero;

      const usuarioSistemaCollection: IUsuarioSistema[] = [{ id: 25846 }];
      jest.spyOn(usuarioSistemaService, 'query').mockReturnValue(of(new HttpResponse({ body: usuarioSistemaCollection })));
      const additionalUsuarioSistemas = [cajero];
      const expectedCollection: IUsuarioSistema[] = [...additionalUsuarioSistemas, ...usuarioSistemaCollection];
      jest.spyOn(usuarioSistemaService, 'addUsuarioSistemaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      expect(usuarioSistemaService.query).toHaveBeenCalled();
      expect(usuarioSistemaService.addUsuarioSistemaToCollectionIfMissing).toHaveBeenCalledWith(
        usuarioSistemaCollection,
        ...additionalUsuarioSistemas.map(expect.objectContaining),
      );
      expect(comp.usuarioSistemasSharedCollection).toEqual(expectedCollection);
    });

    it('should call Mesa query and add missing value', () => {
      const pedido: IPedido = { id: 19016 };
      const mesa: IMesa = { id: 9830 };
      pedido.mesa = mesa;

      const mesaCollection: IMesa[] = [{ id: 9830 }];
      jest.spyOn(mesaService, 'query').mockReturnValue(of(new HttpResponse({ body: mesaCollection })));
      const additionalMesas = [mesa];
      const expectedCollection: IMesa[] = [...additionalMesas, ...mesaCollection];
      jest.spyOn(mesaService, 'addMesaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      expect(mesaService.query).toHaveBeenCalled();
      expect(mesaService.addMesaToCollectionIfMissing).toHaveBeenCalledWith(
        mesaCollection,
        ...additionalMesas.map(expect.objectContaining),
      );
      expect(comp.mesasSharedCollection).toEqual(expectedCollection);
    });

    it('should call Cliente query and add missing value', () => {
      const pedido: IPedido = { id: 19016 };
      const cliente: ICliente = { id: 13484 };
      pedido.cliente = cliente;

      const clienteCollection: ICliente[] = [{ id: 13484 }];
      jest.spyOn(clienteService, 'query').mockReturnValue(of(new HttpResponse({ body: clienteCollection })));
      const additionalClientes = [cliente];
      const expectedCollection: ICliente[] = [...additionalClientes, ...clienteCollection];
      jest.spyOn(clienteService, 'addClienteToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      expect(clienteService.query).toHaveBeenCalled();
      expect(clienteService.addClienteToCollectionIfMissing).toHaveBeenCalledWith(
        clienteCollection,
        ...additionalClientes.map(expect.objectContaining),
      );
      expect(comp.clientesSharedCollection).toEqual(expectedCollection);
    });

    it('should call TurnoCaja query and add missing value', () => {
      const pedido: IPedido = { id: 19016 };
      const turnoCaja: ITurnoCaja = { id: 22448 };
      pedido.turnoCaja = turnoCaja;

      const turnoCajaCollection: ITurnoCaja[] = [{ id: 22448 }];
      jest.spyOn(turnoCajaService, 'query').mockReturnValue(of(new HttpResponse({ body: turnoCajaCollection })));
      const additionalTurnoCajas = [turnoCaja];
      const expectedCollection: ITurnoCaja[] = [...additionalTurnoCajas, ...turnoCajaCollection];
      jest.spyOn(turnoCajaService, 'addTurnoCajaToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      expect(turnoCajaService.query).toHaveBeenCalled();
      expect(turnoCajaService.addTurnoCajaToCollectionIfMissing).toHaveBeenCalledWith(
        turnoCajaCollection,
        ...additionalTurnoCajas.map(expect.objectContaining),
      );
      expect(comp.turnoCajasSharedCollection).toEqual(expectedCollection);
    });

    it('should call Promocion query and add missing value', () => {
      const pedido: IPedido = { id: 19016 };
      const promociones: IPromocion[] = [{ id: 28562 }];
      pedido.promociones = promociones;

      const promocionCollection: IPromocion[] = [{ id: 28562 }];
      jest.spyOn(promocionService, 'query').mockReturnValue(of(new HttpResponse({ body: promocionCollection })));
      const additionalPromocions = [...promociones];
      const expectedCollection: IPromocion[] = [...additionalPromocions, ...promocionCollection];
      jest.spyOn(promocionService, 'addPromocionToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      expect(promocionService.query).toHaveBeenCalled();
      expect(promocionService.addPromocionToCollectionIfMissing).toHaveBeenCalledWith(
        promocionCollection,
        ...additionalPromocions.map(expect.objectContaining),
      );
      expect(comp.promocionsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const pedido: IPedido = { id: 19016 };
      const direccionDelivery: IDireccionDelivery = { id: 1050 };
      pedido.direccionDelivery = direccionDelivery;
      const cajero: IUsuarioSistema = { id: 25846 };
      pedido.cajero = cajero;
      const mesa: IMesa = { id: 9830 };
      pedido.mesa = mesa;
      const cliente: ICliente = { id: 13484 };
      pedido.cliente = cliente;
      const turnoCaja: ITurnoCaja = { id: 22448 };
      pedido.turnoCaja = turnoCaja;
      const promociones: IPromocion = { id: 28562 };
      pedido.promociones = [promociones];

      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      expect(comp.direccionDeliveriesCollection).toContainEqual(direccionDelivery);
      expect(comp.usuarioSistemasSharedCollection).toContainEqual(cajero);
      expect(comp.mesasSharedCollection).toContainEqual(mesa);
      expect(comp.clientesSharedCollection).toContainEqual(cliente);
      expect(comp.turnoCajasSharedCollection).toContainEqual(turnoCaja);
      expect(comp.promocionsSharedCollection).toContainEqual(promociones);
      expect(comp.pedido).toEqual(pedido);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPedido>>();
      const pedido = { id: 24162 };
      jest.spyOn(pedidoFormService, 'getPedido').mockReturnValue(pedido);
      jest.spyOn(pedidoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: pedido }));
      saveSubject.complete();

      // THEN
      expect(pedidoFormService.getPedido).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(pedidoService.update).toHaveBeenCalledWith(expect.objectContaining(pedido));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPedido>>();
      const pedido = { id: 24162 };
      jest.spyOn(pedidoFormService, 'getPedido').mockReturnValue({ id: null });
      jest.spyOn(pedidoService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ pedido: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: pedido }));
      saveSubject.complete();

      // THEN
      expect(pedidoFormService.getPedido).toHaveBeenCalled();
      expect(pedidoService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IPedido>>();
      const pedido = { id: 24162 };
      jest.spyOn(pedidoService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ pedido });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(pedidoService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareDireccionDelivery', () => {
      it('should forward to direccionDeliveryService', () => {
        const entity = { id: 1050 };
        const entity2 = { id: 26860 };
        jest.spyOn(direccionDeliveryService, 'compareDireccionDelivery');
        comp.compareDireccionDelivery(entity, entity2);
        expect(direccionDeliveryService.compareDireccionDelivery).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareUsuarioSistema', () => {
      it('should forward to usuarioSistemaService', () => {
        const entity = { id: 25846 };
        const entity2 = { id: 17567 };
        jest.spyOn(usuarioSistemaService, 'compareUsuarioSistema');
        comp.compareUsuarioSistema(entity, entity2);
        expect(usuarioSistemaService.compareUsuarioSistema).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareMesa', () => {
      it('should forward to mesaService', () => {
        const entity = { id: 9830 };
        const entity2 = { id: 10514 };
        jest.spyOn(mesaService, 'compareMesa');
        comp.compareMesa(entity, entity2);
        expect(mesaService.compareMesa).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareCliente', () => {
      it('should forward to clienteService', () => {
        const entity = { id: 13484 };
        const entity2 = { id: 20795 };
        jest.spyOn(clienteService, 'compareCliente');
        comp.compareCliente(entity, entity2);
        expect(clienteService.compareCliente).toHaveBeenCalledWith(entity, entity2);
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

    describe('comparePromocion', () => {
      it('should forward to promocionService', () => {
        const entity = { id: 28562 };
        const entity2 = { id: 14882 };
        jest.spyOn(promocionService, 'comparePromocion');
        comp.comparePromocion(entity, entity2);
        expect(promocionService.comparePromocion).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
