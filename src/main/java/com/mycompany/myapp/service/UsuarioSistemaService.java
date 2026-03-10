package com.mycompany.myapp.service;

import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.mycompany.myapp.domain.UsuarioSistema}.
 */
public interface UsuarioSistemaService {
    /**
     * Save a usuarioSistema.
     *
     * @param usuarioSistemaDTO the entity to save.
     * @return the persisted entity.
     */
    UsuarioSistemaDTO save(UsuarioSistemaDTO usuarioSistemaDTO);

    /**
     * Updates a usuarioSistema.
     *
     * @param usuarioSistemaDTO the entity to update.
     * @return the persisted entity.
     */
    UsuarioSistemaDTO update(UsuarioSistemaDTO usuarioSistemaDTO);

    /**
     * Partially updates a usuarioSistema.
     *
     * @param usuarioSistemaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<UsuarioSistemaDTO> partialUpdate(UsuarioSistemaDTO usuarioSistemaDTO);

    /**
     * Get all the usuarioSistemas.
     *
     * @return the list of entities.
     */
    List<UsuarioSistemaDTO> findAll();

    /**
     * Get the "id" usuarioSistema.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<UsuarioSistemaDTO> findOne(Long id);

    /**
     * Delete the "id" usuarioSistema.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
