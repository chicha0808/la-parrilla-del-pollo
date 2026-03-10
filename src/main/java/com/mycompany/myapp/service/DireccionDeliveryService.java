package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.DireccionDeliveryDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.DireccionDelivery}.
 */
public interface DireccionDeliveryService {
    /**
     * Save a direccionDelivery.
     *
     * @param direccionDeliveryDTO the entity to save.
     * @return the persisted entity.
     */
    DireccionDeliveryDTO save(DireccionDeliveryDTO direccionDeliveryDTO);

    /**
     * Updates a direccionDelivery.
     *
     * @param direccionDeliveryDTO the entity to update.
     * @return the persisted entity.
     */
    DireccionDeliveryDTO update(DireccionDeliveryDTO direccionDeliveryDTO);

    /**
     * Partially updates a direccionDelivery.
     *
     * @param direccionDeliveryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DireccionDeliveryDTO> partialUpdate(DireccionDeliveryDTO direccionDeliveryDTO);

    /**
     * Get all the direccionDeliveries.
     *
     * @return the list of entities.
     */
    List<DireccionDeliveryDTO> findAll();

    /**
     * Get all the DireccionDeliveryDTO where Pedido is {@code null}.
     *
     * @return the {@link List} of entities.
     */
    List<DireccionDeliveryDTO> findAllWherePedidoIsNull();

    /**
     * Get the "id" direccionDelivery.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DireccionDeliveryDTO> findOne(Long id);

    /**
     * Delete the "id" direccionDelivery.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
