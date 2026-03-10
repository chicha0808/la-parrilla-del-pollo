package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.AmbienteDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.Ambiente}.
 */
public interface AmbienteService {
    /**
     * Save a ambiente.
     *
     * @param ambienteDTO the entity to save.
     * @return the persisted entity.
     */
    AmbienteDTO save(AmbienteDTO ambienteDTO);

    /**
     * Updates a ambiente.
     *
     * @param ambienteDTO the entity to update.
     * @return the persisted entity.
     */
    AmbienteDTO update(AmbienteDTO ambienteDTO);

    /**
     * Partially updates a ambiente.
     *
     * @param ambienteDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AmbienteDTO> partialUpdate(AmbienteDTO ambienteDTO);

    /**
     * Get all the ambientes.
     *
     * @return the list of entities.
     */
    List<AmbienteDTO> findAll();

    /**
     * Get the "id" ambiente.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AmbienteDTO> findOne(Long id);

    /**
     * Delete the "id" ambiente.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
