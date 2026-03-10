package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.DireccionDeliveryRepository;
import com.mycompany.myapp.service.DireccionDeliveryService;
import com.mycompany.myapp.service.dto.DireccionDeliveryDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.DireccionDelivery}.
 */
@RestController
@RequestMapping("/api/direccion-deliveries")
public class DireccionDeliveryResource {

    private static final Logger LOG = LoggerFactory.getLogger(DireccionDeliveryResource.class);

    private static final String ENTITY_NAME = "direccionDelivery";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DireccionDeliveryService direccionDeliveryService;

    private final DireccionDeliveryRepository direccionDeliveryRepository;

    public DireccionDeliveryResource(
        DireccionDeliveryService direccionDeliveryService,
        DireccionDeliveryRepository direccionDeliveryRepository
    ) {
        this.direccionDeliveryService = direccionDeliveryService;
        this.direccionDeliveryRepository = direccionDeliveryRepository;
    }

    /**
     * {@code POST  /direccion-deliveries} : Create a new direccionDelivery.
     *
     * @param direccionDeliveryDTO the direccionDeliveryDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new direccionDeliveryDTO, or with status {@code 400 (Bad Request)} if the direccionDelivery has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DireccionDeliveryDTO> createDireccionDelivery(@Valid @RequestBody DireccionDeliveryDTO direccionDeliveryDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DireccionDelivery : {}", direccionDeliveryDTO);
        if (direccionDeliveryDTO.getId() != null) {
            throw new BadRequestAlertException("A new direccionDelivery cannot already have an ID", ENTITY_NAME, "idexists");
        }
        direccionDeliveryDTO = direccionDeliveryService.save(direccionDeliveryDTO);
        return ResponseEntity.created(new URI("/api/direccion-deliveries/" + direccionDeliveryDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, direccionDeliveryDTO.getId().toString()))
            .body(direccionDeliveryDTO);
    }

    /**
     * {@code PUT  /direccion-deliveries/:id} : Updates an existing direccionDelivery.
     *
     * @param id the id of the direccionDeliveryDTO to save.
     * @param direccionDeliveryDTO the direccionDeliveryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated direccionDeliveryDTO,
     * or with status {@code 400 (Bad Request)} if the direccionDeliveryDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the direccionDeliveryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DireccionDeliveryDTO> updateDireccionDelivery(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DireccionDeliveryDTO direccionDeliveryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DireccionDelivery : {}, {}", id, direccionDeliveryDTO);
        if (direccionDeliveryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, direccionDeliveryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!direccionDeliveryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        direccionDeliveryDTO = direccionDeliveryService.update(direccionDeliveryDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, direccionDeliveryDTO.getId().toString()))
            .body(direccionDeliveryDTO);
    }

    /**
     * {@code PATCH  /direccion-deliveries/:id} : Partial updates given fields of an existing direccionDelivery, field will ignore if it is null
     *
     * @param id the id of the direccionDeliveryDTO to save.
     * @param direccionDeliveryDTO the direccionDeliveryDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated direccionDeliveryDTO,
     * or with status {@code 400 (Bad Request)} if the direccionDeliveryDTO is not valid,
     * or with status {@code 404 (Not Found)} if the direccionDeliveryDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the direccionDeliveryDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DireccionDeliveryDTO> partialUpdateDireccionDelivery(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DireccionDeliveryDTO direccionDeliveryDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DireccionDelivery partially : {}, {}", id, direccionDeliveryDTO);
        if (direccionDeliveryDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, direccionDeliveryDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!direccionDeliveryRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DireccionDeliveryDTO> result = direccionDeliveryService.partialUpdate(direccionDeliveryDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, direccionDeliveryDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /direccion-deliveries} : get all the direccionDeliveries.
     *
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of direccionDeliveries in body.
     */
    @GetMapping("")
    public List<DireccionDeliveryDTO> getAllDireccionDeliveries(@RequestParam(name = "filter", required = false) String filter) {
        if ("pedido-is-null".equals(filter)) {
            LOG.debug("REST request to get all DireccionDeliverys where pedido is null");
            return direccionDeliveryService.findAllWherePedidoIsNull();
        }
        LOG.debug("REST request to get all DireccionDeliveries");
        return direccionDeliveryService.findAll();
    }

    /**
     * {@code GET  /direccion-deliveries/:id} : get the "id" direccionDelivery.
     *
     * @param id the id of the direccionDeliveryDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the direccionDeliveryDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DireccionDeliveryDTO> getDireccionDelivery(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DireccionDelivery : {}", id);
        Optional<DireccionDeliveryDTO> direccionDeliveryDTO = direccionDeliveryService.findOne(id);
        return ResponseUtil.wrapOrNotFound(direccionDeliveryDTO);
    }

    /**
     * {@code DELETE  /direccion-deliveries/:id} : delete the "id" direccionDelivery.
     *
     * @param id the id of the direccionDeliveryDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDireccionDelivery(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DireccionDelivery : {}", id);
        direccionDeliveryService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
