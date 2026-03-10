package com.mycompany.myapp.web.rest;

import com.mycompany.myapp.repository.ItemComboRepository;
import com.mycompany.myapp.service.ItemComboService;
import com.mycompany.myapp.service.dto.ItemComboDTO;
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
 * REST controller for managing {@link com.mycompany.myapp.domain.ItemCombo}.
 */
@RestController
@RequestMapping("/api/item-combos")
public class ItemComboResource {

    private static final Logger LOG = LoggerFactory.getLogger(ItemComboResource.class);

    private static final String ENTITY_NAME = "itemCombo";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ItemComboService itemComboService;

    private final ItemComboRepository itemComboRepository;

    public ItemComboResource(ItemComboService itemComboService, ItemComboRepository itemComboRepository) {
        this.itemComboService = itemComboService;
        this.itemComboRepository = itemComboRepository;
    }

    /**
     * {@code POST  /item-combos} : Create a new itemCombo.
     *
     * @param itemComboDTO the itemComboDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new itemComboDTO, or with status {@code 400 (Bad Request)} if the itemCombo has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ItemComboDTO> createItemCombo(@Valid @RequestBody ItemComboDTO itemComboDTO) throws URISyntaxException {
        LOG.debug("REST request to save ItemCombo : {}", itemComboDTO);
        if (itemComboDTO.getId() != null) {
            throw new BadRequestAlertException("A new itemCombo cannot already have an ID", ENTITY_NAME, "idexists");
        }
        itemComboDTO = itemComboService.save(itemComboDTO);
        return ResponseEntity.created(new URI("/api/item-combos/" + itemComboDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, itemComboDTO.getId().toString()))
            .body(itemComboDTO);
    }

    /**
     * {@code PUT  /item-combos/:id} : Updates an existing itemCombo.
     *
     * @param id the id of the itemComboDTO to save.
     * @param itemComboDTO the itemComboDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated itemComboDTO,
     * or with status {@code 400 (Bad Request)} if the itemComboDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the itemComboDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ItemComboDTO> updateItemCombo(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ItemComboDTO itemComboDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ItemCombo : {}, {}", id, itemComboDTO);
        if (itemComboDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, itemComboDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!itemComboRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        itemComboDTO = itemComboService.update(itemComboDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, itemComboDTO.getId().toString()))
            .body(itemComboDTO);
    }

    /**
     * {@code PATCH  /item-combos/:id} : Partial updates given fields of an existing itemCombo, field will ignore if it is null
     *
     * @param id the id of the itemComboDTO to save.
     * @param itemComboDTO the itemComboDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated itemComboDTO,
     * or with status {@code 400 (Bad Request)} if the itemComboDTO is not valid,
     * or with status {@code 404 (Not Found)} if the itemComboDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the itemComboDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ItemComboDTO> partialUpdateItemCombo(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ItemComboDTO itemComboDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ItemCombo partially : {}, {}", id, itemComboDTO);
        if (itemComboDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, itemComboDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!itemComboRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ItemComboDTO> result = itemComboService.partialUpdate(itemComboDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, itemComboDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /item-combos} : get all the itemCombos.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of itemCombos in body.
     */
    @GetMapping("")
    public List<ItemComboDTO> getAllItemCombos() {
        LOG.debug("REST request to get all ItemCombos");
        return itemComboService.findAll();
    }

    /**
     * {@code GET  /item-combos/:id} : get the "id" itemCombo.
     *
     * @param id the id of the itemComboDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the itemComboDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ItemComboDTO> getItemCombo(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ItemCombo : {}", id);
        Optional<ItemComboDTO> itemComboDTO = itemComboService.findOne(id);
        return ResponseUtil.wrapOrNotFound(itemComboDTO);
    }

    /**
     * {@code DELETE  /item-combos/:id} : delete the "id" itemCombo.
     *
     * @param id the id of the itemComboDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItemCombo(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ItemCombo : {}", id);
        itemComboService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
