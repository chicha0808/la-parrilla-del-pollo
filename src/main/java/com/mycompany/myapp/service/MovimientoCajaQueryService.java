package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.MovimientoCaja;
import com.mycompany.myapp.repository.MovimientoCajaRepository;
import com.mycompany.myapp.service.criteria.MovimientoCajaCriteria;
import com.mycompany.myapp.service.dto.MovimientoCajaDTO;
import com.mycompany.myapp.service.mapper.MovimientoCajaMapper;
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
 * Service for executing complex queries for {@link MovimientoCaja} entities in the database.
 * The main input is a {@link MovimientoCajaCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link MovimientoCajaDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class MovimientoCajaQueryService extends QueryService<MovimientoCaja> {

    private static final Logger LOG = LoggerFactory.getLogger(MovimientoCajaQueryService.class);

    private final MovimientoCajaRepository movimientoCajaRepository;

    private final MovimientoCajaMapper movimientoCajaMapper;

    public MovimientoCajaQueryService(MovimientoCajaRepository movimientoCajaRepository, MovimientoCajaMapper movimientoCajaMapper) {
        this.movimientoCajaRepository = movimientoCajaRepository;
        this.movimientoCajaMapper = movimientoCajaMapper;
    }

    /**
     * Return a {@link Page} of {@link MovimientoCajaDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<MovimientoCajaDTO> findByCriteria(MovimientoCajaCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<MovimientoCaja> specification = createSpecification(criteria);
        return movimientoCajaRepository.findAll(specification, page).map(movimientoCajaMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(MovimientoCajaCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<MovimientoCaja> specification = createSpecification(criteria);
        return movimientoCajaRepository.count(specification);
    }

    /**
     * Function to convert {@link MovimientoCajaCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<MovimientoCaja> createSpecification(MovimientoCajaCriteria criteria) {
        Specification<MovimientoCaja> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), MovimientoCaja_.id),
                buildSpecification(criteria.getTipo(), MovimientoCaja_.tipo),
                buildRangeSpecification(criteria.getMonto(), MovimientoCaja_.monto),
                buildStringSpecification(criteria.getDescripcion(), MovimientoCaja_.descripcion),
                buildRangeSpecification(criteria.getFechaHora(), MovimientoCaja_.fechaHora),
                buildStringSpecification(criteria.getComprobante(), MovimientoCaja_.comprobante),
                buildStringSpecification(criteria.getCreadoPor(), MovimientoCaja_.creadoPor),
                buildRangeSpecification(criteria.getFechaCreacion(), MovimientoCaja_.fechaCreacion),
                buildStringSpecification(criteria.getActualizadoPor(), MovimientoCaja_.actualizadoPor),
                buildRangeSpecification(criteria.getFechaActualizacion(), MovimientoCaja_.fechaActualizacion),
                buildSpecification(criteria.getCajeroId(), root -> root.join(MovimientoCaja_.cajero, JoinType.LEFT).get(UsuarioSistema_.id)
                ),
                buildSpecification(criteria.getTurnoCajaId(), root -> root.join(MovimientoCaja_.turnoCaja, JoinType.LEFT).get(TurnoCaja_.id)
                )
            );
        }
        return specification;
    }
}
