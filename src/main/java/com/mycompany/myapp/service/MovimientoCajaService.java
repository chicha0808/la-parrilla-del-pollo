package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.MovimientoCajaDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.MovimientoCaja}.
 */
public interface MovimientoCajaService {
    /**
     * Save a movimientoCaja.
     *
     * @param movimientoCajaDTO the entity to save.
     * @return the persisted entity.
     */
    MovimientoCajaDTO save(MovimientoCajaDTO movimientoCajaDTO);

    /**
     * Updates a movimientoCaja.
     *
     * @param movimientoCajaDTO the entity to update.
     * @return the persisted entity.
     */
    MovimientoCajaDTO update(MovimientoCajaDTO movimientoCajaDTO);

    /**
     * Partially updates a movimientoCaja.
     *
     * @param movimientoCajaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MovimientoCajaDTO> partialUpdate(MovimientoCajaDTO movimientoCajaDTO);

    /**
     * Get the "id" movimientoCaja.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MovimientoCajaDTO> findOne(Long id);

    /**
     * Delete the "id" movimientoCaja.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
