package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.MesaRepository;
import com.mycompany.myapp.service.MesaService;
import com.mycompany.myapp.service.dto.MesaDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.Mesa}.
 */
@RestController
@RequestMapping("/api/mesas")
public class MesaResource {

    private static final Logger LOG = LoggerFactory.getLogger(MesaResource.class);

    private static final String ENTITY_NAME = "mesa";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final MesaService mesaService;

    private final MesaRepository mesaRepository;

    public MesaResource(MesaService mesaService, MesaRepository mesaRepository) {
        this.mesaService = mesaService;
        this.mesaRepository = mesaRepository;
    }

    /**
     * {@code POST  /mesas} : Create a new mesa.
     *
     * @param mesaDTO the mesaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mesaDTO, or with status {@code 400 (Bad Request)} if the mesa has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<MesaDTO> createMesa(@Valid @RequestBody MesaDTO mesaDTO) throws URISyntaxException {
        LOG.debug("REST request to save Mesa : {}", mesaDTO);
        if (mesaDTO.getId() != null) {
            throw new BadRequestAlertException("A new mesa cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mesaDTO = mesaService.save(mesaDTO);
        return ResponseEntity.created(new URI("/api/mesas/" + mesaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, mesaDTO.getId().toString()))
            .body(mesaDTO);
    }

    /**
     * {@code PUT  /mesas/:id} : Updates an existing mesa.
     *
     * @param id the id of the mesaDTO to save.
     * @param mesaDTO the mesaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mesaDTO,
     * or with status {@code 400 (Bad Request)} if the mesaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mesaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<MesaDTO> updateMesa(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MesaDTO mesaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Mesa : {}, {}", id, mesaDTO);
        if (mesaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mesaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mesaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mesaDTO = mesaService.update(mesaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mesaDTO.getId().toString()))
            .body(mesaDTO);
    }

    /**
     * {@code PATCH  /mesas/:id} : Partial updates given fields of an existing mesa, field will ignore if it is null
     *
     * @param id the id of the mesaDTO to save.
     * @param mesaDTO the mesaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mesaDTO,
     * or with status {@code 400 (Bad Request)} if the mesaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mesaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mesaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<MesaDTO> partialUpdateMesa(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MesaDTO mesaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Mesa partially : {}, {}", id, mesaDTO);
        if (mesaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mesaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mesaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MesaDTO> result = mesaService.partialUpdate(mesaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, mesaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /mesas} : get all the mesas.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of mesas in body.
     */
    @GetMapping("")
    public List<MesaDTO> getAllMesas() {
        LOG.debug("REST request to get all Mesas");
        return mesaService.findAll();
    }

    /**
     * {@code GET  /mesas/:id} : get the "id" mesa.
     *
     * @param id the id of the mesaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mesaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MesaDTO> getMesa(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Mesa : {}", id);
        Optional<MesaDTO> mesaDTO = mesaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mesaDTO);
    }

    /**
     * {@code DELETE  /mesas/:id} : delete the "id" mesa.
     *
     * @param id the id of the mesaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMesa(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Mesa : {}", id);
        mesaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
