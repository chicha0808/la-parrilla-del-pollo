package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.VarianteProductoAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.VarianteProducto;
import com.mycompany.myapp.repository.VarianteProductoRepository;
import com.mycompany.myapp.service.dto.VarianteProductoDTO;
import com.mycompany.myapp.service.mapper.VarianteProductoMapper;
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
 * Integration tests for the {@link VarianteProductoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class VarianteProductoResourceIT {

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_PRECIO = new BigDecimal(0);
    private static final BigDecimal UPDATED_PRECIO = new BigDecimal(1);

    private static final Boolean DEFAULT_DISPONIBLE = false;
    private static final Boolean UPDATED_DISPONIBLE = true;

    private static final String ENTITY_API_URL = "/api/variante-productos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private VarianteProductoRepository varianteProductoRepository;

    @Autowired
    private VarianteProductoMapper varianteProductoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restVarianteProductoMockMvc;

    private VarianteProducto varianteProducto;

    private VarianteProducto insertedVarianteProducto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static VarianteProducto createEntity() {
        return new VarianteProducto().nombre(DEFAULT_NOMBRE).precio(DEFAULT_PRECIO).disponible(DEFAULT_DISPONIBLE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static VarianteProducto createUpdatedEntity() {
        return new VarianteProducto().nombre(UPDATED_NOMBRE).precio(UPDATED_PRECIO).disponible(UPDATED_DISPONIBLE);
    }

    @BeforeEach
    void initTest() {
        varianteProducto = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedVarianteProducto != null) {
            varianteProductoRepository.delete(insertedVarianteProducto);
            insertedVarianteProducto = null;
        }
    }

    @Test
    @Transactional
    void createVarianteProducto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the VarianteProducto
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);
        var returnedVarianteProductoDTO = om.readValue(
            restVarianteProductoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(varianteProductoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            VarianteProductoDTO.class
        );

        // Validate the VarianteProducto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedVarianteProducto = varianteProductoMapper.toEntity(returnedVarianteProductoDTO);
        assertVarianteProductoUpdatableFieldsEquals(returnedVarianteProducto, getPersistedVarianteProducto(returnedVarianteProducto));

        insertedVarianteProducto = returnedVarianteProducto;
    }

    @Test
    @Transactional
    void createVarianteProductoWithExistingId() throws Exception {
        // Create the VarianteProducto with an existing ID
        varianteProducto.setId(1L);
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restVarianteProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(varianteProductoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        varianteProducto.setNombre(null);

        // Create the VarianteProducto, which fails.
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        restVarianteProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(varianteProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrecioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        varianteProducto.setPrecio(null);

        // Create the VarianteProducto, which fails.
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        restVarianteProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(varianteProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDisponibleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        varianteProducto.setDisponible(null);

        // Create the VarianteProducto, which fails.
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        restVarianteProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(varianteProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllVarianteProductos() throws Exception {
        // Initialize the database
        insertedVarianteProducto = varianteProductoRepository.saveAndFlush(varianteProducto);

        // Get all the varianteProductoList
        restVarianteProductoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(varianteProducto.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].precio").value(hasItem(sameNumber(DEFAULT_PRECIO))))
            .andExpect(jsonPath("$.[*].disponible").value(hasItem(DEFAULT_DISPONIBLE)));
    }

    @Test
    @Transactional
    void getVarianteProducto() throws Exception {
        // Initialize the database
        insertedVarianteProducto = varianteProductoRepository.saveAndFlush(varianteProducto);

        // Get the varianteProducto
        restVarianteProductoMockMvc
            .perform(get(ENTITY_API_URL_ID, varianteProducto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(varianteProducto.getId().intValue()))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.precio").value(sameNumber(DEFAULT_PRECIO)))
            .andExpect(jsonPath("$.disponible").value(DEFAULT_DISPONIBLE));
    }

    @Test
    @Transactional
    void getNonExistingVarianteProducto() throws Exception {
        // Get the varianteProducto
        restVarianteProductoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingVarianteProducto() throws Exception {
        // Initialize the database
        insertedVarianteProducto = varianteProductoRepository.saveAndFlush(varianteProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the varianteProducto
        VarianteProducto updatedVarianteProducto = varianteProductoRepository.findById(varianteProducto.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedVarianteProducto are not directly saved in db
        em.detach(updatedVarianteProducto);
        updatedVarianteProducto.nombre(UPDATED_NOMBRE).precio(UPDATED_PRECIO).disponible(UPDATED_DISPONIBLE);
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(updatedVarianteProducto);

        restVarianteProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, varianteProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(varianteProductoDTO))
            )
            .andExpect(status().isOk());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedVarianteProductoToMatchAllProperties(updatedVarianteProducto);
    }

    @Test
    @Transactional
    void putNonExistingVarianteProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        varianteProducto.setId(longCount.incrementAndGet());

        // Create the VarianteProducto
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVarianteProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, varianteProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(varianteProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchVarianteProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        varianteProducto.setId(longCount.incrementAndGet());

        // Create the VarianteProducto
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVarianteProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(varianteProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamVarianteProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        varianteProducto.setId(longCount.incrementAndGet());

        // Create the VarianteProducto
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVarianteProductoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(varianteProductoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateVarianteProductoWithPatch() throws Exception {
        // Initialize the database
        insertedVarianteProducto = varianteProductoRepository.saveAndFlush(varianteProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the varianteProducto using partial update
        VarianteProducto partialUpdatedVarianteProducto = new VarianteProducto();
        partialUpdatedVarianteProducto.setId(varianteProducto.getId());

        partialUpdatedVarianteProducto.precio(UPDATED_PRECIO).disponible(UPDATED_DISPONIBLE);

        restVarianteProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVarianteProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVarianteProducto))
            )
            .andExpect(status().isOk());

        // Validate the VarianteProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVarianteProductoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedVarianteProducto, varianteProducto),
            getPersistedVarianteProducto(varianteProducto)
        );
    }

    @Test
    @Transactional
    void fullUpdateVarianteProductoWithPatch() throws Exception {
        // Initialize the database
        insertedVarianteProducto = varianteProductoRepository.saveAndFlush(varianteProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the varianteProducto using partial update
        VarianteProducto partialUpdatedVarianteProducto = new VarianteProducto();
        partialUpdatedVarianteProducto.setId(varianteProducto.getId());

        partialUpdatedVarianteProducto.nombre(UPDATED_NOMBRE).precio(UPDATED_PRECIO).disponible(UPDATED_DISPONIBLE);

        restVarianteProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedVarianteProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedVarianteProducto))
            )
            .andExpect(status().isOk());

        // Validate the VarianteProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertVarianteProductoUpdatableFieldsEquals(
            partialUpdatedVarianteProducto,
            getPersistedVarianteProducto(partialUpdatedVarianteProducto)
        );
    }

    @Test
    @Transactional
    void patchNonExistingVarianteProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        varianteProducto.setId(longCount.incrementAndGet());

        // Create the VarianteProducto
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restVarianteProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, varianteProductoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(varianteProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchVarianteProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        varianteProducto.setId(longCount.incrementAndGet());

        // Create the VarianteProducto
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVarianteProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(varianteProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamVarianteProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        varianteProducto.setId(longCount.incrementAndGet());

        // Create the VarianteProducto
        VarianteProductoDTO varianteProductoDTO = varianteProductoMapper.toDto(varianteProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restVarianteProductoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(varianteProductoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the VarianteProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteVarianteProducto() throws Exception {
        // Initialize the database
        insertedVarianteProducto = varianteProductoRepository.saveAndFlush(varianteProducto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the varianteProducto
        restVarianteProductoMockMvc
            .perform(delete(ENTITY_API_URL_ID, varianteProducto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return varianteProductoRepository.count();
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

    protected VarianteProducto getPersistedVarianteProducto(VarianteProducto varianteProducto) {
        return varianteProductoRepository.findById(varianteProducto.getId()).orElseThrow();
    }

    protected void assertPersistedVarianteProductoToMatchAllProperties(VarianteProducto expectedVarianteProducto) {
        assertVarianteProductoAllPropertiesEquals(expectedVarianteProducto, getPersistedVarianteProducto(expectedVarianteProducto));
    }

    protected void assertPersistedVarianteProductoToMatchUpdatableProperties(VarianteProducto expectedVarianteProducto) {
        assertVarianteProductoAllUpdatablePropertiesEquals(
            expectedVarianteProducto,
            getPersistedVarianteProducto(expectedVarianteProducto)
        );
    }
}
