package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.TurnoCajaRepository;
import com.mycompany.myapp.service.TurnoCajaQueryService;
import com.mycompany.myapp.service.TurnoCajaService;
import com.mycompany.myapp.service.criteria.TurnoCajaCriteria;
import com.mycompany.myapp.service.dto.TurnoCajaDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.TurnoCaja}.
 */
@RestController
@RequestMapping("/api/turno-cajas")
public class TurnoCajaResource {

    private static final Logger LOG = LoggerFactory.getLogger(TurnoCajaResource.class);

    private static final String ENTITY_NAME = "turnoCaja";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TurnoCajaService turnoCajaService;

    private final TurnoCajaRepository turnoCajaRepository;

    private final TurnoCajaQueryService turnoCajaQueryService;

    public TurnoCajaResource(
        TurnoCajaService turnoCajaService,
        TurnoCajaRepository turnoCajaRepository,
        TurnoCajaQueryService turnoCajaQueryService
    ) {
        this.turnoCajaService = turnoCajaService;
        this.turnoCajaRepository = turnoCajaRepository;
        this.turnoCajaQueryService = turnoCajaQueryService;
    }

    /**
     * {@code POST  /turno-cajas} : Create a new turnoCaja.
     *
     * @param turnoCajaDTO the turnoCajaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new turnoCajaDTO, or with status {@code 400 (Bad Request)} if the turnoCaja has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TurnoCajaDTO> createTurnoCaja(@Valid @RequestBody TurnoCajaDTO turnoCajaDTO) throws URISyntaxException {
        LOG.debug("REST request to save TurnoCaja : {}", turnoCajaDTO);
        if (turnoCajaDTO.getId() != null) {
            throw new BadRequestAlertException("A new turnoCaja cannot already have an ID", ENTITY_NAME, "idexists");
        }
        turnoCajaDTO = turnoCajaService.save(turnoCajaDTO);
        return ResponseEntity.created(new URI("/api/turno-cajas/" + turnoCajaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, turnoCajaDTO.getId().toString()))
            .body(turnoCajaDTO);
    }

    /**
     * {@code PUT  /turno-cajas/:id} : Updates an existing turnoCaja.
     *
     * @param id the id of the turnoCajaDTO to save.
     * @param turnoCajaDTO the turnoCajaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated turnoCajaDTO,
     * or with status {@code 400 (Bad Request)} if the turnoCajaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the turnoCajaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TurnoCajaDTO> updateTurnoCaja(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TurnoCajaDTO turnoCajaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TurnoCaja : {}, {}", id, turnoCajaDTO);
        if (turnoCajaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, turnoCajaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!turnoCajaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        turnoCajaDTO = turnoCajaService.update(turnoCajaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, turnoCajaDTO.getId().toString()))
            .body(turnoCajaDTO);
    }

    /**
     * {@code PATCH  /turno-cajas/:id} : Partial updates given fields of an existing turnoCaja, field will ignore if it is null
     *
     * @param id the id of the turnoCajaDTO to save.
     * @param turnoCajaDTO the turnoCajaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated turnoCajaDTO,
     * or with status {@code 400 (Bad Request)} if the turnoCajaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the turnoCajaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the turnoCajaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TurnoCajaDTO> partialUpdateTurnoCaja(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TurnoCajaDTO turnoCajaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TurnoCaja partially : {}, {}", id, turnoCajaDTO);
        if (turnoCajaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, turnoCajaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!turnoCajaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TurnoCajaDTO> result = turnoCajaService.partialUpdate(turnoCajaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, turnoCajaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /turno-cajas} : get all the turnoCajas.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of turnoCajas in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TurnoCajaDTO>> getAllTurnoCajas(TurnoCajaCriteria criteria) {
        LOG.debug("REST request to get TurnoCajas by criteria: {}", criteria);

        List<TurnoCajaDTO> entityList = turnoCajaQueryService.findByCriteria(criteria);
        return ResponseEntity.ok().body(entityList);
    }

    /**
     * {@code GET  /turno-cajas/count} : count all the turnoCajas.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTurnoCajas(TurnoCajaCriteria criteria) {
        LOG.debug("REST request to count TurnoCajas by criteria: {}", criteria);
        return ResponseEntity.ok().body(turnoCajaQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /turno-cajas/:id} : get the "id" turnoCaja.
     *
     * @param id the id of the turnoCajaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the turnoCajaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TurnoCajaDTO> getTurnoCaja(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TurnoCaja : {}", id);
        Optional<TurnoCajaDTO> turnoCajaDTO = turnoCajaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(turnoCajaDTO);
    }

    /**
     * {@code DELETE  /turno-cajas/:id} : delete the "id" turnoCaja.
     *
     * @param id the id of the turnoCajaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTurnoCaja(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TurnoCaja : {}", id);
        turnoCajaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
