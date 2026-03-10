package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.InsumoDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.Insumo}.
 */
public interface InsumoService {
    /**
     * Save a insumo.
     *
     * @param insumoDTO the entity to save.
     * @return the persisted entity.
     */
    InsumoDTO save(InsumoDTO insumoDTO);

    /**
     * Updates a insumo.
     *
     * @param insumoDTO the entity to update.
     * @return the persisted entity.
     */
    InsumoDTO update(InsumoDTO insumoDTO);

    /**
     * Partially updates a insumo.
     *
     * @param insumoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<InsumoDTO> partialUpdate(InsumoDTO insumoDTO);

    /**
     * Get all the insumos.
     *
     * @return the list of entities.
     */
    List<InsumoDTO> findAll();

    /**
     * Get the "id" insumo.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<InsumoDTO> findOne(Long id);

    /**
     * Delete the "id" insumo.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
