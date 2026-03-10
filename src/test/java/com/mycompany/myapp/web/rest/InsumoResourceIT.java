package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.InsumoAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Insumo;
import com.mycompany.myapp.repository.InsumoRepository;
import com.mycompany.myapp.service.dto.InsumoDTO;
import com.mycompany.myapp.service.mapper.InsumoMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link InsumoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class InsumoResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String DEFAULT_UNIDAD_MEDIDA = "AAAAAAAAAA";
    private static final String UPDATED_UNIDAD_MEDIDA = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_STOCK_ACTUAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_STOCK_ACTUAL = new BigDecimal(1);

    private static final BigDecimal DEFAULT_STOCK_MINIMO = new BigDecimal(0);
    private static final BigDecimal UPDATED_STOCK_MINIMO = new BigDecimal(1);

    private static final BigDecimal DEFAULT_COSTO_UNITARIO = new BigDecimal(0);
    private static final BigDecimal UPDATED_COSTO_UNITARIO = new BigDecimal(1);

    private static final String DEFAULT_CREADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_CREADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ACTUALIZADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_ACTUALIZADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/insumos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private InsumoRepository insumoRepository;

    @Autowired
    private InsumoMapper insumoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restInsumoMockMvc;

    private Insumo insumo;

    private Insumo insertedInsumo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Insumo createEntity() {
        return new Insumo()
            .nombre(DEFAULT_NOMBRE)
            .unidadMedida(DEFAULT_UNIDAD_MEDIDA)
            .stockActual(DEFAULT_STOCK_ACTUAL)
            .stockMinimo(DEFAULT_STOCK_MINIMO)
            .costoUnitario(DEFAULT_COSTO_UNITARIO)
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
    public static Insumo createUpdatedEntity() {
        return new Insumo()
            .nombre(UPDATED_NOMBRE)
            .unidadMedida(UPDATED_UNIDAD_MEDIDA)
            .stockActual(UPDATED_STOCK_ACTUAL)
            .stockMinimo(UPDATED_STOCK_MINIMO)
            .costoUnitario(UPDATED_COSTO_UNITARIO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        insumo = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedInsumo != null) {
            insumoRepository.delete(insertedInsumo);
            insertedInsumo = null;
        }
    }

    @Test
    @Transactional
    void createInsumo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Insumo
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);
        var returnedInsumoDTO = om.readValue(
            restInsumoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            InsumoDTO.class
        );

        // Validate the Insumo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedInsumo = insumoMapper.toEntity(returnedInsumoDTO);
        assertInsumoUpdatableFieldsEquals(returnedInsumo, getPersistedInsumo(returnedInsumo));

        insertedInsumo = returnedInsumo;
    }

    @Test
    @Transactional
    void createInsumoWithExistingId() throws Exception {
        // Create the Insumo with an existing ID
        insumo.setId(1L);
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restInsumoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        insumo.setNombre(null);

        // Create the Insumo, which fails.
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        restInsumoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkUnidadMedidaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        insumo.setUnidadMedida(null);

        // Create the Insumo, which fails.
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        restInsumoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStockActualIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        insumo.setStockActual(null);

        // Create the Insumo, which fails.
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        restInsumoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStockMinimoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        insumo.setStockMinimo(null);

        // Create the Insumo, which fails.
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        restInsumoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllInsumos() throws Exception {
        // Initialize the database
        insertedInsumo = insumoRepository.saveAndFlush(insumo);

        // Get all the insumoList
        restInsumoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(insumo.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].unidadMedida").value(hasItem(DEFAULT_UNIDAD_MEDIDA)))
            .andExpect(jsonPath("$.[*].stockActual").value(hasItem(sameNumber(DEFAULT_STOCK_ACTUAL))))
            .andExpect(jsonPath("$.[*].stockMinimo").value(hasItem(sameNumber(DEFAULT_STOCK_MINIMO))))
            .andExpect(jsonPath("$.[*].costoUnitario").value(hasItem(sameNumber(DEFAULT_COSTO_UNITARIO))))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @Test
    @Transactional
    void getInsumo() throws Exception {
        // Initialize the database
        insertedInsumo = insumoRepository.saveAndFlush(insumo);

        // Get the insumo
        restInsumoMockMvc
            .perform(get(ENTITY_API_URL_ID, insumo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(insumo.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.unidadMedida").value(DEFAULT_UNIDAD_MEDIDA))
            .andExpect(jsonPath("$.stockActual").value(sameNumber(DEFAULT_STOCK_ACTUAL)))
            .andExpect(jsonPath("$.stockMinimo").value(sameNumber(DEFAULT_STOCK_MINIMO)))
            .andExpect(jsonPath("$.costoUnitario").value(sameNumber(DEFAULT_COSTO_UNITARIO)))
            .andExpect(jsonPath("$.creadoPor").value(DEFAULT_CREADO_POR))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.actualizadoPor").value(DEFAULT_ACTUALIZADO_POR))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getNonExistingInsumo() throws Exception {
        // Get the insumo
        restInsumoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingInsumo() throws Exception {
        // Initialize the database
        insertedInsumo = insumoRepository.saveAndFlush(insumo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the insumo
        Insumo updatedInsumo = insumoRepository.findById(insumo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedInsumo are not directly saved in db
        em.detach(updatedInsumo);
        updatedInsumo
            .nombre(UPDATED_NOMBRE)
            .unidadMedida(UPDATED_UNIDAD_MEDIDA)
            .stockActual(UPDATED_STOCK_ACTUAL)
            .stockMinimo(UPDATED_STOCK_MINIMO)
            .costoUnitario(UPDATED_COSTO_UNITARIO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        InsumoDTO insumoDTO = insumoMapper.toDto(updatedInsumo);

        restInsumoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, insumoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO))
            )
            .andExpect(status().isOk());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedInsumoToMatchAllProperties(updatedInsumo);
    }

    @Test
    @Transactional
    void putNonExistingInsumo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        insumo.setId(longCount.incrementAndGet());

        // Create the Insumo
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInsumoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, insumoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchInsumo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        insumo.setId(longCount.incrementAndGet());

        // Create the Insumo
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInsumoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(insumoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamInsumo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        insumo.setId(longCount.incrementAndGet());

        // Create the Insumo
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInsumoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(insumoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateInsumoWithPatch() throws Exception {
        // Initialize the database
        insertedInsumo = insumoRepository.saveAndFlush(insumo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the insumo using partial update
        Insumo partialUpdatedInsumo = new Insumo();
        partialUpdatedInsumo.setId(insumo.getId());

        partialUpdatedInsumo.unidadMedida(UPDATED_UNIDAD_MEDIDA).creadoPor(UPDATED_CREADO_POR).fechaCreacion(UPDATED_FECHA_CREACION);

        restInsumoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInsumo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInsumo))
            )
            .andExpect(status().isOk());

        // Validate the Insumo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInsumoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedInsumo, insumo), getPersistedInsumo(insumo));
    }

    @Test
    @Transactional
    void fullUpdateInsumoWithPatch() throws Exception {
        // Initialize the database
        insertedInsumo = insumoRepository.saveAndFlush(insumo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the insumo using partial update
        Insumo partialUpdatedInsumo = new Insumo();
        partialUpdatedInsumo.setId(insumo.getId());

        partialUpdatedInsumo
            .nombre(UPDATED_NOMBRE)
            .unidadMedida(UPDATED_UNIDAD_MEDIDA)
            .stockActual(UPDATED_STOCK_ACTUAL)
            .stockMinimo(UPDATED_STOCK_MINIMO)
            .costoUnitario(UPDATED_COSTO_UNITARIO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restInsumoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedInsumo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedInsumo))
            )
            .andExpect(status().isOk());

        // Validate the Insumo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertInsumoUpdatableFieldsEquals(partialUpdatedInsumo, getPersistedInsumo(partialUpdatedInsumo));
    }

    @Test
    @Transactional
    void patchNonExistingInsumo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        insumo.setId(longCount.incrementAndGet());

        // Create the Insumo
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restInsumoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, insumoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(insumoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchInsumo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        insumo.setId(longCount.incrementAndGet());

        // Create the Insumo
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInsumoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(insumoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamInsumo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        insumo.setId(longCount.incrementAndGet());

        // Create the Insumo
        InsumoDTO insumoDTO = insumoMapper.toDto(insumo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restInsumoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(insumoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Insumo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteInsumo() throws Exception {
        // Initialize the database
        insertedInsumo = insumoRepository.saveAndFlush(insumo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the insumo
        restInsumoMockMvc
            .perform(delete(ENTITY_API_URL_ID, insumo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return insumoRepository.count();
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

    protected Insumo getPersistedInsumo(Insumo insumo) {
        return insumoRepository.findById(insumo.getId()).orElseThrow();
    }

    protected void assertPersistedInsumoToMatchAllProperties(Insumo expectedInsumo) {
        assertInsumoAllPropertiesEquals(expectedInsumo, getPersistedInsumo(expectedInsumo));
    }

    protected void assertPersistedInsumoToMatchUpdatableProperties(Insumo expectedInsumo) {
        assertInsumoAllUpdatablePropertiesEquals(expectedInsumo, getPersistedInsumo(expectedInsumo));
    }
}
