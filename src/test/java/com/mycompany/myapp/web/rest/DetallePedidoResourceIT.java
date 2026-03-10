package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.DetallePedidoAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.DetallePedido;
import com.mycompany.myapp.repository.DetallePedidoRepository;
import com.mycompany.myapp.service.dto.DetallePedidoDTO;
import com.mycompany.myapp.service.mapper.DetallePedidoMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link DetallePedidoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DetallePedidoResourceIT {

    private static final Integer DEFAULT_CANTIDAD = 1;
    private static final Integer UPDATED_CANTIDAD = 2;

    private static final BigDecimal DEFAULT_PRECIO_UNITARIO = new BigDecimal(0);
    private static final BigDecimal UPDATED_PRECIO_UNITARIO = new BigDecimal(1);

    private static final BigDecimal DEFAULT_SUBTOTAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_SUBTOTAL = new BigDecimal(1);

    private static final BigDecimal DEFAULT_DESCUENTO = new BigDecimal(0);
    private static final BigDecimal UPDATED_DESCUENTO = new BigDecimal(1);

    private static final String DEFAULT_NOTA = "AAAAAAAAAA";
    private static final String UPDATED_NOTA = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/detalle-pedidos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private DetallePedidoMapper detallePedidoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDetallePedidoMockMvc;

    private DetallePedido detallePedido;

    private DetallePedido insertedDetallePedido;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DetallePedido createEntity() {
        return new DetallePedido()
            .cantidad(DEFAULT_CANTIDAD)
            .precioUnitario(DEFAULT_PRECIO_UNITARIO)
            .subtotal(DEFAULT_SUBTOTAL)
            .descuento(DEFAULT_DESCUENTO)
            .nota(DEFAULT_NOTA);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DetallePedido createUpdatedEntity() {
        return new DetallePedido()
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO)
            .subtotal(UPDATED_SUBTOTAL)
            .descuento(UPDATED_DESCUENTO)
            .nota(UPDATED_NOTA);
    }

    @BeforeEach
    void initTest() {
        detallePedido = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDetallePedido != null) {
            detallePedidoRepository.delete(insertedDetallePedido);
            insertedDetallePedido = null;
        }
    }

    @Test
    @Transactional
    void createDetallePedido() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DetallePedido
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);
        var returnedDetallePedidoDTO = om.readValue(
            restDetallePedidoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detallePedidoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DetallePedidoDTO.class
        );

        // Validate the DetallePedido in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDetallePedido = detallePedidoMapper.toEntity(returnedDetallePedidoDTO);
        assertDetallePedidoUpdatableFieldsEquals(returnedDetallePedido, getPersistedDetallePedido(returnedDetallePedido));

        insertedDetallePedido = returnedDetallePedido;
    }

    @Test
    @Transactional
    void createDetallePedidoWithExistingId() throws Exception {
        // Create the DetallePedido with an existing ID
        detallePedido.setId(1L);
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDetallePedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detallePedidoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCantidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        detallePedido.setCantidad(null);

        // Create the DetallePedido, which fails.
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        restDetallePedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detallePedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrecioUnitarioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        detallePedido.setPrecioUnitario(null);

        // Create the DetallePedido, which fails.
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        restDetallePedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detallePedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSubtotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        detallePedido.setSubtotal(null);

        // Create the DetallePedido, which fails.
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        restDetallePedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detallePedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDetallePedidos() throws Exception {
        // Initialize the database
        insertedDetallePedido = detallePedidoRepository.saveAndFlush(detallePedido);

        // Get all the detallePedidoList
        restDetallePedidoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(detallePedido.getId().intValue())))
            .andExpect(jsonPath("$.[*].cantidad").value(hasItem(DEFAULT_CANTIDAD)))
            .andExpect(jsonPath("$.[*].precioUnitario").value(hasItem(sameNumber(DEFAULT_PRECIO_UNITARIO))))
            .andExpect(jsonPath("$.[*].subtotal").value(hasItem(sameNumber(DEFAULT_SUBTOTAL))))
            .andExpect(jsonPath("$.[*].descuento").value(hasItem(sameNumber(DEFAULT_DESCUENTO))))
            .andExpect(jsonPath("$.[*].nota").value(hasItem(DEFAULT_NOTA)));
    }

    @Test
    @Transactional
    void getDetallePedido() throws Exception {
        // Initialize the database
        insertedDetallePedido = detallePedidoRepository.saveAndFlush(detallePedido);

        // Get the detallePedido
        restDetallePedidoMockMvc
            .perform(get(ENTITY_API_URL_ID, detallePedido.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(detallePedido.getId().intValue()))
            .andExpect(jsonPath("$.cantidad").value(DEFAULT_CANTIDAD))
            .andExpect(jsonPath("$.precioUnitario").value(sameNumber(DEFAULT_PRECIO_UNITARIO)))
            .andExpect(jsonPath("$.subtotal").value(sameNumber(DEFAULT_SUBTOTAL)))
            .andExpect(jsonPath("$.descuento").value(sameNumber(DEFAULT_DESCUENTO)))
            .andExpect(jsonPath("$.nota").value(DEFAULT_NOTA));
    }

    @Test
    @Transactional
    void getNonExistingDetallePedido() throws Exception {
        // Get the detallePedido
        restDetallePedidoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDetallePedido() throws Exception {
        // Initialize the database
        insertedDetallePedido = detallePedidoRepository.saveAndFlush(detallePedido);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the detallePedido
        DetallePedido updatedDetallePedido = detallePedidoRepository.findById(detallePedido.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDetallePedido are not directly saved in db
        em.detach(updatedDetallePedido);
        updatedDetallePedido
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO)
            .subtotal(UPDATED_SUBTOTAL)
            .descuento(UPDATED_DESCUENTO)
            .nota(UPDATED_NOTA);
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(updatedDetallePedido);

        restDetallePedidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, detallePedidoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(detallePedidoDTO))
            )
            .andExpect(status().isOk());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDetallePedidoToMatchAllProperties(updatedDetallePedido);
    }

    @Test
    @Transactional
    void putNonExistingDetallePedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detallePedido.setId(longCount.incrementAndGet());

        // Create the DetallePedido
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetallePedidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, detallePedidoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(detallePedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDetallePedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detallePedido.setId(longCount.incrementAndGet());

        // Create the DetallePedido
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetallePedidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(detallePedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDetallePedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detallePedido.setId(longCount.incrementAndGet());

        // Create the DetallePedido
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetallePedidoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(detallePedidoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDetallePedidoWithPatch() throws Exception {
        // Initialize the database
        insertedDetallePedido = detallePedidoRepository.saveAndFlush(detallePedido);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the detallePedido using partial update
        DetallePedido partialUpdatedDetallePedido = new DetallePedido();
        partialUpdatedDetallePedido.setId(detallePedido.getId());

        partialUpdatedDetallePedido.cantidad(UPDATED_CANTIDAD).precioUnitario(UPDATED_PRECIO_UNITARIO).descuento(UPDATED_DESCUENTO);

        restDetallePedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDetallePedido.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDetallePedido))
            )
            .andExpect(status().isOk());

        // Validate the DetallePedido in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDetallePedidoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDetallePedido, detallePedido),
            getPersistedDetallePedido(detallePedido)
        );
    }

    @Test
    @Transactional
    void fullUpdateDetallePedidoWithPatch() throws Exception {
        // Initialize the database
        insertedDetallePedido = detallePedidoRepository.saveAndFlush(detallePedido);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the detallePedido using partial update
        DetallePedido partialUpdatedDetallePedido = new DetallePedido();
        partialUpdatedDetallePedido.setId(detallePedido.getId());

        partialUpdatedDetallePedido
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO)
            .subtotal(UPDATED_SUBTOTAL)
            .descuento(UPDATED_DESCUENTO)
            .nota(UPDATED_NOTA);

        restDetallePedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDetallePedido.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDetallePedido))
            )
            .andExpect(status().isOk());

        // Validate the DetallePedido in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDetallePedidoUpdatableFieldsEquals(partialUpdatedDetallePedido, getPersistedDetallePedido(partialUpdatedDetallePedido));
    }

    @Test
    @Transactional
    void patchNonExistingDetallePedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detallePedido.setId(longCount.incrementAndGet());

        // Create the DetallePedido
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDetallePedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, detallePedidoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(detallePedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDetallePedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detallePedido.setId(longCount.incrementAndGet());

        // Create the DetallePedido
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetallePedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(detallePedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDetallePedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        detallePedido.setId(longCount.incrementAndGet());

        // Create the DetallePedido
        DetallePedidoDTO detallePedidoDTO = detallePedidoMapper.toDto(detallePedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDetallePedidoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(detallePedidoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DetallePedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDetallePedido() throws Exception {
        // Initialize the database
        insertedDetallePedido = detallePedidoRepository.saveAndFlush(detallePedido);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the detallePedido
        restDetallePedidoMockMvc
            .perform(delete(ENTITY_API_URL_ID, detallePedido.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return detallePedidoRepository.count();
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

    protected DetallePedido getPersistedDetallePedido(DetallePedido detallePedido) {
        return detallePedidoRepository.findById(detallePedido.getId()).orElseThrow();
    }

    protected void assertPersistedDetallePedidoToMatchAllProperties(DetallePedido expectedDetallePedido) {
        assertDetallePedidoAllPropertiesEquals(expectedDetallePedido, getPersistedDetallePedido(expectedDetallePedido));
    }

    protected void assertPersistedDetallePedidoToMatchUpdatableProperties(DetallePedido expectedDetallePedido) {
        assertDetallePedidoAllUpdatablePropertiesEquals(expectedDetallePedido, getPersistedDetallePedido(expectedDetallePedido));
    }
}
