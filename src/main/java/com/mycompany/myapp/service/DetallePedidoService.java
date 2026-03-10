package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.DetallePedidoDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.DetallePedido}.
 */
public interface DetallePedidoService {
    /**
     * Save a detallePedido.
     *
     * @param detallePedidoDTO the entity to save.
     * @return the persisted entity.
     */
    DetallePedidoDTO save(DetallePedidoDTO detallePedidoDTO);

    /**
     * Updates a detallePedido.
     *
     * @param detallePedidoDTO the entity to update.
     * @return the persisted entity.
     */
    DetallePedidoDTO update(DetallePedidoDTO detallePedidoDTO);

    /**
     * Partially updates a detallePedido.
     *
     * @param detallePedidoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DetallePedidoDTO> partialUpdate(DetallePedidoDTO detallePedidoDTO);

    /**
     * Get all the detallePedidos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DetallePedidoDTO> findAll(Pageable pageable);

    /**
     * Get the "id" detallePedido.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DetallePedidoDTO> findOne(Long id);

    /**
     * Delete the "id" detallePedido.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
