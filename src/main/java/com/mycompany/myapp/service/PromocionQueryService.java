package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.Promocion;
import com.mycompany.myapp.repository.PromocionRepository;
import com.mycompany.myapp.service.criteria.PromocionCriteria;
import com.mycompany.myapp.service.dto.PromocionDTO;
import com.mycompany.myapp.service.mapper.PromocionMapper;
import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Promocion} entities in the database.
 * The main input is a {@link PromocionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link PromocionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class PromocionQueryService extends QueryService<Promocion> {

    private static final Logger LOG = LoggerFactory.getLogger(PromocionQueryService.class);

    private final PromocionRepository promocionRepository;

    private final PromocionMapper promocionMapper;

    public PromocionQueryService(PromocionRepository promocionRepository, PromocionMapper promocionMapper) {
        this.promocionRepository = promocionRepository;
        this.promocionMapper = promocionMapper;
    }

    /**
     * Return a {@link List} of {@link PromocionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<PromocionDTO> findByCriteria(PromocionCriteria criteria) {
        LOG.debug("find by criteria : {}", criteria);
        final Specification<Promocion> specification = createSpecification(criteria);
        return promocionMapper.toDto(promocionRepository.findAll(specification));
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(PromocionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Promocion> specification = createSpecification(criteria);
        return promocionRepository.count(specification);
    }

    /**
     * Function to convert {@link PromocionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Promocion> createSpecification(PromocionCriteria criteria) {
        Specification<Promocion> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Promocion_.id),
                buildStringSpecification(criteria.getCodigo(), Promocion_.codigo),
                buildStringSpecification(criteria.getNombre(), Promocion_.nombre),
                buildStringSpecification(criteria.getDescripcion(), Promocion_.descripcion),
                buildSpecification(criteria.getTipoDescuento(), Promocion_.tipoDescuento),
                buildRangeSpecification(criteria.getValorDescuento(), Promocion_.valorDescuento),
                buildRangeSpecification(criteria.getMontoMinimo(), Promocion_.montoMinimo),
                buildRangeSpecification(criteria.getFechaInicio(), Promocion_.fechaInicio),
                buildRangeSpecification(criteria.getFechaFin(), Promocion_.fechaFin),
                buildSpecification(criteria.getSoloParaLlevar(), Promocion_.soloParaLlevar),
                buildSpecification(criteria.getActivo(), Promocion_.activo),
                buildStringSpecification(criteria.getCreadoPor(), Promocion_.creadoPor),
                buildRangeSpecification(criteria.getFechaCreacion(), Promocion_.fechaCreacion),
                buildStringSpecification(criteria.getActualizadoPor(), Promocion_.actualizadoPor),
                buildRangeSpecification(criteria.getFechaActualizacion(), Promocion_.fechaActualizacion),
                buildSpecification(criteria.getPedidosId(), root -> root.join(Promocion_.pedidos, JoinType.LEFT).get(Pedido_.id))
            );
        }
        return specification;
    }
}
