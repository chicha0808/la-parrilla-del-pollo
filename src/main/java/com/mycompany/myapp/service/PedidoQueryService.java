package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.repository.PedidoRepository;
import com.mycompany.myapp.service.criteria.PedidoCriteria;
import com.mycompany.myapp.service.dto.PedidoDTO;
import com.mycompany.myapp.service.mapper.PedidoMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Pedido} entities in the database.
 * The main input is a {@link PedidoCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link PedidoDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PedidoQueryService extends QueryService<Pedido> {

    private static final Logger LOG = LoggerFactory.getLogger(PedidoQueryService.class);

    private final PedidoRepository pedidoRepository;

    private final PedidoMapper pedidoMapper;

    public PedidoQueryService(PedidoRepository pedidoRepository, PedidoMapper pedidoMapper) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoMapper = pedidoMapper;
    }

    /**
     * Return a {@link Page} of {@link PedidoDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<PedidoDTO> findByCriteria(PedidoCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Pedido> specification = createSpecification(criteria);
        return pedidoRepository.fetchBagRelationships(pedidoRepository.findAll(specification, page)).map(pedidoMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PedidoCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Pedido> specification = createSpecification(criteria);
        return pedidoRepository.count(specification);
    }

    /**
     * Function to convert {@link PedidoCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Pedido> createSpecification(PedidoCriteria criteria) {
        Specification<Pedido> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Pedido_.id),
                buildStringSpecification(criteria.getNumeroPedido(), Pedido_.numeroPedido),
                buildRangeSpecification(criteria.getFechaHora(), Pedido_.fechaHora),
                buildSpecification(criteria.getTipoPedido(), Pedido_.tipoPedido),
                buildSpecification(criteria.getEstadoPedido(), Pedido_.estadoPedido),
                buildRangeSpecification(criteria.getSubtotal(), Pedido_.subtotal),
                buildRangeSpecification(criteria.getDescuento(), Pedido_.descuento),
                buildRangeSpecification(criteria.getTotal(), Pedido_.total),
                buildStringSpecification(criteria.getObservaciones(), Pedido_.observaciones),
                buildRangeSpecification(criteria.getNumeroPax(), Pedido_.numeroPax),
                buildRangeSpecification(criteria.getHoraEntrega(), Pedido_.horaEntrega),
                buildStringSpecification(criteria.getCreadoPor(), Pedido_.creadoPor),
                buildRangeSpecification(criteria.getFechaCreacion(), Pedido_.fechaCreacion),
                buildStringSpecification(criteria.getActualizadoPor(), Pedido_.actualizadoPor),
                buildRangeSpecification(criteria.getFechaActualizacion(), Pedido_.fechaActualizacion),
                buildSpecification(criteria.getDireccionDeliveryId(), root ->
                    root.join(Pedido_.direccionDelivery, JoinType.LEFT).get(DireccionDelivery_.id)
                ),
                buildSpecification(criteria.getDetallesId(), root -> root.join(Pedido_.detalles, JoinType.LEFT).get(DetallePedido_.id)),
                buildSpecification(criteria.getPagosId(), root -> root.join(Pedido_.pagos, JoinType.LEFT).get(Pago_.id)),
                buildSpecification(criteria.getCajeroId(), root -> root.join(Pedido_.cajero, JoinType.LEFT).get(UsuarioSistema_.id)),
                buildSpecification(criteria.getMesaId(), root -> root.join(Pedido_.mesa, JoinType.LEFT).get(Mesa_.id)),
                buildSpecification(criteria.getClienteId(), root -> root.join(Pedido_.cliente, JoinType.LEFT).get(Cliente_.id)),
                buildSpecification(criteria.getTurnoCajaId(), root -> root.join(Pedido_.turnoCaja, JoinType.LEFT).get(TurnoCaja_.id)),
                buildSpecification(criteria.getPromocionesId(), root -> root.join(Pedido_.promociones, JoinType.LEFT).get(Promocion_.id)),
                buildSpecification(criteria.getComprobanteId(), root -> root.join(Pedido_.comprobante, JoinType.LEFT).get(Comprobante_.id))
            );
        }
        return specification;
    }
}
