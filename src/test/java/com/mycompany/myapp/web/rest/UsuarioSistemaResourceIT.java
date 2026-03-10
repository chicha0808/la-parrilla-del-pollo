package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.UsuarioSistemaAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.repository.UsuarioSistemaRepository;
import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import com.mycompany.myapp.service.mapper.UsuarioSistemaMapper;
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
 * Integration tests for the {@link UsuarioSistemaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class UsuarioSistemaResourceIT {

    private static final String DEFAULT_NOMBRE_USUARIO = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE_USUARIO = "BBBBBBBBBB";

    private static final String DEFAULT_CONTRASENA = "AAAAAAAAAA";
    private static final String UPDATED_CONTRASENA = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final Instant DEFAULT_ULTIMO_ACCESO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_ULTIMO_ACCESO = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_CREADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ACTUALIZADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_ACTUALIZADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/usuario-sistemas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private UsuarioSistemaRepository usuarioSistemaRepository;

    @Autowired
    private UsuarioSistemaMapper usuarioSistemaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restUsuarioSistemaMockMvc;

    private UsuarioSistema usuarioSistema;

    private UsuarioSistema insertedUsuarioSistema;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static UsuarioSistema createEntity() {
        return new UsuarioSistema()
            .nombreUsuario(DEFAULT_NOMBRE_USUARIO)
            .contrasena(DEFAULT_CONTRASENA)
            .activo(DEFAULT_ACTIVO)
            .ultimoAcceso(DEFAULT_ULTIMO_ACCESO)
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
    public static UsuarioSistema createUpdatedEntity() {
        return new UsuarioSistema()
            .nombreUsuario(UPDATED_NOMBRE_USUARIO)
            .contrasena(UPDATED_CONTRASENA)
            .activo(UPDATED_ACTIVO)
            .ultimoAcceso(UPDATED_ULTIMO_ACCESO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        usuarioSistema = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedUsuarioSistema != null) {
            usuarioSistemaRepository.delete(insertedUsuarioSistema);
            insertedUsuarioSistema = null;
        }
    }

    @Test
    @Transactional
    void createUsuarioSistema() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the UsuarioSistema
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);
        var returnedUsuarioSistemaDTO = om.readValue(
            restUsuarioSistemaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usuarioSistemaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            UsuarioSistemaDTO.class
        );

        // Validate the UsuarioSistema in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedUsuarioSistema = usuarioSistemaMapper.toEntity(returnedUsuarioSistemaDTO);
        assertUsuarioSistemaUpdatableFieldsEquals(returnedUsuarioSistema, getPersistedUsuarioSistema(returnedUsuarioSistema));

        insertedUsuarioSistema = returnedUsuarioSistema;
    }

    @Test
    @Transactional
    void createUsuarioSistemaWithExistingId() throws Exception {
        // Create the UsuarioSistema with an existing ID
        usuarioSistema.setId(1L);
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restUsuarioSistemaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usuarioSistemaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreUsuarioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usuarioSistema.setNombreUsuario(null);

        // Create the UsuarioSistema, which fails.
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        restUsuarioSistemaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usuarioSistemaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkContrasenaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usuarioSistema.setContrasena(null);

        // Create the UsuarioSistema, which fails.
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        restUsuarioSistemaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usuarioSistemaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        usuarioSistema.setActivo(null);

        // Create the UsuarioSistema, which fails.
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        restUsuarioSistemaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usuarioSistemaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllUsuarioSistemas() throws Exception {
        // Initialize the database
        insertedUsuarioSistema = usuarioSistemaRepository.saveAndFlush(usuarioSistema);

        // Get all the usuarioSistemaList
        restUsuarioSistemaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(usuarioSistema.getId().intValue())))
            .andExpect(jsonPath("$.[*].nombreUsuario").value(hasItem(DEFAULT_NOMBRE_USUARIO)))
            .andExpect(jsonPath("$.[*].contrasena").value(hasItem(DEFAULT_CONTRASENA)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)))
            .andExpect(jsonPath("$.[*].ultimoAcceso").value(hasItem(DEFAULT_ULTIMO_ACCESO.toString())))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @Test
    @Transactional
    void getUsuarioSistema() throws Exception {
        // Initialize the database
        insertedUsuarioSistema = usuarioSistemaRepository.saveAndFlush(usuarioSistema);

        // Get the usuarioSistema
        restUsuarioSistemaMockMvc
            .perform(get(ENTITY_API_URL_ID, usuarioSistema.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(usuarioSistema.getId().intValue()))
            .andExpect(jsonPath("$.nombreUsuario").value(DEFAULT_NOMBRE_USUARIO))
            .andExpect(jsonPath("$.contrasena").value(DEFAULT_CONTRASENA))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO))
            .andExpect(jsonPath("$.ultimoAcceso").value(DEFAULT_ULTIMO_ACCESO.toString()))
            .andExpect(jsonPath("$.creadoPor").value(DEFAULT_CREADO_POR))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.actualizadoPor").value(DEFAULT_ACTUALIZADO_POR))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getNonExistingUsuarioSistema() throws Exception {
        // Get the usuarioSistema
        restUsuarioSistemaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingUsuarioSistema() throws Exception {
        // Initialize the database
        insertedUsuarioSistema = usuarioSistemaRepository.saveAndFlush(usuarioSistema);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the usuarioSistema
        UsuarioSistema updatedUsuarioSistema = usuarioSistemaRepository.findById(usuarioSistema.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedUsuarioSistema are not directly saved in db
        em.detach(updatedUsuarioSistema);
        updatedUsuarioSistema
            .nombreUsuario(UPDATED_NOMBRE_USUARIO)
            .contrasena(UPDATED_CONTRASENA)
            .activo(UPDATED_ACTIVO)
            .ultimoAcceso(UPDATED_ULTIMO_ACCESO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(updatedUsuarioSistema);

        restUsuarioSistemaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, usuarioSistemaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(usuarioSistemaDTO))
            )
            .andExpect(status().isOk());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedUsuarioSistemaToMatchAllProperties(updatedUsuarioSistema);
    }

    @Test
    @Transactional
    void putNonExistingUsuarioSistema() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usuarioSistema.setId(longCount.incrementAndGet());

        // Create the UsuarioSistema
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUsuarioSistemaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, usuarioSistemaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(usuarioSistemaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchUsuarioSistema() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usuarioSistema.setId(longCount.incrementAndGet());

        // Create the UsuarioSistema
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsuarioSistemaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(usuarioSistemaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamUsuarioSistema() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usuarioSistema.setId(longCount.incrementAndGet());

        // Create the UsuarioSistema
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsuarioSistemaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(usuarioSistemaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateUsuarioSistemaWithPatch() throws Exception {
        // Initialize the database
        insertedUsuarioSistema = usuarioSistemaRepository.saveAndFlush(usuarioSistema);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the usuarioSistema using partial update
        UsuarioSistema partialUpdatedUsuarioSistema = new UsuarioSistema();
        partialUpdatedUsuarioSistema.setId(usuarioSistema.getId());

        partialUpdatedUsuarioSistema.contrasena(UPDATED_CONTRASENA);

        restUsuarioSistemaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUsuarioSistema.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUsuarioSistema))
            )
            .andExpect(status().isOk());

        // Validate the UsuarioSistema in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUsuarioSistemaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedUsuarioSistema, usuarioSistema),
            getPersistedUsuarioSistema(usuarioSistema)
        );
    }

    @Test
    @Transactional
    void fullUpdateUsuarioSistemaWithPatch() throws Exception {
        // Initialize the database
        insertedUsuarioSistema = usuarioSistemaRepository.saveAndFlush(usuarioSistema);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the usuarioSistema using partial update
        UsuarioSistema partialUpdatedUsuarioSistema = new UsuarioSistema();
        partialUpdatedUsuarioSistema.setId(usuarioSistema.getId());

        partialUpdatedUsuarioSistema
            .nombreUsuario(UPDATED_NOMBRE_USUARIO)
            .contrasena(UPDATED_CONTRASENA)
            .activo(UPDATED_ACTIVO)
            .ultimoAcceso(UPDATED_ULTIMO_ACCESO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restUsuarioSistemaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedUsuarioSistema.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedUsuarioSistema))
            )
            .andExpect(status().isOk());

        // Validate the UsuarioSistema in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertUsuarioSistemaUpdatableFieldsEquals(partialUpdatedUsuarioSistema, getPersistedUsuarioSistema(partialUpdatedUsuarioSistema));
    }

    @Test
    @Transactional
    void patchNonExistingUsuarioSistema() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usuarioSistema.setId(longCount.incrementAndGet());

        // Create the UsuarioSistema
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restUsuarioSistemaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, usuarioSistemaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(usuarioSistemaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchUsuarioSistema() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usuarioSistema.setId(longCount.incrementAndGet());

        // Create the UsuarioSistema
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsuarioSistemaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(usuarioSistemaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamUsuarioSistema() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        usuarioSistema.setId(longCount.incrementAndGet());

        // Create the UsuarioSistema
        UsuarioSistemaDTO usuarioSistemaDTO = usuarioSistemaMapper.toDto(usuarioSistema);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restUsuarioSistemaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(usuarioSistemaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the UsuarioSistema in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteUsuarioSistema() throws Exception {
        // Initialize the database
        insertedUsuarioSistema = usuarioSistemaRepository.saveAndFlush(usuarioSistema);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the usuarioSistema
        restUsuarioSistemaMockMvc
            .perform(delete(ENTITY_API_URL_ID, usuarioSistema.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return usuarioSistemaRepository.count();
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

    protected UsuarioSistema getPersistedUsuarioSistema(UsuarioSistema usuarioSistema) {
        return usuarioSistemaRepository.findById(usuarioSistema.getId()).orElseThrow();
    }

    protected void assertPersistedUsuarioSistemaToMatchAllProperties(UsuarioSistema expectedUsuarioSistema) {
        assertUsuarioSistemaAllPropertiesEquals(expectedUsuarioSistema, getPersistedUsuarioSistema(expectedUsuarioSistema));
    }

    protected void assertPersistedUsuarioSistemaToMatchUpdatableProperties(UsuarioSistema expectedUsuarioSistema) {
        assertUsuarioSistemaAllUpdatablePropertiesEquals(expectedUsuarioSistema, getPersistedUsuarioSistema(expectedUsuarioSistema));
    }
}
