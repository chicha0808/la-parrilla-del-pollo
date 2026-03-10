package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.TurnoCajaDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.TurnoCaja}.
 */
public interface TurnoCajaService {
    /**
     * Save a turnoCaja.
     *
     * @param turnoCajaDTO the entity to save.
     * @return the persisted entity.
     */
    TurnoCajaDTO save(TurnoCajaDTO turnoCajaDTO);

    /**
     * Updates a turnoCaja.
     *
     * @param turnoCajaDTO the entity to update.
     * @return the persisted entity.
     */
    TurnoCajaDTO update(TurnoCajaDTO turnoCajaDTO);

    /**
     * Partially updates a turnoCaja.
     *
     * @param turnoCajaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TurnoCajaDTO> partialUpdate(TurnoCajaDTO turnoCajaDTO);

    /**
     * Get the "id" turnoCaja.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TurnoCajaDTO> findOne(Long id);

    /**
     * Delete the "id" turnoCaja.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
