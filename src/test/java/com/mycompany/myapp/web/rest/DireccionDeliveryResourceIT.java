package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.DireccionDeliveryAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.DireccionDelivery;
import com.mycompany.myapp.repository.DireccionDeliveryRepository;
import com.mycompany.myapp.service.dto.DireccionDeliveryDTO;
import com.mycompany.myapp.service.mapper.DireccionDeliveryMapper;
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
 * Integration tests for the {@link DireccionDeliveryResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DireccionDeliveryResourceIT {

    private static final String DEFAULT_DIRECCION = "AAAAAAAAAA";
    private static final String UPDATED_DIRECCION = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCIA = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCIA = "BBBBBBBBBB";

    private static final String DEFAULT_DISTRITO = "AAAAAAAAAA";
    private static final String UPDATED_DISTRITO = "BBBBBBBBBB";

    private static final String DEFAULT_TELEFONO = "AAAAAAAAAA";
    private static final String UPDATED_TELEFONO = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE_RECEPTOR = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_RECEPTOR = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/direccion-deliveries";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DireccionDeliveryRepository direccionDeliveryRepository;

    @Autowired
    private DireccionDeliveryMapper direccionDeliveryMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDireccionDeliveryMockMvc;

    private DireccionDelivery direccionDelivery;

    private DireccionDelivery insertedDireccionDelivery;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DireccionDelivery createEntity() {
        return new DireccionDelivery()
            .direccion(DEFAULT_DIRECCION)
            .referencia(DEFAULT_REFERENCIA)
            .distrito(DEFAULT_DISTRITO)
            .telefono(DEFAULT_TELEFONO)
            .nombreReceptor(DEFAULT_NOMBRE_RECEPTOR);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DireccionDelivery createUpdatedEntity() {
        return new DireccionDelivery()
            .direccion(UPDATED_DIRECCION)
            .referencia(UPDATED_REFERENCIA)
            .distrito(UPDATED_DISTRITO)
            .telefono(UPDATED_TELEFONO)
            .nombreReceptor(UPDATED_NOMBRE_RECEPTOR);
    }

    @BeforeEach
    void initTest() {
        direccionDelivery = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDireccionDelivery != null) {
            direccionDeliveryRepository.delete(insertedDireccionDelivery);
            insertedDireccionDelivery = null;
        }
    }

    @Test
    @Transactional
    void createDireccionDelivery() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DireccionDelivery
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);
        var returnedDireccionDeliveryDTO = om.readValue(
            restDireccionDeliveryMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(direccionDeliveryDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DireccionDeliveryDTO.class
        );

        // Validate the DireccionDelivery in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDireccionDelivery = direccionDeliveryMapper.toEntity(returnedDireccionDeliveryDTO);
        assertDireccionDeliveryUpdatableFieldsEquals(returnedDireccionDelivery, getPersistedDireccionDelivery(returnedDireccionDelivery));

        insertedDireccionDelivery = returnedDireccionDelivery;
    }

    @Test
    @Transactional
    void createDireccionDeliveryWithExistingId() throws Exception {
        // Create the DireccionDelivery with an existing ID
        direccionDelivery.setId(1L);
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDireccionDeliveryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(direccionDeliveryDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDireccionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        direccionDelivery.setDireccion(null);

        // Create the DireccionDelivery, which fails.
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        restDireccionDeliveryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(direccionDeliveryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTelefonoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        direccionDelivery.setTelefono(null);

        // Create the DireccionDelivery, which fails.
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        restDireccionDeliveryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(direccionDeliveryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNombreReceptorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        direccionDelivery.setNombreReceptor(null);

        // Create the DireccionDelivery, which fails.
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        restDireccionDeliveryMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(direccionDeliveryDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDireccionDeliveries() throws Exception {
        // Initialize the database
        insertedDireccionDelivery = direccionDeliveryRepository.saveAndFlush(direccionDelivery);

        // Get all the direccionDeliveryList
        restDireccionDeliveryMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(direccionDelivery.getId().intValue())))
            .andExpect(jsonPath("$.[*].direccion").value(hasItem(DEFAULT_DIRECCION)))
            .andExpect(jsonPath("$.[*].referencia").value(hasItem(DEFAULT_REFERENCIA)))
            .andExpect(jsonPath("$.[*].distrito").value(hasItem(DEFAULT_DISTRITO)))
            .andExpect(jsonPath("$.[*].telefono").value(hasItem(DEFAULT_TELEFONO)))
            .andExpect(jsonPath("$.[*].nombreReceptor").value(hasItem(DEFAULT_NOMBRE_RECEPTOR)));
    }

    @Test
    @Transactional
    void getDireccionDelivery() throws Exception {
        // Initialize the database
        insertedDireccionDelivery = direccionDeliveryRepository.saveAndFlush(direccionDelivery);

        // Get the direccionDelivery
        restDireccionDeliveryMockMvc
            .perform(get(ENTITY_API_URL_ID, direccionDelivery.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(direccionDelivery.getId().intValue()))
            .andExpect(jsonPath("$.direccion").value(DEFAULT_DIRECCION))
            .andExpect(jsonPath("$.referencia").value(DEFAULT_REFERENCIA))
            .andExpect(jsonPath("$.distrito").value(DEFAULT_DISTRITO))
            .andExpect(jsonPath("$.telefono").value(DEFAULT_TELEFONO))
            .andExpect(jsonPath("$.nombreReceptor").value(DEFAULT_NOMBRE_RECEPTOR));
    }

    @Test
    @Transactional
    void getNonExistingDireccionDelivery() throws Exception {
        // Get the direccionDelivery
        restDireccionDeliveryMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDireccionDelivery() throws Exception {
        // Initialize the database
        insertedDireccionDelivery = direccionDeliveryRepository.saveAndFlush(direccionDelivery);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the direccionDelivery
        DireccionDelivery updatedDireccionDelivery = direccionDeliveryRepository.findById(direccionDelivery.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDireccionDelivery are not directly saved in db
        em.detach(updatedDireccionDelivery);
        updatedDireccionDelivery
            .direccion(UPDATED_DIRECCION)
            .referencia(UPDATED_REFERENCIA)
            .distrito(UPDATED_DISTRITO)
            .telefono(UPDATED_TELEFONO)
            .nombreReceptor(UPDATED_NOMBRE_RECEPTOR);
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(updatedDireccionDelivery);

        restDireccionDeliveryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, direccionDeliveryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(direccionDeliveryDTO))
            )
            .andExpect(status().isOk());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDireccionDeliveryToMatchAllProperties(updatedDireccionDelivery);
    }

    @Test
    @Transactional
    void putNonExistingDireccionDelivery() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        direccionDelivery.setId(longCount.incrementAndGet());

        // Create the DireccionDelivery
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDireccionDeliveryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, direccionDeliveryDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(direccionDeliveryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDireccionDelivery() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        direccionDelivery.setId(longCount.incrementAndGet());

        // Create the DireccionDelivery
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDireccionDeliveryMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(direccionDeliveryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDireccionDelivery() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        direccionDelivery.setId(longCount.incrementAndGet());

        // Create the DireccionDelivery
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDireccionDeliveryMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(direccionDeliveryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDireccionDeliveryWithPatch() throws Exception {
        // Initialize the database
        insertedDireccionDelivery = direccionDeliveryRepository.saveAndFlush(direccionDelivery);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the direccionDelivery using partial update
        DireccionDelivery partialUpdatedDireccionDelivery = new DireccionDelivery();
        partialUpdatedDireccionDelivery.setId(direccionDelivery.getId());

        partialUpdatedDireccionDelivery.telefono(UPDATED_TELEFONO);

        restDireccionDeliveryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDireccionDelivery.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDireccionDelivery))
            )
            .andExpect(status().isOk());

        // Validate the DireccionDelivery in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDireccionDeliveryUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDireccionDelivery, direccionDelivery),
            getPersistedDireccionDelivery(direccionDelivery)
        );
    }

    @Test
    @Transactional
    void fullUpdateDireccionDeliveryWithPatch() throws Exception {
        // Initialize the database
        insertedDireccionDelivery = direccionDeliveryRepository.saveAndFlush(direccionDelivery);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the direccionDelivery using partial update
        DireccionDelivery partialUpdatedDireccionDelivery = new DireccionDelivery();
        partialUpdatedDireccionDelivery.setId(direccionDelivery.getId());

        partialUpdatedDireccionDelivery
            .direccion(UPDATED_DIRECCION)
            .referencia(UPDATED_REFERENCIA)
            .distrito(UPDATED_DISTRITO)
            .telefono(UPDATED_TELEFONO)
            .nombreReceptor(UPDATED_NOMBRE_RECEPTOR);

        restDireccionDeliveryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDireccionDelivery.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDireccionDelivery))
            )
            .andExpect(status().isOk());

        // Validate the DireccionDelivery in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDireccionDeliveryUpdatableFieldsEquals(
            partialUpdatedDireccionDelivery,
            getPersistedDireccionDelivery(partialUpdatedDireccionDelivery)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDireccionDelivery() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        direccionDelivery.setId(longCount.incrementAndGet());

        // Create the DireccionDelivery
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDireccionDeliveryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, direccionDeliveryDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(direccionDeliveryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDireccionDelivery() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        direccionDelivery.setId(longCount.incrementAndGet());

        // Create the DireccionDelivery
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDireccionDeliveryMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(direccionDeliveryDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDireccionDelivery() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        direccionDelivery.setId(longCount.incrementAndGet());

        // Create the DireccionDelivery
        DireccionDeliveryDTO direccionDeliveryDTO = direccionDeliveryMapper.toDto(direccionDelivery);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDireccionDeliveryMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(direccionDeliveryDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DireccionDelivery in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDireccionDelivery() throws Exception {
        // Initialize the database
        insertedDireccionDelivery = direccionDeliveryRepository.saveAndFlush(direccionDelivery);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the direccionDelivery
        restDireccionDeliveryMockMvc
            .perform(delete(ENTITY_API_URL_ID, direccionDelivery.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return direccionDeliveryRepository.count();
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

    protected DireccionDelivery getPersistedDireccionDelivery(DireccionDelivery direccionDelivery) {
        return direccionDeliveryRepository.findById(direccionDelivery.getId()).orElseThrow();
    }

    protected void assertPersistedDireccionDeliveryToMatchAllProperties(DireccionDelivery expectedDireccionDelivery) {
        assertDireccionDeliveryAllPropertiesEquals(expectedDireccionDelivery, getPersistedDireccionDelivery(expectedDireccionDelivery));
    }

    protected void assertPersistedDireccionDeliveryToMatchUpdatableProperties(DireccionDelivery expectedDireccionDelivery) {
        assertDireccionDeliveryAllUpdatablePropertiesEquals(
            expectedDireccionDelivery,
            getPersistedDireccionDelivery(expectedDireccionDelivery)
        );
    }
}
