package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.VarianteProductoDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.VarianteProducto}.
 */
public interface VarianteProductoService {
    /**
     * Save a varianteProducto.
     *
     * @param varianteProductoDTO the entity to save.
     * @return the persisted entity.
     */
    VarianteProductoDTO save(VarianteProductoDTO varianteProductoDTO);

    /**
     * Updates a varianteProducto.
     *
     * @param varianteProductoDTO the entity to update.
     * @return the persisted entity.
     */
    VarianteProductoDTO update(VarianteProductoDTO varianteProductoDTO);

    /**
     * Partially updates a varianteProducto.
     *
     * @param varianteProductoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<VarianteProductoDTO> partialUpdate(VarianteProductoDTO varianteProductoDTO);

    /**
     * Get all the varianteProductos.
     *
     * @return the list of entities.
     */
    List<VarianteProductoDTO> findAll();

    /**
     * Get the "id" varianteProducto.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<VarianteProductoDTO> findOne(Long id);

    /**
     * Delete the "id" varianteProducto.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
