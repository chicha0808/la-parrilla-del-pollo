package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.ComprobanteAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Comprobante;
import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.domain.enumeration.EstadoSunat;
import com.mycompany.myapp.domain.enumeration.TipoComprobante;
import com.mycompany.myapp.repository.ComprobanteRepository;
import com.mycompany.myapp.service.dto.ComprobanteDTO;
import com.mycompany.myapp.service.mapper.ComprobanteMapper;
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
 * Integration tests for the {@link ComprobanteResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ComprobanteResourceIT {

    private static final String DEFAULT_SERIE = "AAAAA";
    private static final String UPDATED_SERIE = "BBBBB";

    private static final Integer DEFAULT_CORRELATIVO = 1;
    private static final Integer UPDATED_CORRELATIVO = 2;
    private static final Integer SMALLER_CORRELATIVO = 1 - 1;

    private static final TipoComprobante DEFAULT_TIPO = TipoComprobante.BOLETA;
    private static final TipoComprobante UPDATED_TIPO = TipoComprobante.FACTURA;

    private static final String DEFAULT_RUC_EMISOR = "AAAAAAAAAA";
    private static final String UPDATED_RUC_EMISOR = "BBBBBBBBBB";

    private static final String DEFAULT_RAZON_SOCIAL_EMISOR = "AAAAAAAAAA";
    private static final String UPDATED_RAZON_SOCIAL_EMISOR = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_SUBTOTAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_SUBTOTAL = new BigDecimal(1);
    private static final BigDecimal SMALLER_SUBTOTAL = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_IGV = new BigDecimal(0);
    private static final BigDecimal UPDATED_IGV = new BigDecimal(1);
    private static final BigDecimal SMALLER_IGV = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_TOTAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_TOTAL = new BigDecimal(1);
    private static final BigDecimal SMALLER_TOTAL = new BigDecimal(0 - 1);

    private static final String DEFAULT_HASH_SUNAT = "AAAAAAAAAA";
    private static final String UPDATED_HASH_SUNAT = "BBBBBBBBBB";

    private static final String DEFAULT_XML_SUNAT = "AAAAAAAAAA";
    private static final String UPDATED_XML_SUNAT = "BBBBBBBBBB";

    private static final EstadoSunat DEFAULT_ESTADO_SUNAT = EstadoSunat.PENDIENTE;
    private static final EstadoSunat UPDATED_ESTADO_SUNAT = EstadoSunat.ACEPTADO;

    private static final Instant DEFAULT_EMITIDO_EN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EMITIDO_EN = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_CREADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ACTUALIZADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_ACTUALIZADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/comprobantes";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ComprobanteRepository comprobanteRepository;

    @Autowired
    private ComprobanteMapper comprobanteMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restComprobanteMockMvc;

    private Comprobante comprobante;

    private Comprobante insertedComprobante;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Comprobante createEntity() {
        return new Comprobante()
            .serie(DEFAULT_SERIE)
            .correlativo(DEFAULT_CORRELATIVO)
            .tipo(DEFAULT_TIPO)
            .rucEmisor(DEFAULT_RUC_EMISOR)
            .razonSocialEmisor(DEFAULT_RAZON_SOCIAL_EMISOR)
            .subtotal(DEFAULT_SUBTOTAL)
            .igv(DEFAULT_IGV)
            .total(DEFAULT_TOTAL)
            .hashSunat(DEFAULT_HASH_SUNAT)
            .xmlSunat(DEFAULT_XML_SUNAT)
            .estadoSunat(DEFAULT_ESTADO_SUNAT)
            .emitidoEn(DEFAULT_EMITIDO_EN)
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
    public static Comprobante createUpdatedEntity() {
        return new Comprobante()
            .serie(UPDATED_SERIE)
            .correlativo(UPDATED_CORRELATIVO)
            .tipo(UPDATED_TIPO)
            .rucEmisor(UPDATED_RUC_EMISOR)
            .razonSocialEmisor(UPDATED_RAZON_SOCIAL_EMISOR)
            .subtotal(UPDATED_SUBTOTAL)
            .igv(UPDATED_IGV)
            .total(UPDATED_TOTAL)
            .hashSunat(UPDATED_HASH_SUNAT)
            .xmlSunat(UPDATED_XML_SUNAT)
            .estadoSunat(UPDATED_ESTADO_SUNAT)
            .emitidoEn(UPDATED_EMITIDO_EN)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        comprobante = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedComprobante != null) {
            comprobanteRepository.delete(insertedComprobante);
            insertedComprobante = null;
        }
    }

    @Test
    @Transactional
    void createComprobante() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Comprobante
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);
        var returnedComprobanteDTO = om.readValue(
            restComprobanteMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ComprobanteDTO.class
        );

        // Validate the Comprobante in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedComprobante = comprobanteMapper.toEntity(returnedComprobanteDTO);
        assertComprobanteUpdatableFieldsEquals(returnedComprobante, getPersistedComprobante(returnedComprobante));

        insertedComprobante = returnedComprobante;
    }

    @Test
    @Transactional
    void createComprobanteWithExistingId() throws Exception {
        // Create the Comprobante with an existing ID
        comprobante.setId(1L);
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSerieIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setSerie(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCorrelativoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setCorrelativo(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTipoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setTipo(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRucEmisorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setRucEmisor(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRazonSocialEmisorIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setRazonSocialEmisor(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSubtotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setSubtotal(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIgvIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setIgv(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setTotal(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoSunatIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setEstadoSunat(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEmitidoEnIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        comprobante.setEmitidoEn(null);

        // Create the Comprobante, which fails.
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        restComprobanteMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllComprobantes() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList
        restComprobanteMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(comprobante.getId().intValue())))
            .andExpect(jsonPath("$.[*].serie").value(hasItem(DEFAULT_SERIE)))
            .andExpect(jsonPath("$.[*].correlativo").value(hasItem(DEFAULT_CORRELATIVO)))
            .andExpect(jsonPath("$.[*].tipo").value(hasItem(DEFAULT_TIPO.toString())))
            .andExpect(jsonPath("$.[*].rucEmisor").value(hasItem(DEFAULT_RUC_EMISOR)))
            .andExpect(jsonPath("$.[*].razonSocialEmisor").value(hasItem(DEFAULT_RAZON_SOCIAL_EMISOR)))
            .andExpect(jsonPath("$.[*].subtotal").value(hasItem(sameNumber(DEFAULT_SUBTOTAL))))
            .andExpect(jsonPath("$.[*].igv").value(hasItem(sameNumber(DEFAULT_IGV))))
            .andExpect(jsonPath("$.[*].total").value(hasItem(sameNumber(DEFAULT_TOTAL))))
            .andExpect(jsonPath("$.[*].hashSunat").value(hasItem(DEFAULT_HASH_SUNAT)))
            .andExpect(jsonPath("$.[*].xmlSunat").value(hasItem(DEFAULT_XML_SUNAT)))
            .andExpect(jsonPath("$.[*].estadoSunat").value(hasItem(DEFAULT_ESTADO_SUNAT.toString())))
            .andExpect(jsonPath("$.[*].emitidoEn").value(hasItem(DEFAULT_EMITIDO_EN.toString())))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @Test
    @Transactional
    void getComprobante() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get the comprobante
        restComprobanteMockMvc
            .perform(get(ENTITY_API_URL_ID, comprobante.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(comprobante.getId().intValue()))
            .andExpect(jsonPath("$.serie").value(DEFAULT_SERIE))
            .andExpect(jsonPath("$.correlativo").value(DEFAULT_CORRELATIVO))
            .andExpect(jsonPath("$.tipo").value(DEFAULT_TIPO.toString()))
            .andExpect(jsonPath("$.rucEmisor").value(DEFAULT_RUC_EMISOR))
            .andExpect(jsonPath("$.razonSocialEmisor").value(DEFAULT_RAZON_SOCIAL_EMISOR))
            .andExpect(jsonPath("$.subtotal").value(sameNumber(DEFAULT_SUBTOTAL)))
            .andExpect(jsonPath("$.igv").value(sameNumber(DEFAULT_IGV)))
            .andExpect(jsonPath("$.total").value(sameNumber(DEFAULT_TOTAL)))
            .andExpect(jsonPath("$.hashSunat").value(DEFAULT_HASH_SUNAT))
            .andExpect(jsonPath("$.xmlSunat").value(DEFAULT_XML_SUNAT))
            .andExpect(jsonPath("$.estadoSunat").value(DEFAULT_ESTADO_SUNAT.toString()))
            .andExpect(jsonPath("$.emitidoEn").value(DEFAULT_EMITIDO_EN.toString()))
            .andExpect(jsonPath("$.creadoPor").value(DEFAULT_CREADO_POR))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.actualizadoPor").value(DEFAULT_ACTUALIZADO_POR))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getComprobantesByIdFiltering() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        Long id = comprobante.getId();

        defaultComprobanteFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultComprobanteFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultComprobanteFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllComprobantesBySerieIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where serie equals to
        defaultComprobanteFiltering("serie.equals=" + DEFAULT_SERIE, "serie.equals=" + UPDATED_SERIE);
    }

    @Test
    @Transactional
    void getAllComprobantesBySerieIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where serie in
        defaultComprobanteFiltering("serie.in=" + DEFAULT_SERIE + "," + UPDATED_SERIE, "serie.in=" + UPDATED_SERIE);
    }

    @Test
    @Transactional
    void getAllComprobantesBySerieIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where serie is not null
        defaultComprobanteFiltering("serie.specified=true", "serie.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesBySerieContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where serie contains
        defaultComprobanteFiltering("serie.contains=" + DEFAULT_SERIE, "serie.contains=" + UPDATED_SERIE);
    }

    @Test
    @Transactional
    void getAllComprobantesBySerieNotContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where serie does not contain
        defaultComprobanteFiltering("serie.doesNotContain=" + UPDATED_SERIE, "serie.doesNotContain=" + DEFAULT_SERIE);
    }

    @Test
    @Transactional
    void getAllComprobantesByCorrelativoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where correlativo equals to
        defaultComprobanteFiltering("correlativo.equals=" + DEFAULT_CORRELATIVO, "correlativo.equals=" + UPDATED_CORRELATIVO);
    }

    @Test
    @Transactional
    void getAllComprobantesByCorrelativoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where correlativo in
        defaultComprobanteFiltering(
            "correlativo.in=" + DEFAULT_CORRELATIVO + "," + UPDATED_CORRELATIVO,
            "correlativo.in=" + UPDATED_CORRELATIVO
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByCorrelativoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where correlativo is not null
        defaultComprobanteFiltering("correlativo.specified=true", "correlativo.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByCorrelativoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where correlativo is greater than or equal to
        defaultComprobanteFiltering(
            "correlativo.greaterThanOrEqual=" + DEFAULT_CORRELATIVO,
            "correlativo.greaterThanOrEqual=" + UPDATED_CORRELATIVO
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByCorrelativoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where correlativo is less than or equal to
        defaultComprobanteFiltering(
            "correlativo.lessThanOrEqual=" + DEFAULT_CORRELATIVO,
            "correlativo.lessThanOrEqual=" + SMALLER_CORRELATIVO
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByCorrelativoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where correlativo is less than
        defaultComprobanteFiltering("correlativo.lessThan=" + UPDATED_CORRELATIVO, "correlativo.lessThan=" + DEFAULT_CORRELATIVO);
    }

    @Test
    @Transactional
    void getAllComprobantesByCorrelativoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where correlativo is greater than
        defaultComprobanteFiltering("correlativo.greaterThan=" + SMALLER_CORRELATIVO, "correlativo.greaterThan=" + DEFAULT_CORRELATIVO);
    }

    @Test
    @Transactional
    void getAllComprobantesByTipoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where tipo equals to
        defaultComprobanteFiltering("tipo.equals=" + DEFAULT_TIPO, "tipo.equals=" + UPDATED_TIPO);
    }

    @Test
    @Transactional
    void getAllComprobantesByTipoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where tipo in
        defaultComprobanteFiltering("tipo.in=" + DEFAULT_TIPO + "," + UPDATED_TIPO, "tipo.in=" + UPDATED_TIPO);
    }

    @Test
    @Transactional
    void getAllComprobantesByTipoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where tipo is not null
        defaultComprobanteFiltering("tipo.specified=true", "tipo.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByRucEmisorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where rucEmisor equals to
        defaultComprobanteFiltering("rucEmisor.equals=" + DEFAULT_RUC_EMISOR, "rucEmisor.equals=" + UPDATED_RUC_EMISOR);
    }

    @Test
    @Transactional
    void getAllComprobantesByRucEmisorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where rucEmisor in
        defaultComprobanteFiltering("rucEmisor.in=" + DEFAULT_RUC_EMISOR + "," + UPDATED_RUC_EMISOR, "rucEmisor.in=" + UPDATED_RUC_EMISOR);
    }

    @Test
    @Transactional
    void getAllComprobantesByRucEmisorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where rucEmisor is not null
        defaultComprobanteFiltering("rucEmisor.specified=true", "rucEmisor.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByRucEmisorContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where rucEmisor contains
        defaultComprobanteFiltering("rucEmisor.contains=" + DEFAULT_RUC_EMISOR, "rucEmisor.contains=" + UPDATED_RUC_EMISOR);
    }

    @Test
    @Transactional
    void getAllComprobantesByRucEmisorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where rucEmisor does not contain
        defaultComprobanteFiltering("rucEmisor.doesNotContain=" + UPDATED_RUC_EMISOR, "rucEmisor.doesNotContain=" + DEFAULT_RUC_EMISOR);
    }

    @Test
    @Transactional
    void getAllComprobantesByRazonSocialEmisorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where razonSocialEmisor equals to
        defaultComprobanteFiltering(
            "razonSocialEmisor.equals=" + DEFAULT_RAZON_SOCIAL_EMISOR,
            "razonSocialEmisor.equals=" + UPDATED_RAZON_SOCIAL_EMISOR
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByRazonSocialEmisorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where razonSocialEmisor in
        defaultComprobanteFiltering(
            "razonSocialEmisor.in=" + DEFAULT_RAZON_SOCIAL_EMISOR + "," + UPDATED_RAZON_SOCIAL_EMISOR,
            "razonSocialEmisor.in=" + UPDATED_RAZON_SOCIAL_EMISOR
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByRazonSocialEmisorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where razonSocialEmisor is not null
        defaultComprobanteFiltering("razonSocialEmisor.specified=true", "razonSocialEmisor.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByRazonSocialEmisorContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where razonSocialEmisor contains
        defaultComprobanteFiltering(
            "razonSocialEmisor.contains=" + DEFAULT_RAZON_SOCIAL_EMISOR,
            "razonSocialEmisor.contains=" + UPDATED_RAZON_SOCIAL_EMISOR
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByRazonSocialEmisorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where razonSocialEmisor does not contain
        defaultComprobanteFiltering(
            "razonSocialEmisor.doesNotContain=" + UPDATED_RAZON_SOCIAL_EMISOR,
            "razonSocialEmisor.doesNotContain=" + DEFAULT_RAZON_SOCIAL_EMISOR
        );
    }

    @Test
    @Transactional
    void getAllComprobantesBySubtotalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where subtotal equals to
        defaultComprobanteFiltering("subtotal.equals=" + DEFAULT_SUBTOTAL, "subtotal.equals=" + UPDATED_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesBySubtotalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where subtotal in
        defaultComprobanteFiltering("subtotal.in=" + DEFAULT_SUBTOTAL + "," + UPDATED_SUBTOTAL, "subtotal.in=" + UPDATED_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesBySubtotalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where subtotal is not null
        defaultComprobanteFiltering("subtotal.specified=true", "subtotal.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesBySubtotalIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where subtotal is greater than or equal to
        defaultComprobanteFiltering("subtotal.greaterThanOrEqual=" + DEFAULT_SUBTOTAL, "subtotal.greaterThanOrEqual=" + UPDATED_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesBySubtotalIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where subtotal is less than or equal to
        defaultComprobanteFiltering("subtotal.lessThanOrEqual=" + DEFAULT_SUBTOTAL, "subtotal.lessThanOrEqual=" + SMALLER_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesBySubtotalIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where subtotal is less than
        defaultComprobanteFiltering("subtotal.lessThan=" + UPDATED_SUBTOTAL, "subtotal.lessThan=" + DEFAULT_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesBySubtotalIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where subtotal is greater than
        defaultComprobanteFiltering("subtotal.greaterThan=" + SMALLER_SUBTOTAL, "subtotal.greaterThan=" + DEFAULT_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesByIgvIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where igv equals to
        defaultComprobanteFiltering("igv.equals=" + DEFAULT_IGV, "igv.equals=" + UPDATED_IGV);
    }

    @Test
    @Transactional
    void getAllComprobantesByIgvIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where igv in
        defaultComprobanteFiltering("igv.in=" + DEFAULT_IGV + "," + UPDATED_IGV, "igv.in=" + UPDATED_IGV);
    }

    @Test
    @Transactional
    void getAllComprobantesByIgvIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where igv is not null
        defaultComprobanteFiltering("igv.specified=true", "igv.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByIgvIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where igv is greater than or equal to
        defaultComprobanteFiltering("igv.greaterThanOrEqual=" + DEFAULT_IGV, "igv.greaterThanOrEqual=" + UPDATED_IGV);
    }

    @Test
    @Transactional
    void getAllComprobantesByIgvIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where igv is less than or equal to
        defaultComprobanteFiltering("igv.lessThanOrEqual=" + DEFAULT_IGV, "igv.lessThanOrEqual=" + SMALLER_IGV);
    }

    @Test
    @Transactional
    void getAllComprobantesByIgvIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where igv is less than
        defaultComprobanteFiltering("igv.lessThan=" + UPDATED_IGV, "igv.lessThan=" + DEFAULT_IGV);
    }

    @Test
    @Transactional
    void getAllComprobantesByIgvIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where igv is greater than
        defaultComprobanteFiltering("igv.greaterThan=" + SMALLER_IGV, "igv.greaterThan=" + DEFAULT_IGV);
    }

    @Test
    @Transactional
    void getAllComprobantesByTotalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where total equals to
        defaultComprobanteFiltering("total.equals=" + DEFAULT_TOTAL, "total.equals=" + UPDATED_TOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesByTotalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where total in
        defaultComprobanteFiltering("total.in=" + DEFAULT_TOTAL + "," + UPDATED_TOTAL, "total.in=" + UPDATED_TOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesByTotalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where total is not null
        defaultComprobanteFiltering("total.specified=true", "total.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByTotalIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where total is greater than or equal to
        defaultComprobanteFiltering("total.greaterThanOrEqual=" + DEFAULT_TOTAL, "total.greaterThanOrEqual=" + UPDATED_TOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesByTotalIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where total is less than or equal to
        defaultComprobanteFiltering("total.lessThanOrEqual=" + DEFAULT_TOTAL, "total.lessThanOrEqual=" + SMALLER_TOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesByTotalIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where total is less than
        defaultComprobanteFiltering("total.lessThan=" + UPDATED_TOTAL, "total.lessThan=" + DEFAULT_TOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesByTotalIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where total is greater than
        defaultComprobanteFiltering("total.greaterThan=" + SMALLER_TOTAL, "total.greaterThan=" + DEFAULT_TOTAL);
    }

    @Test
    @Transactional
    void getAllComprobantesByHashSunatIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where hashSunat equals to
        defaultComprobanteFiltering("hashSunat.equals=" + DEFAULT_HASH_SUNAT, "hashSunat.equals=" + UPDATED_HASH_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByHashSunatIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where hashSunat in
        defaultComprobanteFiltering("hashSunat.in=" + DEFAULT_HASH_SUNAT + "," + UPDATED_HASH_SUNAT, "hashSunat.in=" + UPDATED_HASH_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByHashSunatIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where hashSunat is not null
        defaultComprobanteFiltering("hashSunat.specified=true", "hashSunat.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByHashSunatContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where hashSunat contains
        defaultComprobanteFiltering("hashSunat.contains=" + DEFAULT_HASH_SUNAT, "hashSunat.contains=" + UPDATED_HASH_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByHashSunatNotContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where hashSunat does not contain
        defaultComprobanteFiltering("hashSunat.doesNotContain=" + UPDATED_HASH_SUNAT, "hashSunat.doesNotContain=" + DEFAULT_HASH_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByXmlSunatIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where xmlSunat equals to
        defaultComprobanteFiltering("xmlSunat.equals=" + DEFAULT_XML_SUNAT, "xmlSunat.equals=" + UPDATED_XML_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByXmlSunatIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where xmlSunat in
        defaultComprobanteFiltering("xmlSunat.in=" + DEFAULT_XML_SUNAT + "," + UPDATED_XML_SUNAT, "xmlSunat.in=" + UPDATED_XML_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByXmlSunatIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where xmlSunat is not null
        defaultComprobanteFiltering("xmlSunat.specified=true", "xmlSunat.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByXmlSunatContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where xmlSunat contains
        defaultComprobanteFiltering("xmlSunat.contains=" + DEFAULT_XML_SUNAT, "xmlSunat.contains=" + UPDATED_XML_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByXmlSunatNotContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where xmlSunat does not contain
        defaultComprobanteFiltering("xmlSunat.doesNotContain=" + UPDATED_XML_SUNAT, "xmlSunat.doesNotContain=" + DEFAULT_XML_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByEstadoSunatIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where estadoSunat equals to
        defaultComprobanteFiltering("estadoSunat.equals=" + DEFAULT_ESTADO_SUNAT, "estadoSunat.equals=" + UPDATED_ESTADO_SUNAT);
    }

    @Test
    @Transactional
    void getAllComprobantesByEstadoSunatIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where estadoSunat in
        defaultComprobanteFiltering(
            "estadoSunat.in=" + DEFAULT_ESTADO_SUNAT + "," + UPDATED_ESTADO_SUNAT,
            "estadoSunat.in=" + UPDATED_ESTADO_SUNAT
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByEstadoSunatIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where estadoSunat is not null
        defaultComprobanteFiltering("estadoSunat.specified=true", "estadoSunat.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByEmitidoEnIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where emitidoEn equals to
        defaultComprobanteFiltering("emitidoEn.equals=" + DEFAULT_EMITIDO_EN, "emitidoEn.equals=" + UPDATED_EMITIDO_EN);
    }

    @Test
    @Transactional
    void getAllComprobantesByEmitidoEnIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where emitidoEn in
        defaultComprobanteFiltering("emitidoEn.in=" + DEFAULT_EMITIDO_EN + "," + UPDATED_EMITIDO_EN, "emitidoEn.in=" + UPDATED_EMITIDO_EN);
    }

    @Test
    @Transactional
    void getAllComprobantesByEmitidoEnIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where emitidoEn is not null
        defaultComprobanteFiltering("emitidoEn.specified=true", "emitidoEn.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByCreadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where creadoPor equals to
        defaultComprobanteFiltering("creadoPor.equals=" + DEFAULT_CREADO_POR, "creadoPor.equals=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllComprobantesByCreadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where creadoPor in
        defaultComprobanteFiltering("creadoPor.in=" + DEFAULT_CREADO_POR + "," + UPDATED_CREADO_POR, "creadoPor.in=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllComprobantesByCreadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where creadoPor is not null
        defaultComprobanteFiltering("creadoPor.specified=true", "creadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByCreadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where creadoPor contains
        defaultComprobanteFiltering("creadoPor.contains=" + DEFAULT_CREADO_POR, "creadoPor.contains=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllComprobantesByCreadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where creadoPor does not contain
        defaultComprobanteFiltering("creadoPor.doesNotContain=" + UPDATED_CREADO_POR, "creadoPor.doesNotContain=" + DEFAULT_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllComprobantesByFechaCreacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where fechaCreacion equals to
        defaultComprobanteFiltering("fechaCreacion.equals=" + DEFAULT_FECHA_CREACION, "fechaCreacion.equals=" + UPDATED_FECHA_CREACION);
    }

    @Test
    @Transactional
    void getAllComprobantesByFechaCreacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where fechaCreacion in
        defaultComprobanteFiltering(
            "fechaCreacion.in=" + DEFAULT_FECHA_CREACION + "," + UPDATED_FECHA_CREACION,
            "fechaCreacion.in=" + UPDATED_FECHA_CREACION
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByFechaCreacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where fechaCreacion is not null
        defaultComprobanteFiltering("fechaCreacion.specified=true", "fechaCreacion.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByActualizadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where actualizadoPor equals to
        defaultComprobanteFiltering("actualizadoPor.equals=" + DEFAULT_ACTUALIZADO_POR, "actualizadoPor.equals=" + UPDATED_ACTUALIZADO_POR);
    }

    @Test
    @Transactional
    void getAllComprobantesByActualizadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where actualizadoPor in
        defaultComprobanteFiltering(
            "actualizadoPor.in=" + DEFAULT_ACTUALIZADO_POR + "," + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.in=" + UPDATED_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByActualizadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where actualizadoPor is not null
        defaultComprobanteFiltering("actualizadoPor.specified=true", "actualizadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByActualizadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where actualizadoPor contains
        defaultComprobanteFiltering(
            "actualizadoPor.contains=" + DEFAULT_ACTUALIZADO_POR,
            "actualizadoPor.contains=" + UPDATED_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByActualizadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where actualizadoPor does not contain
        defaultComprobanteFiltering(
            "actualizadoPor.doesNotContain=" + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.doesNotContain=" + DEFAULT_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByFechaActualizacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where fechaActualizacion equals to
        defaultComprobanteFiltering(
            "fechaActualizacion.equals=" + DEFAULT_FECHA_ACTUALIZACION,
            "fechaActualizacion.equals=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByFechaActualizacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where fechaActualizacion in
        defaultComprobanteFiltering(
            "fechaActualizacion.in=" + DEFAULT_FECHA_ACTUALIZACION + "," + UPDATED_FECHA_ACTUALIZACION,
            "fechaActualizacion.in=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllComprobantesByFechaActualizacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        // Get all the comprobanteList where fechaActualizacion is not null
        defaultComprobanteFiltering("fechaActualizacion.specified=true", "fechaActualizacion.specified=false");
    }

    @Test
    @Transactional
    void getAllComprobantesByPedidoIsEqualToSomething() throws Exception {
        Pedido pedido;
        if (TestUtil.findAll(em, Pedido.class).isEmpty()) {
            comprobanteRepository.saveAndFlush(comprobante);
            pedido = PedidoResourceIT.createEntity();
        } else {
            pedido = TestUtil.findAll(em, Pedido.class).get(0);
        }
        em.persist(pedido);
        em.flush();
        comprobante.setPedido(pedido);
        comprobanteRepository.saveAndFlush(comprobante);
        Long pedidoId = pedido.getId();
        // Get all the comprobanteList where pedido equals to pedidoId
        defaultComprobanteShouldBeFound("pedidoId.equals=" + pedidoId);

        // Get all the comprobanteList where pedido equals to (pedidoId + 1)
        defaultComprobanteShouldNotBeFound("pedidoId.equals=" + (pedidoId + 1));
    }

    private void defaultComprobanteFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultComprobanteShouldBeFound(shouldBeFound);
        defaultComprobanteShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultComprobanteShouldBeFound(String filter) throws Exception {
        restComprobanteMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(comprobante.getId().intValue())))
            .andExpect(jsonPath("$.[*].serie").value(hasItem(DEFAULT_SERIE)))
            .andExpect(jsonPath("$.[*].correlativo").value(hasItem(DEFAULT_CORRELATIVO)))
            .andExpect(jsonPath("$.[*].tipo").value(hasItem(DEFAULT_TIPO.toString())))
            .andExpect(jsonPath("$.[*].rucEmisor").value(hasItem(DEFAULT_RUC_EMISOR)))
            .andExpect(jsonPath("$.[*].razonSocialEmisor").value(hasItem(DEFAULT_RAZON_SOCIAL_EMISOR)))
            .andExpect(jsonPath("$.[*].subtotal").value(hasItem(sameNumber(DEFAULT_SUBTOTAL))))
            .andExpect(jsonPath("$.[*].igv").value(hasItem(sameNumber(DEFAULT_IGV))))
            .andExpect(jsonPath("$.[*].total").value(hasItem(sameNumber(DEFAULT_TOTAL))))
            .andExpect(jsonPath("$.[*].hashSunat").value(hasItem(DEFAULT_HASH_SUNAT)))
            .andExpect(jsonPath("$.[*].xmlSunat").value(hasItem(DEFAULT_XML_SUNAT)))
            .andExpect(jsonPath("$.[*].estadoSunat").value(hasItem(DEFAULT_ESTADO_SUNAT.toString())))
            .andExpect(jsonPath("$.[*].emitidoEn").value(hasItem(DEFAULT_EMITIDO_EN.toString())))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));

        // Check, that the count call also returns 1
        restComprobanteMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultComprobanteShouldNotBeFound(String filter) throws Exception {
        restComprobanteMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restComprobanteMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingComprobante() throws Exception {
        // Get the comprobante
        restComprobanteMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingComprobante() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the comprobante
        Comprobante updatedComprobante = comprobanteRepository.findById(comprobante.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedComprobante are not directly saved in db
        em.detach(updatedComprobante);
        updatedComprobante
            .serie(UPDATED_SERIE)
            .correlativo(UPDATED_CORRELATIVO)
            .tipo(UPDATED_TIPO)
            .rucEmisor(UPDATED_RUC_EMISOR)
            .razonSocialEmisor(UPDATED_RAZON_SOCIAL_EMISOR)
            .subtotal(UPDATED_SUBTOTAL)
            .igv(UPDATED_IGV)
            .total(UPDATED_TOTAL)
            .hashSunat(UPDATED_HASH_SUNAT)
            .xmlSunat(UPDATED_XML_SUNAT)
            .estadoSunat(UPDATED_ESTADO_SUNAT)
            .emitidoEn(UPDATED_EMITIDO_EN)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(updatedComprobante);

        restComprobanteMockMvc
            .perform(
                put(ENTITY_API_URL_ID, comprobanteDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(comprobanteDTO))
            )
            .andExpect(status().isOk());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedComprobanteToMatchAllProperties(updatedComprobante);
    }

    @Test
    @Transactional
    void putNonExistingComprobante() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        comprobante.setId(longCount.incrementAndGet());

        // Create the Comprobante
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restComprobanteMockMvc
            .perform(
                put(ENTITY_API_URL_ID, comprobanteDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(comprobanteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchComprobante() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        comprobante.setId(longCount.incrementAndGet());

        // Create the Comprobante
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restComprobanteMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(comprobanteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamComprobante() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        comprobante.setId(longCount.incrementAndGet());

        // Create the Comprobante
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restComprobanteMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateComprobanteWithPatch() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the comprobante using partial update
        Comprobante partialUpdatedComprobante = new Comprobante();
        partialUpdatedComprobante.setId(comprobante.getId());

        partialUpdatedComprobante
            .correlativo(UPDATED_CORRELATIVO)
            .rucEmisor(UPDATED_RUC_EMISOR)
            .razonSocialEmisor(UPDATED_RAZON_SOCIAL_EMISOR)
            .subtotal(UPDATED_SUBTOTAL)
            .igv(UPDATED_IGV)
            .total(UPDATED_TOTAL)
            .xmlSunat(UPDATED_XML_SUNAT)
            .estadoSunat(UPDATED_ESTADO_SUNAT)
            .emitidoEn(UPDATED_EMITIDO_EN)
            .fechaCreacion(UPDATED_FECHA_CREACION);

        restComprobanteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedComprobante.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedComprobante))
            )
            .andExpect(status().isOk());

        // Validate the Comprobante in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertComprobanteUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedComprobante, comprobante),
            getPersistedComprobante(comprobante)
        );
    }

    @Test
    @Transactional
    void fullUpdateComprobanteWithPatch() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the comprobante using partial update
        Comprobante partialUpdatedComprobante = new Comprobante();
        partialUpdatedComprobante.setId(comprobante.getId());

        partialUpdatedComprobante
            .serie(UPDATED_SERIE)
            .correlativo(UPDATED_CORRELATIVO)
            .tipo(UPDATED_TIPO)
            .rucEmisor(UPDATED_RUC_EMISOR)
            .razonSocialEmisor(UPDATED_RAZON_SOCIAL_EMISOR)
            .subtotal(UPDATED_SUBTOTAL)
            .igv(UPDATED_IGV)
            .total(UPDATED_TOTAL)
            .hashSunat(UPDATED_HASH_SUNAT)
            .xmlSunat(UPDATED_XML_SUNAT)
            .estadoSunat(UPDATED_ESTADO_SUNAT)
            .emitidoEn(UPDATED_EMITIDO_EN)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restComprobanteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedComprobante.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedComprobante))
            )
            .andExpect(status().isOk());

        // Validate the Comprobante in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertComprobanteUpdatableFieldsEquals(partialUpdatedComprobante, getPersistedComprobante(partialUpdatedComprobante));
    }

    @Test
    @Transactional
    void patchNonExistingComprobante() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        comprobante.setId(longCount.incrementAndGet());

        // Create the Comprobante
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restComprobanteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, comprobanteDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(comprobanteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchComprobante() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        comprobante.setId(longCount.incrementAndGet());

        // Create the Comprobante
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restComprobanteMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(comprobanteDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamComprobante() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        comprobante.setId(longCount.incrementAndGet());

        // Create the Comprobante
        ComprobanteDTO comprobanteDTO = comprobanteMapper.toDto(comprobante);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restComprobanteMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(comprobanteDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Comprobante in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteComprobante() throws Exception {
        // Initialize the database
        insertedComprobante = comprobanteRepository.saveAndFlush(comprobante);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the comprobante
        restComprobanteMockMvc
            .perform(delete(ENTITY_API_URL_ID, comprobante.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return comprobanteRepository.count();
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

    protected Comprobante getPersistedComprobante(Comprobante comprobante) {
        return comprobanteRepository.findById(comprobante.getId()).orElseThrow();
    }

    protected void assertPersistedComprobanteToMatchAllProperties(Comprobante expectedComprobante) {
        assertComprobanteAllPropertiesEquals(expectedComprobante, getPersistedComprobante(expectedComprobante));
    }

    protected void assertPersistedComprobanteToMatchUpdatableProperties(Comprobante expectedComprobante) {
        assertComprobanteAllUpdatablePropertiesEquals(expectedComprobante, getPersistedComprobante(expectedComprobante));
    }
}
