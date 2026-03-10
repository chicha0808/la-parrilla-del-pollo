package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.ItemComboAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.ItemCombo;
import com.mycompany.myapp.repository.ItemComboRepository;
import com.mycompany.myapp.service.dto.ItemComboDTO;
import com.mycompany.myapp.service.mapper.ItemComboMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link ItemComboResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ItemComboResourceIT {

    private static final Integer DEFAULT_CANTIDAD = 1;
    private static final Integer UPDATED_CANTIDAD = 2;

    private static final String DEFAULT_DESCRIPCION_OPCIONAL = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION_OPCIONAL = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/item-combos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ItemComboRepository itemComboRepository;

    @Autowired
    private ItemComboMapper itemComboMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restItemComboMockMvc;

    private ItemCombo itemCombo;

    private ItemCombo insertedItemCombo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ItemCombo createEntity() {
        return new ItemCombo().cantidad(DEFAULT_CANTIDAD).descripcionOpcional(DEFAULT_DESCRIPCION_OPCIONAL);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ItemCombo createUpdatedEntity() {
        return new ItemCombo().cantidad(UPDATED_CANTIDAD).descripcionOpcional(UPDATED_DESCRIPCION_OPCIONAL);
    }

    @BeforeEach
    void initTest() {
        itemCombo = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedItemCombo != null) {
            itemComboRepository.delete(insertedItemCombo);
            insertedItemCombo = null;
        }
    }

    @Test
    @Transactional
    void createItemCombo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ItemCombo
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);
        var returnedItemComboDTO = om.readValue(
            restItemComboMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(itemComboDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ItemComboDTO.class
        );

        // Validate the ItemCombo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedItemCombo = itemComboMapper.toEntity(returnedItemComboDTO);
        assertItemComboUpdatableFieldsEquals(returnedItemCombo, getPersistedItemCombo(returnedItemCombo));

        insertedItemCombo = returnedItemCombo;
    }

    @Test
    @Transactional
    void createItemComboWithExistingId() throws Exception {
        // Create the ItemCombo with an existing ID
        itemCombo.setId(1L);
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restItemComboMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(itemComboDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCantidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        itemCombo.setCantidad(null);

        // Create the ItemCombo, which fails.
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        restItemComboMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(itemComboDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllItemCombos() throws Exception {
        // Initialize the database
        insertedItemCombo = itemComboRepository.saveAndFlush(itemCombo);

        // Get all the itemComboList
        restItemComboMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(itemCombo.getId().intValue())))
            .andExpect(jsonPath("$.[*].cantidad").value(hasItem(DEFAULT_CANTIDAD)))
            .andExpect(jsonPath("$.[*].descripcionOpcional").value(hasItem(DEFAULT_DESCRIPCION_OPCIONAL)));
    }

    @Test
    @Transactional
    void getItemCombo() throws Exception {
        // Initialize the database
        insertedItemCombo = itemComboRepository.saveAndFlush(itemCombo);

        // Get the itemCombo
        restItemComboMockMvc
            .perform(get(ENTITY_API_URL_ID, itemCombo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(itemCombo.getId().intValue()))
            .andExpect(jsonPath("$.cantidad").value(DEFAULT_CANTIDAD))
            .andExpect(jsonPath("$.descripcionOpcional").value(DEFAULT_DESCRIPCION_OPCIONAL));
    }

    @Test
    @Transactional
    void getNonExistingItemCombo() throws Exception {
        // Get the itemCombo
        restItemComboMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingItemCombo() throws Exception {
        // Initialize the database
        insertedItemCombo = itemComboRepository.saveAndFlush(itemCombo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the itemCombo
        ItemCombo updatedItemCombo = itemComboRepository.findById(itemCombo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedItemCombo are not directly saved in db
        em.detach(updatedItemCombo);
        updatedItemCombo.cantidad(UPDATED_CANTIDAD).descripcionOpcional(UPDATED_DESCRIPCION_OPCIONAL);
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(updatedItemCombo);

        restItemComboMockMvc
            .perform(
                put(ENTITY_API_URL_ID, itemComboDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(itemComboDTO))
            )
            .andExpect(status().isOk());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedItemComboToMatchAllProperties(updatedItemCombo);
    }

    @Test
    @Transactional
    void putNonExistingItemCombo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        itemCombo.setId(longCount.incrementAndGet());

        // Create the ItemCombo
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restItemComboMockMvc
            .perform(
                put(ENTITY_API_URL_ID, itemComboDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(itemComboDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchItemCombo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        itemCombo.setId(longCount.incrementAndGet());

        // Create the ItemCombo
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restItemComboMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(itemComboDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamItemCombo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        itemCombo.setId(longCount.incrementAndGet());

        // Create the ItemCombo
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restItemComboMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(itemComboDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateItemComboWithPatch() throws Exception {
        // Initialize the database
        insertedItemCombo = itemComboRepository.saveAndFlush(itemCombo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the itemCombo using partial update
        ItemCombo partialUpdatedItemCombo = new ItemCombo();
        partialUpdatedItemCombo.setId(itemCombo.getId());

        partialUpdatedItemCombo.cantidad(UPDATED_CANTIDAD);

        restItemComboMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedItemCombo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedItemCombo))
            )
            .andExpect(status().isOk());

        // Validate the ItemCombo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertItemComboUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedItemCombo, itemCombo),
            getPersistedItemCombo(itemCombo)
        );
    }

    @Test
    @Transactional
    void fullUpdateItemComboWithPatch() throws Exception {
        // Initialize the database
        insertedItemCombo = itemComboRepository.saveAndFlush(itemCombo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the itemCombo using partial update
        ItemCombo partialUpdatedItemCombo = new ItemCombo();
        partialUpdatedItemCombo.setId(itemCombo.getId());

        partialUpdatedItemCombo.cantidad(UPDATED_CANTIDAD).descripcionOpcional(UPDATED_DESCRIPCION_OPCIONAL);

        restItemComboMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedItemCombo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedItemCombo))
            )
            .andExpect(status().isOk());

        // Validate the ItemCombo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertItemComboUpdatableFieldsEquals(partialUpdatedItemCombo, getPersistedItemCombo(partialUpdatedItemCombo));
    }

    @Test
    @Transactional
    void patchNonExistingItemCombo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        itemCombo.setId(longCount.incrementAndGet());

        // Create the ItemCombo
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restItemComboMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, itemComboDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(itemComboDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchItemCombo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        itemCombo.setId(longCount.incrementAndGet());

        // Create the ItemCombo
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restItemComboMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(itemComboDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamItemCombo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        itemCombo.setId(longCount.incrementAndGet());

        // Create the ItemCombo
        ItemComboDTO itemComboDTO = itemComboMapper.toDto(itemCombo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restItemComboMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(itemComboDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ItemCombo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteItemCombo() throws Exception {
        // Initialize the database
        insertedItemCombo = itemComboRepository.saveAndFlush(itemCombo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the itemCombo
        restItemComboMockMvc
            .perform(delete(ENTITY_API_URL_ID, itemCombo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return itemComboRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected ItemCombo getPersistedItemCombo(ItemCombo itemCombo) {
        return itemComboRepository.findById(itemCombo.getId()).orElseThrow();
    }

    protected void assertPersistedItemComboToMatchAllProperties(ItemCombo expectedItemCombo) {
        assertItemComboAllPropertiesEquals(expectedItemCombo, getPersistedItemCombo(expectedItemCombo));
    }

    protected void assertPersistedItemComboToMatchUpdatableProperties(ItemCombo expectedItemCombo) {
        assertItemComboAllUpdatablePropertiesEquals(expectedItemCombo, getPersistedItemCombo(expectedItemCombo));
    }
}
