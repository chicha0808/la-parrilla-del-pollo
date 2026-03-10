package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.MesaAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Mesa;
import com.mycompany.myapp.domain.enumeration.EstadoMesa;
import com.mycompany.myapp.repository.MesaRepository;
import com.mycompany.myapp.service.dto.MesaDTO;
import com.mycompany.myapp.service.mapper.MesaMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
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
 * Integration tests for the {@link MesaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MesaResourceIT {

    private static final Integer DEFAULT_NUMERO = 1;
    private static final Integer UPDATED_NUMERO = 2;

    private static final Integer DEFAULT_CAPACIDAD = 1;
    private static final Integer UPDATED_CAPACIDAD = 2;

    private static final EstadoMesa DEFAULT_ESTADO = EstadoMesa.LIBRE;
    private static final EstadoMesa UPDATED_ESTADO = EstadoMesa.OCUPADA;

    private static final String DEFAULT_QR_CODE = "AAAAAAAAAA";
    private static final String UPDATED_QR_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_CREADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_CREADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ACTUALIZADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_ACTUALIZADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/mesas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MesaRepository mesaRepository;

    @Autowired
    private MesaMapper mesaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMesaMockMvc;

    private Mesa mesa;

    private Mesa insertedMesa;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Mesa createEntity() {
        return new Mesa()
            .numero(DEFAULT_NUMERO)
            .capacidad(DEFAULT_CAPACIDAD)
            .estado(DEFAULT_ESTADO)
            .qrCode(DEFAULT_QR_CODE)
            .creadoPor(DEFAULT_CREADO_POR)
            .fechaCreacion(DEFAULT_FECHA_CREACION)
            .actualizadoPor(DEFAULT_ACTUALIZADO_POR)
            .fechaActualizacion(DEFAULT_FECHA_ACTUALIZACION);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Mesa createUpdatedEntity() {
        return new Mesa()
            .numero(UPDATED_NUMERO)
            .capacidad(UPDATED_CAPACIDAD)
            .estado(UPDATED_ESTADO)
            .qrCode(UPDATED_QR_CODE)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        mesa = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMesa != null) {
            mesaRepository.delete(insertedMesa);
            insertedMesa = null;
        }
    }

    @Test
    @Transactional
    void createMesa() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Mesa
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);
        var returnedMesaDTO = om.readValue(
            restMesaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MesaDTO.class
        );

        // Validate the Mesa in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMesa = mesaMapper.toEntity(returnedMesaDTO);
        assertMesaUpdatableFieldsEquals(returnedMesa, getPersistedMesa(returnedMesa));

        insertedMesa = returnedMesa;
    }

    @Test
    @Transactional
    void createMesaWithExistingId() throws Exception {
        // Create the Mesa with an existing ID
        mesa.setId(1L);
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMesaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNumeroIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mesa.setNumero(null);

        // Create the Mesa, which fails.
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        restMesaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCapacidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mesa.setCapacidad(null);

        // Create the Mesa, which fails.
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        restMesaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mesa.setEstado(null);

        // Create the Mesa, which fails.
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        restMesaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMesas() throws Exception {
        // Initialize the database
        insertedMesa = mesaRepository.saveAndFlush(mesa);

        // Get all the mesaList
        restMesaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mesa.getId().intValue())))
            .andExpect(jsonPath("$.[*].numero").value(hasItem(DEFAULT_NUMERO)))
            .andExpect(jsonPath("$.[*].capacidad").value(hasItem(DEFAULT_CAPACIDAD)))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].qrCode").value(hasItem(DEFAULT_QR_CODE)))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @Test
    @Transactional
    void getMesa() throws Exception {
        // Initialize the database
        insertedMesa = mesaRepository.saveAndFlush(mesa);

        // Get the mesa
        restMesaMockMvc
            .perform(get(ENTITY_API_URL_ID, mesa.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mesa.getId().intValue()))
            .andExpect(jsonPath("$.numero").value(DEFAULT_NUMERO))
            .andExpect(jsonPath("$.capacidad").value(DEFAULT_CAPACIDAD))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()))
            .andExpect(jsonPath("$.qrCode").value(DEFAULT_QR_CODE))
            .andExpect(jsonPath("$.creadoPor").value(DEFAULT_CREADO_POR))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.actualizadoPor").value(DEFAULT_ACTUALIZADO_POR))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMesa() throws Exception {
        // Get the mesa
        restMesaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMesa() throws Exception {
        // Initialize the database
        insertedMesa = mesaRepository.saveAndFlush(mesa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mesa
        Mesa updatedMesa = mesaRepository.findById(mesa.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMesa are not directly saved in db
        em.detach(updatedMesa);
        updatedMesa
            .numero(UPDATED_NUMERO)
            .capacidad(UPDATED_CAPACIDAD)
            .estado(UPDATED_ESTADO)
            .qrCode(UPDATED_QR_CODE)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        MesaDTO mesaDTO = mesaMapper.toDto(updatedMesa);

        restMesaMockMvc
            .perform(put(ENTITY_API_URL_ID, mesaDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isOk());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMesaToMatchAllProperties(updatedMesa);
    }

    @Test
    @Transactional
    void putNonExistingMesa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mesa.setId(longCount.incrementAndGet());

        // Create the Mesa
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMesaMockMvc
            .perform(put(ENTITY_API_URL_ID, mesaDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMesa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mesa.setId(longCount.incrementAndGet());

        // Create the Mesa
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMesaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mesaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMesa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mesa.setId(longCount.incrementAndGet());

        // Create the Mesa
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMesaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMesaWithPatch() throws Exception {
        // Initialize the database
        insertedMesa = mesaRepository.saveAndFlush(mesa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mesa using partial update
        Mesa partialUpdatedMesa = new Mesa();
        partialUpdatedMesa.setId(mesa.getId());

        partialUpdatedMesa
            .numero(UPDATED_NUMERO)
            .estado(UPDATED_ESTADO)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restMesaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMesa.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMesa))
            )
            .andExpect(status().isOk());

        // Validate the Mesa in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMesaUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedMesa, mesa), getPersistedMesa(mesa));
    }

    @Test
    @Transactional
    void fullUpdateMesaWithPatch() throws Exception {
        // Initialize the database
        insertedMesa = mesaRepository.saveAndFlush(mesa);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mesa using partial update
        Mesa partialUpdatedMesa = new Mesa();
        partialUpdatedMesa.setId(mesa.getId());

        partialUpdatedMesa
            .numero(UPDATED_NUMERO)
            .capacidad(UPDATED_CAPACIDAD)
            .estado(UPDATED_ESTADO)
            .qrCode(UPDATED_QR_CODE)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restMesaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMesa.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMesa))
            )
            .andExpect(status().isOk());

        // Validate the Mesa in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMesaUpdatableFieldsEquals(partialUpdatedMesa, getPersistedMesa(partialUpdatedMesa));
    }

    @Test
    @Transactional
    void patchNonExistingMesa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mesa.setId(longCount.incrementAndGet());

        // Create the Mesa
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMesaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mesaDTO.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mesaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMesa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mesa.setId(longCount.incrementAndGet());

        // Create the Mesa
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMesaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mesaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMesa() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mesa.setId(longCount.incrementAndGet());

        // Create the Mesa
        MesaDTO mesaDTO = mesaMapper.toDto(mesa);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMesaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mesaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Mesa in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMesa() throws Exception {
        // Initialize the database
        insertedMesa = mesaRepository.saveAndFlush(mesa);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mesa
        restMesaMockMvc
            .perform(delete(ENTITY_API_URL_ID, mesa.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mesaRepository.count();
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

    protected Mesa getPersistedMesa(Mesa mesa) {
        return mesaRepository.findById(mesa.getId()).orElseThrow();
    }

    protected void assertPersistedMesaToMatchAllProperties(Mesa expectedMesa) {
        assertMesaAllPropertiesEquals(expectedMesa, getPersistedMesa(expectedMesa));
    }

    protected void assertPersistedMesaToMatchUpdatableProperties(Mesa expectedMesa) {
        assertMesaAllUpdatablePropertiesEquals(expectedMesa, getPersistedMesa(expectedMesa));
    }
}
