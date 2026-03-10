package com.mycompany.myapp.service;

import com.mycompany.myapp.domain.*; // for static metamodels
import com.mycompany.myapp.domain.TurnoCaja;
import com.mycompany.myapp.repository.TurnoCajaRepository;
import com.mycompany.myapp.service.criteria.TurnoCajaCriteria;
import com.mycompany.myapp.service.dto.TurnoCajaDTO;
import com.mycompany.myapp.service.mapper.TurnoCajaMapper;
import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link TurnoCaja} entities in the database.
 * The main input is a {@link TurnoCajaCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link List} of {@link TurnoCajaDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TurnoCajaQueryService extends QueryService<TurnoCaja> {

    private static final Logger LOG = LoggerFactory.getLogger(TurnoCajaQueryService.class);

    private final TurnoCajaRepository turnoCajaRepository;

    private final TurnoCajaMapper turnoCajaMapper;

    public TurnoCajaQueryService(TurnoCajaRepository turnoCajaRepository, TurnoCajaMapper turnoCajaMapper) {
        this.turnoCajaRepository = turnoCajaRepository;
        this.turnoCajaMapper = turnoCajaMapper;
    }

    /**
     * Return a {@link List} of {@link TurnoCajaDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public List<TurnoCajaDTO> findByCriteria(TurnoCajaCriteria criteria) {
        LOG.debug("find by criteria : {}", criteria);
        final Specification<TurnoCaja> specification = createSpecification(criteria);
        return turnoCajaMapper.toDto(turnoCajaRepository.findAll(specification));
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TurnoCajaCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TurnoCaja> specification = createSpecification(criteria);
        return turnoCajaRepository.count(specification);
    }

    /**
     * Function to convert {@link TurnoCajaCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TurnoCaja> createSpecification(TurnoCajaCriteria criteria) {
        Specification<TurnoCaja> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), TurnoCaja_.id),
                buildRangeSpecification(criteria.getFechaApertura(), TurnoCaja_.fechaApertura),
                buildRangeSpecification(criteria.getMontoApertura(), TurnoCaja_.montoApertura),
                buildRangeSpecification(criteria.getFechaCierre(), TurnoCaja_.fechaCierre),
                buildRangeSpecification(criteria.getMontoEfectivoReal(), TurnoCaja_.montoEfectivoReal),
                buildRangeSpecification(criteria.getMontoEsperado(), TurnoCaja_.montoEsperado),
                buildRangeSpecification(criteria.getDiferencia(), TurnoCaja_.diferencia),
                buildStringSpecification(criteria.getObservaciones(), TurnoCaja_.observaciones),
                buildSpecification(criteria.getEstado(), TurnoCaja_.estado),
                buildStringSpecification(criteria.getCreadoPor(), TurnoCaja_.creadoPor),
                buildRangeSpecification(criteria.getFechaCreacion(), TurnoCaja_.fechaCreacion),
                buildStringSpecification(criteria.getActualizadoPor(), TurnoCaja_.actualizadoPor),
                buildRangeSpecification(criteria.getFechaActualizacion(), TurnoCaja_.fechaActualizacion),
                buildSpecification(criteria.getMovimientosId(), root ->
                    root.join(TurnoCaja_.movimientos, JoinType.LEFT).get(MovimientoCaja_.id)
                ),
                buildSpecification(criteria.getCajeroId(), root -> root.join(TurnoCaja_.cajero, JoinType.LEFT).get(UsuarioSistema_.id))
            );
        }
        return specification;
    }
}
