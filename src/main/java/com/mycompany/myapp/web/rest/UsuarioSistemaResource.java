package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.UsuarioSistemaRepository;
import com.mycompany.myapp.service.UsuarioSistemaService;
import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import com.mycompany.myapp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.UsuarioSistema}.
 */
@RestController
@RequestMapping("/api/usuario-sistemas")
public class UsuarioSistemaResource {

    private static final Logger LOG = LoggerFactory.getLogger(UsuarioSistemaResource.class);

    private static final String ENTITY_NAME = "usuarioSistema";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final UsuarioSistemaService usuarioSistemaService;

    private final UsuarioSistemaRepository usuarioSistemaRepository;

    public UsuarioSistemaResource(UsuarioSistemaService usuarioSistemaService, UsuarioSistemaRepository usuarioSistemaRepository) {
        this.usuarioSistemaService = usuarioSistemaService;
        this.usuarioSistemaRepository = usuarioSistemaRepository;
    }

    /**
     * {@code POST  /usuario-sistemas} : Create a new usuarioSistema.
     *
     * @param usuarioSistemaDTO the usuarioSistemaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new usuarioSistemaDTO, or with status {@code 400 (Bad Request)} if the usuarioSistema has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<UsuarioSistemaDTO> createUsuarioSistema(@Valid @RequestBody UsuarioSistemaDTO usuarioSistemaDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save UsuarioSistema : {}", usuarioSistemaDTO);
        if (usuarioSistemaDTO.getId() != null) {
            throw new BadRequestAlertException("A new usuarioSistema cannot already have an ID", ENTITY_NAME, "idexists");
        }
        usuarioSistemaDTO = usuarioSistemaService.save(usuarioSistemaDTO);
        return ResponseEntity.created(new URI("/api/usuario-sistemas/" + usuarioSistemaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, usuarioSistemaDTO.getId().toString()))
            .body(usuarioSistemaDTO);
    }

    /**
     * {@code PUT  /usuario-sistemas/:id} : Updates an existing usuarioSistema.
     *
     * @param id the id of the usuarioSistemaDTO to save.
     * @param usuarioSistemaDTO the usuarioSistemaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated usuarioSistemaDTO,
     * or with status {@code 400 (Bad Request)} if the usuarioSistemaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the usuarioSistemaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioSistemaDTO> updateUsuarioSistema(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody UsuarioSistemaDTO usuarioSistemaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update UsuarioSistema : {}, {}", id, usuarioSistemaDTO);
        if (usuarioSistemaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, usuarioSistemaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!usuarioSistemaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        usuarioSistemaDTO = usuarioSistemaService.update(usuarioSistemaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, usuarioSistemaDTO.getId().toString()))
            .body(usuarioSistemaDTO);
    }

    /**
     * {@code PATCH  /usuario-sistemas/:id} : Partial updates given fields of an existing usuarioSistema, field will ignore if it is null
     *
     * @param id the id of the usuarioSistemaDTO to save.
     * @param usuarioSistemaDTO the usuarioSistemaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated usuarioSistemaDTO,
     * or with status {@code 400 (Bad Request)} if the usuarioSistemaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the usuarioSistemaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the usuarioSistemaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<UsuarioSistemaDTO> partialUpdateUsuarioSistema(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody UsuarioSistemaDTO usuarioSistemaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update UsuarioSistema partially : {}, {}", id, usuarioSistemaDTO);
        if (usuarioSistemaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, usuarioSistemaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!usuarioSistemaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<UsuarioSistemaDTO> result = usuarioSistemaService.partialUpdate(usuarioSistemaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, usuarioSistemaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /usuario-sistemas} : get all the usuarioSistemas.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of usuarioSistemas in body.
     */
    @GetMapping("")
    public List<UsuarioSistemaDTO> getAllUsuarioSistemas() {
        LOG.debug("REST request to get all UsuarioSistemas");
        return usuarioSistemaService.findAll();
    }

    /**
     * {@code GET  /usuario-sistemas/:id} : get the "id" usuarioSistema.
     *
     * @param id the id of the usuarioSistemaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the usuarioSistemaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioSistemaDTO> getUsuarioSistema(@PathVariable("id") Long id) {
        LOG.debug("REST request to get UsuarioSistema : {}", id);
        Optional<UsuarioSistemaDTO> usuarioSistemaDTO = usuarioSistemaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(usuarioSistemaDTO);
    }

    /**
     * {@code DELETE  /usuario-sistemas/:id} : delete the "id" usuarioSistema.
     *
     * @param id the id of the usuarioSistemaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuarioSistema(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete UsuarioSistema : {}", id);
        usuarioSistemaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
