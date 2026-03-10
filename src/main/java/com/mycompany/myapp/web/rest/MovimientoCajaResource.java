package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.MovimientoCajaRepository;
import com.mycompany.myapp.service.MovimientoCajaQueryService;
import com.mycompany.myapp.service.MovimientoCajaService;
import com.mycompany.myapp.service.criteria.MovimientoCajaCriteria;
import com.mycompany.myapp.service.dto.MovimientoCajaDTO;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.myapp.domain.MovimientoCaja}.
 */
@RestController
@RequestMapping("/api/movimiento-cajas")
public class MovimientoCajaResource {

    private static final Logger LOG = LoggerFactory.getLogger(MovimientoCajaResource.class);

    private static final String ENTITY_NAME = "movimientoCaja";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final MovimientoCajaService movimientoCajaService;

    private final MovimientoCajaRepository movimientoCajaRepository;

    private final MovimientoCajaQueryService movimientoCajaQueryService;

    public MovimientoCajaResource(
        MovimientoCajaService movimientoCajaService,
        MovimientoCajaRepository movimientoCajaRepository,
        MovimientoCajaQueryService movimientoCajaQueryService
    ) {
        this.movimientoCajaService = movimientoCajaService;
        this.movimientoCajaRepository = movimientoCajaRepository;
        this.movimientoCajaQueryService = movimientoCajaQueryService;
    }

    /**
     * {@code POST  /movimiento-cajas} : Create a new movimientoCaja.
     *
     * @param movimientoCajaDTO the movimientoCajaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new movimientoCajaDTO, or with status {@code 400 (Bad Request)} if the movimientoCaja has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MovimientoCajaDTO> createMovimientoCaja(@Valid @RequestBody MovimientoCajaDTO movimientoCajaDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MovimientoCaja : {}", movimientoCajaDTO);
        if (movimientoCajaDTO.getId() != null) {
            throw new BadRequestAlertException("A new movimientoCaja cannot already have an ID", ENTITY_NAME, "idexists");
        }
        movimientoCajaDTO = movimientoCajaService.save(movimientoCajaDTO);
        return ResponseEntity.created(new URI("/api/movimiento-cajas/" + movimientoCajaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, movimientoCajaDTO.getId().toString()))
            .body(movimientoCajaDTO);
    }

    /**
     * {@code PUT  /movimiento-cajas/:id} : Updates an existing movimientoCaja.
     *
     * @param id the id of the movimientoCajaDTO to save.
     * @param movimientoCajaDTO the movimientoCajaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated movimientoCajaDTO,
     * or with status {@code 400 (Bad Request)} if the movimientoCajaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the movimientoCajaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MovimientoCajaDTO> updateMovimientoCaja(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MovimientoCajaDTO movimientoCajaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MovimientoCaja : {}, {}", id, movimientoCajaDTO);
        if (movimientoCajaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, movimientoCajaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!movimientoCajaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        movimientoCajaDTO = movimientoCajaService.update(movimientoCajaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, movimientoCajaDTO.getId().toString()))
            .body(movimientoCajaDTO);
    }

    /**
     * {@code PATCH  /movimiento-cajas/:id} : Partial updates given fields of an existing movimientoCaja, field will ignore if it is null
     *
     * @param id the id of the movimientoCajaDTO to save.
     * @param movimientoCajaDTO the movimientoCajaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated movimientoCajaDTO,
     * or with status {@code 400 (Bad Request)} if the movimientoCajaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the movimientoCajaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the movimientoCajaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MovimientoCajaDTO> partialUpdateMovimientoCaja(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MovimientoCajaDTO movimientoCajaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update MovimientoCaja partially : {}, {}", id, movimientoCajaDTO);
        if (movimientoCajaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, movimientoCajaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!movimientoCajaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MovimientoCajaDTO> result = movimientoCajaService.partialUpdate(movimientoCajaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, movimientoCajaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /movimiento-cajas} : get all the movimientoCajas.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of movimientoCajas in body.
     */
    @GetMapping("")
    public ResponseEntity<List<MovimientoCajaDTO>> getAllMovimientoCajas(
        MovimientoCajaCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get MovimientoCajas by criteria: {}", criteria);

        Page<MovimientoCajaDTO> page = movimientoCajaQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /movimiento-cajas/count} : count all the movimientoCajas.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countMovimientoCajas(MovimientoCajaCriteria criteria) {
        LOG.debug("REST request to count MovimientoCajas by criteria: {}", criteria);
        return ResponseEntity.ok().body(movimientoCajaQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /movimiento-cajas/:id} : get the "id" movimientoCaja.
     *
     * @param id the id of the movimientoCajaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the movimientoCajaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MovimientoCajaDTO> getMovimientoCaja(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MovimientoCaja : {}", id);
        Optional<MovimientoCajaDTO> movimientoCajaDTO = movimientoCajaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(movimientoCajaDTO);
    }

    /**
     * {@code DELETE  /movimiento-cajas/:id} : delete the "id" movimientoCaja.
     *
     * @param id the id of the movimientoCajaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovimientoCaja(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MovimientoCaja : {}", id);
        movimientoCajaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
