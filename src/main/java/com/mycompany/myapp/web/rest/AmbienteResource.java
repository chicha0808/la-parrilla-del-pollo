package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.AmbienteRepository;
import com.mycompany.myapp.service.AmbienteService;
import com.mycompany.myapp.service.dto.AmbienteDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.Ambiente}.
 */
@RestController
@RequestMapping("/api/ambientes")
public class AmbienteResource {

    private static final Logger LOG = LoggerFactory.getLogger(AmbienteResource.class);

    private static final String ENTITY_NAME = "ambiente";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AmbienteService ambienteService;

    private final AmbienteRepository ambienteRepository;

    public AmbienteResource(AmbienteService ambienteService, AmbienteRepository ambienteRepository) {
        this.ambienteService = ambienteService;
        this.ambienteRepository = ambienteRepository;
    }

    /**
     * {@code POST  /ambientes} : Create a new ambiente.
     *
     * @param ambienteDTO the ambienteDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new ambienteDTO, or with status {@code 400 (Bad Request)} if the ambiente has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AmbienteDTO> createAmbiente(@Valid @RequestBody AmbienteDTO ambienteDTO) throws URISyntaxException {
        LOG.debug("REST request to save Ambiente : {}", ambienteDTO);
        if (ambienteDTO.getId() != null) {
            throw new BadRequestAlertException("A new ambiente cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ambienteDTO = ambienteService.save(ambienteDTO);
        return ResponseEntity.created(new URI("/api/ambientes/" + ambienteDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, ambienteDTO.getId().toString()))
            .body(ambienteDTO);
    }

    /**
     * {@code PUT  /ambientes/:id} : Updates an existing ambiente.
     *
     * @param id the id of the ambienteDTO to save.
     * @param ambienteDTO the ambienteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ambienteDTO,
     * or with status {@code 400 (Bad Request)} if the ambienteDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the ambienteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AmbienteDTO> updateAmbiente(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AmbienteDTO ambienteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Ambiente : {}, {}", id, ambienteDTO);
        if (ambienteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ambienteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ambienteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ambienteDTO = ambienteService.update(ambienteDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ambienteDTO.getId().toString()))
            .body(ambienteDTO);
    }

    /**
     * {@code PATCH  /ambientes/:id} : Partial updates given fields of an existing ambiente, field will ignore if it is null
     *
     * @param id the id of the ambienteDTO to save.
     * @param ambienteDTO the ambienteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ambienteDTO,
     * or with status {@code 400 (Bad Request)} if the ambienteDTO is not valid,
     * or with status {@code 404 (Not Found)} if the ambienteDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the ambienteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AmbienteDTO> partialUpdateAmbiente(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AmbienteDTO ambienteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Ambiente partially : {}, {}", id, ambienteDTO);
        if (ambienteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ambienteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ambienteRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AmbienteDTO> result = ambienteService.partialUpdate(ambienteDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, ambienteDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /ambientes} : get all the ambientes.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of ambientes in body.
     */
    @GetMapping("")
    public List<AmbienteDTO> getAllAmbientes() {
        LOG.debug("REST request to get all Ambientes");
        return ambienteService.findAll();
    }

    /**
     * {@code GET  /ambientes/:id} : get the "id" ambiente.
     *
     * @param id the id of the ambienteDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the ambienteDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AmbienteDTO> getAmbiente(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Ambiente : {}", id);
        Optional<AmbienteDTO> ambienteDTO = ambienteService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ambienteDTO);
    }

    /**
     * {@code DELETE  /ambientes/:id} : delete the "id" ambiente.
     *
     * @param id the id of the ambienteDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAmbiente(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Ambiente : {}", id);
        ambienteService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
