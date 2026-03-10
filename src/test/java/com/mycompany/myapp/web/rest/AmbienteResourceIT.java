package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.AmbienteAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Ambiente;
import com.mycompany.myapp.repository.AmbienteRepository;
import com.mycompany.myapp.service.dto.AmbienteDTO;
import com.mycompany.myapp.service.mapper.AmbienteMapper;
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
 * Integration tests for the {@link AmbienteResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class AmbienteResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/ambientes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AmbienteRepository ambienteRepository;

    @Autowired
    private AmbienteMapper ambienteMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAmbienteMockMvc;

    private Ambiente ambiente;

    private Ambiente insertedAmbiente;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Ambiente createEntity() {
        return new Ambiente().nombre(DEFAULT_NOMBRE).descripcion(DEFAULT_DESCRIPCION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Ambiente createUpdatedEntity() {
        return new Ambiente().nombre(UPDATED_NOMBRE).descripcion(UPDATED_DESCRIPCION);
    }

    @BeforeEach
    void initTest() {
        ambiente = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAmbiente != null) {
            ambienteRepository.delete(insertedAmbiente);
            insertedAmbiente = null;
        }
    }

    @Test
    @Transactional
    void createAmbiente() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Ambiente
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);
        var returnedAmbienteDTO = om.readValue(
            restAmbienteMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ambienteDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AmbienteDTO.class
        );

        // Validate the Ambiente in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAmbiente = ambienteMapper.toEntity(returnedAmbienteDTO);
        assertAmbienteUpdatableFieldsEquals(returnedAmbiente, getPersistedAmbiente(returnedAmbiente));

        insertedAmbiente = returnedAmbiente;
    }

    @Test
    @Transactional
    void createAmbienteWithExistingId() throws Exception {
        // Create the Ambiente with an existing ID
        ambiente.setId(1L);
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAmbienteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ambienteDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ambiente.setNombre(null);

        // Create the Ambiente, which fails.
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        restAmbienteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ambienteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAmbientes() throws Exception {
        // Initialize the database
        insertedAmbiente = ambienteRepository.saveAndFlush(ambiente);

        // Get all the ambienteList
        restAmbienteMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ambiente.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)));
    }

    @Test
    @Transactional
    void getAmbiente() throws Exception {
        // Initialize the database
        insertedAmbiente = ambienteRepository.saveAndFlush(ambiente);

        // Get the ambiente
        restAmbienteMockMvc
            .perform(get(ENTITY_API_URL_ID, ambiente.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ambiente.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION));
    }

    @Test
    @Transactional
    void getNonExistingAmbiente() throws Exception {
        // Get the ambiente
        restAmbienteMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAmbiente() throws Exception {
        // Initialize the database
        insertedAmbiente = ambienteRepository.saveAndFlush(ambiente);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ambiente
        Ambiente updatedAmbiente = ambienteRepository.findById(ambiente.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAmbiente are not directly saved in db
        em.detach(updatedAmbiente);
        updatedAmbiente.nombre(UPDATED_NOMBRE).descripcion(UPDATED_DESCRIPCION);
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(updatedAmbiente);

        restAmbienteMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ambienteDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ambienteDTO))
            )
            .andExpect(status().isOk());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAmbienteToMatchAllProperties(updatedAmbiente);
    }

    @Test
    @Transactional
    void putNonExistingAmbiente() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ambiente.setId(longCount.incrementAndGet());

        // Create the Ambiente
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAmbienteMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ambienteDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ambienteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAmbiente() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ambiente.setId(longCount.incrementAndGet());

        // Create the Ambiente
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmbienteMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ambienteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAmbiente() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ambiente.setId(longCount.incrementAndGet());

        // Create the Ambiente
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmbienteMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ambienteDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAmbienteWithPatch() throws Exception {
        // Initialize the database
        insertedAmbiente = ambienteRepository.saveAndFlush(ambiente);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ambiente using partial update
        Ambiente partialUpdatedAmbiente = new Ambiente();
        partialUpdatedAmbiente.setId(ambiente.getId());

        partialUpdatedAmbiente.descripcion(UPDATED_DESCRIPCION);

        restAmbienteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAmbiente.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAmbiente))
            )
            .andExpect(status().isOk());

        // Validate the Ambiente in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAmbienteUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedAmbiente, ambiente), getPersistedAmbiente(ambiente));
    }

    @Test
    @Transactional
    void fullUpdateAmbienteWithPatch() throws Exception {
        // Initialize the database
        insertedAmbiente = ambienteRepository.saveAndFlush(ambiente);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ambiente using partial update
        Ambiente partialUpdatedAmbiente = new Ambiente();
        partialUpdatedAmbiente.setId(ambiente.getId());

        partialUpdatedAmbiente.nombre(UPDATED_NOMBRE).descripcion(UPDATED_DESCRIPCION);

        restAmbienteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAmbiente.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAmbiente))
            )
            .andExpect(status().isOk());

        // Validate the Ambiente in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAmbienteUpdatableFieldsEquals(partialUpdatedAmbiente, getPersistedAmbiente(partialUpdatedAmbiente));
    }

    @Test
    @Transactional
    void patchNonExistingAmbiente() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ambiente.setId(longCount.incrementAndGet());

        // Create the Ambiente
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAmbienteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ambienteDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ambienteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAmbiente() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ambiente.setId(longCount.incrementAndGet());

        // Create the Ambiente
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmbienteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ambienteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAmbiente() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ambiente.setId(longCount.incrementAndGet());

        // Create the Ambiente
        AmbienteDTO ambienteDTO = ambienteMapper.toDto(ambiente);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAmbienteMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ambienteDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Ambiente in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAmbiente() throws Exception {
        // Initialize the database
        insertedAmbiente = ambienteRepository.saveAndFlush(ambiente);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ambiente
        restAmbienteMockMvc
            .perform(delete(ENTITY_API_URL_ID, ambiente.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ambienteRepository.count();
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

    protected Ambiente getPersistedAmbiente(Ambiente ambiente) {
        return ambienteRepository.findById(ambiente.getId()).orElseThrow();
    }

    protected void assertPersistedAmbienteToMatchAllProperties(Ambiente expectedAmbiente) {
        assertAmbienteAllPropertiesEquals(expectedAmbiente, getPersistedAmbiente(expectedAmbiente));
    }

    protected void assertPersistedAmbienteToMatchUpdatableProperties(Ambiente expectedAmbiente) {
        assertAmbienteAllUpdatablePropertiesEquals(expectedAmbiente, getPersistedAmbiente(expectedAmbiente));
    }
}
