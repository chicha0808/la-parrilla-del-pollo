package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.Comprobante;
import com.mycompany.myapp.repository.ComprobanteRepository;
import com.mycompany.myapp.service.criteria.ComprobanteCriteria;
import com.mycompany.myapp.service.dto.ComprobanteDTO;
import com.mycompany.myapp.service.mapper.ComprobanteMapper;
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
 * Service for executing complex queries for {@link Comprobante} entities in the database.
 * The main input is a {@link ComprobanteCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ComprobanteDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ComprobanteQueryService extends QueryService<Comprobante> {

    private static final Logger LOG = LoggerFactory.getLogger(ComprobanteQueryService.class);

    private final ComprobanteRepository comprobanteRepository;

    private final ComprobanteMapper comprobanteMapper;

    public ComprobanteQueryService(ComprobanteRepository comprobanteRepository, ComprobanteMapper comprobanteMapper) {
        this.comprobanteRepository = comprobanteRepository;
        this.comprobanteMapper = comprobanteMapper;
    }

    /**
     * Return a {@link Page} of {@link ComprobanteDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ComprobanteDTO> findByCriteria(ComprobanteCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Comprobante> specification = createSpecification(criteria);
        return comprobanteRepository.findAll(specification, page).map(comprobanteMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ComprobanteCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Comprobante> specification = createSpecification(criteria);
        return comprobanteRepository.count(specification);
    }

    /**
     * Function to convert {@link ComprobanteCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Comprobante> createSpecification(ComprobanteCriteria criteria) {
        Specification<Comprobante> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Comprobante_.id),
                buildStringSpecification(criteria.getSerie(), Comprobante_.serie),
                buildRangeSpecification(criteria.getCorrelativo(), Comprobante_.correlativo),
                buildSpecification(criteria.getTipo(), Comprobante_.tipo),
                buildStringSpecification(criteria.getRucEmisor(), Comprobante_.rucEmisor),
                buildStringSpecification(criteria.getRazonSocialEmisor(), Comprobante_.razonSocialEmisor),
                buildRangeSpecification(criteria.getSubtotal(), Comprobante_.subtotal),
                buildRangeSpecification(criteria.getIgv(), Comprobante_.igv),
                buildRangeSpecification(criteria.getTotal(), Comprobante_.total),
                buildStringSpecification(criteria.getHashSunat(), Comprobante_.hashSunat),
                buildStringSpecification(criteria.getXmlSunat(), Comprobante_.xmlSunat),
                buildSpecification(criteria.getEstadoSunat(), Comprobante_.estadoSunat),
                buildRangeSpecification(criteria.getEmitidoEn(), Comprobante_.emitidoEn),
                buildStringSpecification(criteria.getCreadoPor(), Comprobante_.creadoPor),
                buildRangeSpecification(criteria.getFechaCreacion(), Comprobante_.fechaCreacion),
                buildStringSpecification(criteria.getActualizadoPor(), Comprobante_.actualizadoPor),
                buildRangeSpecification(criteria.getFechaActualizacion(), Comprobante_.fechaActualizacion),
                buildSpecification(criteria.getPedidoId(), root -> root.join(Comprobante_.pedido, JoinType.LEFT).get(Pedido_.id))
            );
        }
        return specification;
    }
}
