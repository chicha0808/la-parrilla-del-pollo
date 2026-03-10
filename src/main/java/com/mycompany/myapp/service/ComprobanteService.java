package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.ComprobanteDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.Comprobante}.
 */
public interface ComprobanteService {
    /**
     * Save a comprobante.
     *
     * @param comprobanteDTO the entity to save.
     * @return the persisted entity.
     */
    ComprobanteDTO save(ComprobanteDTO comprobanteDTO);

    /**
     * Updates a comprobante.
     *
     * @param comprobanteDTO the entity to update.
     * @return the persisted entity.
     */
    ComprobanteDTO update(ComprobanteDTO comprobanteDTO);

    /**
     * Partially updates a comprobante.
     *
     * @param comprobanteDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ComprobanteDTO> partialUpdate(ComprobanteDTO comprobanteDTO);

    /**
     * Get the "id" comprobante.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ComprobanteDTO> findOne(Long id);

    /**
     * Delete the "id" comprobante.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
