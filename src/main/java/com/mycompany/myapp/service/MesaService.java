package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.MesaDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.Mesa}.
 */
public interface MesaService {
    /**
     * Save a mesa.
     *
     * @param mesaDTO the entity to save.
     * @return the persisted entity.
     */
    MesaDTO save(MesaDTO mesaDTO);

    /**
     * Updates a mesa.
     *
     * @param mesaDTO the entity to update.
     * @return the persisted entity.
     */
    MesaDTO update(MesaDTO mesaDTO);

    /**
     * Partially updates a mesa.
     *
     * @param mesaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<MesaDTO> partialUpdate(MesaDTO mesaDTO);

    /**
     * Get all the mesas.
     *
     * @return the list of entities.
     */
    List<MesaDTO> findAll();

    /**
     * Get the "id" mesa.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<MesaDTO> findOne(Long id);

    /**
     * Delete the "id" mesa.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
