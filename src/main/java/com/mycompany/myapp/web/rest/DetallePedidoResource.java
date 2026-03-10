package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.DetallePedidoRepository;
import com.mycompany.myapp.service.DetallePedidoService;
import com.mycompany.myapp.service.dto.DetallePedidoDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.DetallePedido}.
 */
@RestController
@RequestMapping("/api/detalle-pedidos")
public class DetallePedidoResource {

    private static final Logger LOG = LoggerFactory.getLogger(DetallePedidoResource.class);

    private static final String ENTITY_NAME = "detallePedido";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DetallePedidoService detallePedidoService;

    private final DetallePedidoRepository detallePedidoRepository;

    public DetallePedidoResource(DetallePedidoService detallePedidoService, DetallePedidoRepository detallePedidoRepository) {
        this.detallePedidoService = detallePedidoService;
        this.detallePedidoRepository = detallePedidoRepository;
    }

    /**
     * {@code POST  /detalle-pedidos} : Create a new detallePedido.
     *
     * @param detallePedidoDTO the detallePedidoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new detallePedidoDTO, or with status {@code 400 (Bad Request)} if the detallePedido has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DetallePedidoDTO> createDetallePedido(@Valid @RequestBody DetallePedidoDTO detallePedidoDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save DetallePedido : {}", detallePedidoDTO);
        if (detallePedidoDTO.getId() != null) {
            throw new BadRequestAlertException("A new detallePedido cannot already have an ID", ENTITY_NAME, "idexists");
        }
        detallePedidoDTO = detallePedidoService.save(detallePedidoDTO);
        return ResponseEntity.created(new URI("/api/detalle-pedidos/" + detallePedidoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, detallePedidoDTO.getId().toString()))
            .body(detallePedidoDTO);
    }

    /**
     * {@code PUT  /detalle-pedidos/:id} : Updates an existing detallePedido.
     *
     * @param id the id of the detallePedidoDTO to save.
     * @param detallePedidoDTO the detallePedidoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detallePedidoDTO,
     * or with status {@code 400 (Bad Request)} if the detallePedidoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the detallePedidoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DetallePedidoDTO> updateDetallePedido(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DetallePedidoDTO detallePedidoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DetallePedido : {}, {}", id, detallePedidoDTO);
        if (detallePedidoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detallePedidoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detallePedidoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        detallePedidoDTO = detallePedidoService.update(detallePedidoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, detallePedidoDTO.getId().toString()))
            .body(detallePedidoDTO);
    }

    /**
     * {@code PATCH  /detalle-pedidos/:id} : Partial updates given fields of an existing detallePedido, field will ignore if it is null
     *
     * @param id the id of the detallePedidoDTO to save.
     * @param detallePedidoDTO the detallePedidoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated detallePedidoDTO,
     * or with status {@code 400 (Bad Request)} if the detallePedidoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the detallePedidoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the detallePedidoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DetallePedidoDTO> partialUpdateDetallePedido(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DetallePedidoDTO detallePedidoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DetallePedido partially : {}, {}", id, detallePedidoDTO);
        if (detallePedidoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, detallePedidoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!detallePedidoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DetallePedidoDTO> result = detallePedidoService.partialUpdate(detallePedidoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, detallePedidoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /detalle-pedidos} : get all the detallePedidos.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of detallePedidos in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DetallePedidoDTO>> getAllDetallePedidos(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of DetallePedidos");
        Page<DetallePedidoDTO> page = detallePedidoService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /detalle-pedidos/:id} : get the "id" detallePedido.
     *
     * @param id the id of the detallePedidoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the detallePedidoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DetallePedidoDTO> getDetallePedido(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DetallePedido : {}", id);
        Optional<DetallePedidoDTO> detallePedidoDTO = detallePedidoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(detallePedidoDTO);
    }

    /**
     * {@code DELETE  /detalle-pedidos/:id} : delete the "id" detallePedido.
     *
     * @param id the id of the detallePedidoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetallePedido(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DetallePedido : {}", id);
        detallePedidoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
