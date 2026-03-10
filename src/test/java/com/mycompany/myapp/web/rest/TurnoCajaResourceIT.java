package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.TurnoCajaAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.TurnoCaja;
import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.domain.enumeration.EstadoTurno;
import com.mycompany.myapp.repository.TurnoCajaRepository;
import com.mycompany.myapp.service.dto.TurnoCajaDTO;
import com.mycompany.myapp.service.mapper.TurnoCajaMapper;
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
 * Integration tests for the {@link TurnoCajaResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class TurnoCajaResourceIT {

    private static final Instant DEFAULT_FECHA_APERTURA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_APERTURA = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final BigDecimal DEFAULT_MONTO_APERTURA = new BigDecimal(0);
    private static final BigDecimal UPDATED_MONTO_APERTURA = new BigDecimal(1);
    private static final BigDecimal SMALLER_MONTO_APERTURA = new BigDecimal(0 - 1);

    private static final Instant DEFAULT_FECHA_CIERRE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CIERRE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final BigDecimal DEFAULT_MONTO_EFECTIVO_REAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_MONTO_EFECTIVO_REAL = new BigDecimal(1);
    private static final BigDecimal SMALLER_MONTO_EFECTIVO_REAL = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_MONTO_ESPERADO = new BigDecimal(0);
    private static final BigDecimal UPDATED_MONTO_ESPERADO = new BigDecimal(1);
    private static final BigDecimal SMALLER_MONTO_ESPERADO = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_DIFERENCIA = new BigDecimal(1);
    private static final BigDecimal UPDATED_DIFERENCIA = new BigDecimal(2);
    private static final BigDecimal SMALLER_DIFERENCIA = new BigDecimal(1 - 1);

    private static final String DEFAULT_OBSERVACIONES = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACIONES = "BBBBBBBBBB";

    private static final EstadoTurno DEFAULT_ESTADO = EstadoTurno.ABIERTO;
    private static final EstadoTurno UPDATED_ESTADO = EstadoTurno.CERRADO;

    private static final String DEFAULT_CREADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_CREADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ACTUALIZADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_ACTUALIZADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/turno-cajas";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TurnoCajaRepository turnoCajaRepository;

    @Autowired
    private TurnoCajaMapper turnoCajaMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTurnoCajaMockMvc;

    private TurnoCaja turnoCaja;

    private TurnoCaja insertedTurnoCaja;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TurnoCaja createEntity() {
        return new TurnoCaja()
            .fechaApertura(DEFAULT_FECHA_APERTURA)
            .montoApertura(DEFAULT_MONTO_APERTURA)
            .fechaCierre(DEFAULT_FECHA_CIERRE)
            .montoEfectivoReal(DEFAULT_MONTO_EFECTIVO_REAL)
            .montoEsperado(DEFAULT_MONTO_ESPERADO)
            .diferencia(DEFAULT_DIFERENCIA)
            .observaciones(DEFAULT_OBSERVACIONES)
            .estado(DEFAULT_ESTADO)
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
    public static TurnoCaja createUpdatedEntity() {
        return new TurnoCaja()
            .fechaApertura(UPDATED_FECHA_APERTURA)
            .montoApertura(UPDATED_MONTO_APERTURA)
            .fechaCierre(UPDATED_FECHA_CIERRE)
            .montoEfectivoReal(UPDATED_MONTO_EFECTIVO_REAL)
            .montoEsperado(UPDATED_MONTO_ESPERADO)
            .diferencia(UPDATED_DIFERENCIA)
            .observaciones(UPDATED_OBSERVACIONES)
            .estado(UPDATED_ESTADO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        turnoCaja = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedTurnoCaja != null) {
            turnoCajaRepository.delete(insertedTurnoCaja);
            insertedTurnoCaja = null;
        }
    }

    @Test
    @Transactional
    void createTurnoCaja() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TurnoCaja
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);
        var returnedTurnoCajaDTO = om.readValue(
            restTurnoCajaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(turnoCajaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TurnoCajaDTO.class
        );

        // Validate the TurnoCaja in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTurnoCaja = turnoCajaMapper.toEntity(returnedTurnoCajaDTO);
        assertTurnoCajaUpdatableFieldsEquals(returnedTurnoCaja, getPersistedTurnoCaja(returnedTurnoCaja));

        insertedTurnoCaja = returnedTurnoCaja;
    }

    @Test
    @Transactional
    void createTurnoCajaWithExistingId() throws Exception {
        // Create the TurnoCaja with an existing ID
        turnoCaja.setId(1L);
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTurnoCajaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(turnoCajaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaAperturaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        turnoCaja.setFechaApertura(null);

        // Create the TurnoCaja, which fails.
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        restTurnoCajaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(turnoCajaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMontoAperturaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        turnoCaja.setMontoApertura(null);

        // Create the TurnoCaja, which fails.
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        restTurnoCajaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(turnoCajaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        turnoCaja.setEstado(null);

        // Create the TurnoCaja, which fails.
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        restTurnoCajaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(turnoCajaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTurnoCajas() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList
        restTurnoCajaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(turnoCaja.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaApertura").value(hasItem(DEFAULT_FECHA_APERTURA.toString())))
            .andExpect(jsonPath("$.[*].montoApertura").value(hasItem(sameNumber(DEFAULT_MONTO_APERTURA))))
            .andExpect(jsonPath("$.[*].fechaCierre").value(hasItem(DEFAULT_FECHA_CIERRE.toString())))
            .andExpect(jsonPath("$.[*].montoEfectivoReal").value(hasItem(sameNumber(DEFAULT_MONTO_EFECTIVO_REAL))))
            .andExpect(jsonPath("$.[*].montoEsperado").value(hasItem(sameNumber(DEFAULT_MONTO_ESPERADO))))
            .andExpect(jsonPath("$.[*].diferencia").value(hasItem(sameNumber(DEFAULT_DIFERENCIA))))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @Test
    @Transactional
    void getTurnoCaja() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get the turnoCaja
        restTurnoCajaMockMvc
            .perform(get(ENTITY_API_URL_ID, turnoCaja.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(turnoCaja.getId().intValue()))
            .andExpect(jsonPath("$.fechaApertura").value(DEFAULT_FECHA_APERTURA.toString()))
            .andExpect(jsonPath("$.montoApertura").value(sameNumber(DEFAULT_MONTO_APERTURA)))
            .andExpect(jsonPath("$.fechaCierre").value(DEFAULT_FECHA_CIERRE.toString()))
            .andExpect(jsonPath("$.montoEfectivoReal").value(sameNumber(DEFAULT_MONTO_EFECTIVO_REAL)))
            .andExpect(jsonPath("$.montoEsperado").value(sameNumber(DEFAULT_MONTO_ESPERADO)))
            .andExpect(jsonPath("$.diferencia").value(sameNumber(DEFAULT_DIFERENCIA)))
            .andExpect(jsonPath("$.observaciones").value(DEFAULT_OBSERVACIONES))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()))
            .andExpect(jsonPath("$.creadoPor").value(DEFAULT_CREADO_POR))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.actualizadoPor").value(DEFAULT_ACTUALIZADO_POR))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getTurnoCajasByIdFiltering() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        Long id = turnoCaja.getId();

        defaultTurnoCajaFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTurnoCajaFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTurnoCajaFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaAperturaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaApertura equals to
        defaultTurnoCajaFiltering("fechaApertura.equals=" + DEFAULT_FECHA_APERTURA, "fechaApertura.equals=" + UPDATED_FECHA_APERTURA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaAperturaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaApertura in
        defaultTurnoCajaFiltering(
            "fechaApertura.in=" + DEFAULT_FECHA_APERTURA + "," + UPDATED_FECHA_APERTURA,
            "fechaApertura.in=" + UPDATED_FECHA_APERTURA
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaAperturaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaApertura is not null
        defaultTurnoCajaFiltering("fechaApertura.specified=true", "fechaApertura.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoAperturaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoApertura equals to
        defaultTurnoCajaFiltering("montoApertura.equals=" + DEFAULT_MONTO_APERTURA, "montoApertura.equals=" + UPDATED_MONTO_APERTURA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoAperturaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoApertura in
        defaultTurnoCajaFiltering(
            "montoApertura.in=" + DEFAULT_MONTO_APERTURA + "," + UPDATED_MONTO_APERTURA,
            "montoApertura.in=" + UPDATED_MONTO_APERTURA
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoAperturaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoApertura is not null
        defaultTurnoCajaFiltering("montoApertura.specified=true", "montoApertura.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoAperturaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoApertura is greater than or equal to
        defaultTurnoCajaFiltering(
            "montoApertura.greaterThanOrEqual=" + DEFAULT_MONTO_APERTURA,
            "montoApertura.greaterThanOrEqual=" + UPDATED_MONTO_APERTURA
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoAperturaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoApertura is less than or equal to
        defaultTurnoCajaFiltering(
            "montoApertura.lessThanOrEqual=" + DEFAULT_MONTO_APERTURA,
            "montoApertura.lessThanOrEqual=" + SMALLER_MONTO_APERTURA
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoAperturaIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoApertura is less than
        defaultTurnoCajaFiltering("montoApertura.lessThan=" + UPDATED_MONTO_APERTURA, "montoApertura.lessThan=" + DEFAULT_MONTO_APERTURA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoAperturaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoApertura is greater than
        defaultTurnoCajaFiltering(
            "montoApertura.greaterThan=" + SMALLER_MONTO_APERTURA,
            "montoApertura.greaterThan=" + DEFAULT_MONTO_APERTURA
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaCierreIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaCierre equals to
        defaultTurnoCajaFiltering("fechaCierre.equals=" + DEFAULT_FECHA_CIERRE, "fechaCierre.equals=" + UPDATED_FECHA_CIERRE);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaCierreIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaCierre in
        defaultTurnoCajaFiltering(
            "fechaCierre.in=" + DEFAULT_FECHA_CIERRE + "," + UPDATED_FECHA_CIERRE,
            "fechaCierre.in=" + UPDATED_FECHA_CIERRE
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaCierreIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaCierre is not null
        defaultTurnoCajaFiltering("fechaCierre.specified=true", "fechaCierre.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEfectivoRealIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEfectivoReal equals to
        defaultTurnoCajaFiltering(
            "montoEfectivoReal.equals=" + DEFAULT_MONTO_EFECTIVO_REAL,
            "montoEfectivoReal.equals=" + UPDATED_MONTO_EFECTIVO_REAL
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEfectivoRealIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEfectivoReal in
        defaultTurnoCajaFiltering(
            "montoEfectivoReal.in=" + DEFAULT_MONTO_EFECTIVO_REAL + "," + UPDATED_MONTO_EFECTIVO_REAL,
            "montoEfectivoReal.in=" + UPDATED_MONTO_EFECTIVO_REAL
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEfectivoRealIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEfectivoReal is not null
        defaultTurnoCajaFiltering("montoEfectivoReal.specified=true", "montoEfectivoReal.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEfectivoRealIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEfectivoReal is greater than or equal to
        defaultTurnoCajaFiltering(
            "montoEfectivoReal.greaterThanOrEqual=" + DEFAULT_MONTO_EFECTIVO_REAL,
            "montoEfectivoReal.greaterThanOrEqual=" + UPDATED_MONTO_EFECTIVO_REAL
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEfectivoRealIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEfectivoReal is less than or equal to
        defaultTurnoCajaFiltering(
            "montoEfectivoReal.lessThanOrEqual=" + DEFAULT_MONTO_EFECTIVO_REAL,
            "montoEfectivoReal.lessThanOrEqual=" + SMALLER_MONTO_EFECTIVO_REAL
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEfectivoRealIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEfectivoReal is less than
        defaultTurnoCajaFiltering(
            "montoEfectivoReal.lessThan=" + UPDATED_MONTO_EFECTIVO_REAL,
            "montoEfectivoReal.lessThan=" + DEFAULT_MONTO_EFECTIVO_REAL
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEfectivoRealIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEfectivoReal is greater than
        defaultTurnoCajaFiltering(
            "montoEfectivoReal.greaterThan=" + SMALLER_MONTO_EFECTIVO_REAL,
            "montoEfectivoReal.greaterThan=" + DEFAULT_MONTO_EFECTIVO_REAL
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEsperadoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEsperado equals to
        defaultTurnoCajaFiltering("montoEsperado.equals=" + DEFAULT_MONTO_ESPERADO, "montoEsperado.equals=" + UPDATED_MONTO_ESPERADO);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEsperadoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEsperado in
        defaultTurnoCajaFiltering(
            "montoEsperado.in=" + DEFAULT_MONTO_ESPERADO + "," + UPDATED_MONTO_ESPERADO,
            "montoEsperado.in=" + UPDATED_MONTO_ESPERADO
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEsperadoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEsperado is not null
        defaultTurnoCajaFiltering("montoEsperado.specified=true", "montoEsperado.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEsperadoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEsperado is greater than or equal to
        defaultTurnoCajaFiltering(
            "montoEsperado.greaterThanOrEqual=" + DEFAULT_MONTO_ESPERADO,
            "montoEsperado.greaterThanOrEqual=" + UPDATED_MONTO_ESPERADO
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEsperadoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEsperado is less than or equal to
        defaultTurnoCajaFiltering(
            "montoEsperado.lessThanOrEqual=" + DEFAULT_MONTO_ESPERADO,
            "montoEsperado.lessThanOrEqual=" + SMALLER_MONTO_ESPERADO
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEsperadoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEsperado is less than
        defaultTurnoCajaFiltering("montoEsperado.lessThan=" + UPDATED_MONTO_ESPERADO, "montoEsperado.lessThan=" + DEFAULT_MONTO_ESPERADO);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByMontoEsperadoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where montoEsperado is greater than
        defaultTurnoCajaFiltering(
            "montoEsperado.greaterThan=" + SMALLER_MONTO_ESPERADO,
            "montoEsperado.greaterThan=" + DEFAULT_MONTO_ESPERADO
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByDiferenciaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where diferencia equals to
        defaultTurnoCajaFiltering("diferencia.equals=" + DEFAULT_DIFERENCIA, "diferencia.equals=" + UPDATED_DIFERENCIA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByDiferenciaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where diferencia in
        defaultTurnoCajaFiltering("diferencia.in=" + DEFAULT_DIFERENCIA + "," + UPDATED_DIFERENCIA, "diferencia.in=" + UPDATED_DIFERENCIA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByDiferenciaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where diferencia is not null
        defaultTurnoCajaFiltering("diferencia.specified=true", "diferencia.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByDiferenciaIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where diferencia is greater than or equal to
        defaultTurnoCajaFiltering(
            "diferencia.greaterThanOrEqual=" + DEFAULT_DIFERENCIA,
            "diferencia.greaterThanOrEqual=" + UPDATED_DIFERENCIA
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByDiferenciaIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where diferencia is less than or equal to
        defaultTurnoCajaFiltering("diferencia.lessThanOrEqual=" + DEFAULT_DIFERENCIA, "diferencia.lessThanOrEqual=" + SMALLER_DIFERENCIA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByDiferenciaIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where diferencia is less than
        defaultTurnoCajaFiltering("diferencia.lessThan=" + UPDATED_DIFERENCIA, "diferencia.lessThan=" + DEFAULT_DIFERENCIA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByDiferenciaIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where diferencia is greater than
        defaultTurnoCajaFiltering("diferencia.greaterThan=" + SMALLER_DIFERENCIA, "diferencia.greaterThan=" + DEFAULT_DIFERENCIA);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByObservacionesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where observaciones equals to
        defaultTurnoCajaFiltering("observaciones.equals=" + DEFAULT_OBSERVACIONES, "observaciones.equals=" + UPDATED_OBSERVACIONES);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByObservacionesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where observaciones in
        defaultTurnoCajaFiltering(
            "observaciones.in=" + DEFAULT_OBSERVACIONES + "," + UPDATED_OBSERVACIONES,
            "observaciones.in=" + UPDATED_OBSERVACIONES
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByObservacionesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where observaciones is not null
        defaultTurnoCajaFiltering("observaciones.specified=true", "observaciones.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByObservacionesContainsSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where observaciones contains
        defaultTurnoCajaFiltering("observaciones.contains=" + DEFAULT_OBSERVACIONES, "observaciones.contains=" + UPDATED_OBSERVACIONES);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByObservacionesNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where observaciones does not contain
        defaultTurnoCajaFiltering(
            "observaciones.doesNotContain=" + UPDATED_OBSERVACIONES,
            "observaciones.doesNotContain=" + DEFAULT_OBSERVACIONES
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByEstadoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where estado equals to
        defaultTurnoCajaFiltering("estado.equals=" + DEFAULT_ESTADO, "estado.equals=" + UPDATED_ESTADO);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByEstadoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where estado in
        defaultTurnoCajaFiltering("estado.in=" + DEFAULT_ESTADO + "," + UPDATED_ESTADO, "estado.in=" + UPDATED_ESTADO);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByEstadoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where estado is not null
        defaultTurnoCajaFiltering("estado.specified=true", "estado.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByCreadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where creadoPor equals to
        defaultTurnoCajaFiltering("creadoPor.equals=" + DEFAULT_CREADO_POR, "creadoPor.equals=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByCreadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where creadoPor in
        defaultTurnoCajaFiltering("creadoPor.in=" + DEFAULT_CREADO_POR + "," + UPDATED_CREADO_POR, "creadoPor.in=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByCreadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where creadoPor is not null
        defaultTurnoCajaFiltering("creadoPor.specified=true", "creadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByCreadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where creadoPor contains
        defaultTurnoCajaFiltering("creadoPor.contains=" + DEFAULT_CREADO_POR, "creadoPor.contains=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByCreadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where creadoPor does not contain
        defaultTurnoCajaFiltering("creadoPor.doesNotContain=" + UPDATED_CREADO_POR, "creadoPor.doesNotContain=" + DEFAULT_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaCreacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaCreacion equals to
        defaultTurnoCajaFiltering("fechaCreacion.equals=" + DEFAULT_FECHA_CREACION, "fechaCreacion.equals=" + UPDATED_FECHA_CREACION);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaCreacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaCreacion in
        defaultTurnoCajaFiltering(
            "fechaCreacion.in=" + DEFAULT_FECHA_CREACION + "," + UPDATED_FECHA_CREACION,
            "fechaCreacion.in=" + UPDATED_FECHA_CREACION
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaCreacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaCreacion is not null
        defaultTurnoCajaFiltering("fechaCreacion.specified=true", "fechaCreacion.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByActualizadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where actualizadoPor equals to
        defaultTurnoCajaFiltering("actualizadoPor.equals=" + DEFAULT_ACTUALIZADO_POR, "actualizadoPor.equals=" + UPDATED_ACTUALIZADO_POR);
    }

    @Test
    @Transactional
    void getAllTurnoCajasByActualizadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where actualizadoPor in
        defaultTurnoCajaFiltering(
            "actualizadoPor.in=" + DEFAULT_ACTUALIZADO_POR + "," + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.in=" + UPDATED_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByActualizadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where actualizadoPor is not null
        defaultTurnoCajaFiltering("actualizadoPor.specified=true", "actualizadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByActualizadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where actualizadoPor contains
        defaultTurnoCajaFiltering(
            "actualizadoPor.contains=" + DEFAULT_ACTUALIZADO_POR,
            "actualizadoPor.contains=" + UPDATED_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByActualizadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where actualizadoPor does not contain
        defaultTurnoCajaFiltering(
            "actualizadoPor.doesNotContain=" + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.doesNotContain=" + DEFAULT_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaActualizacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaActualizacion equals to
        defaultTurnoCajaFiltering(
            "fechaActualizacion.equals=" + DEFAULT_FECHA_ACTUALIZACION,
            "fechaActualizacion.equals=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaActualizacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaActualizacion in
        defaultTurnoCajaFiltering(
            "fechaActualizacion.in=" + DEFAULT_FECHA_ACTUALIZACION + "," + UPDATED_FECHA_ACTUALIZACION,
            "fechaActualizacion.in=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllTurnoCajasByFechaActualizacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        // Get all the turnoCajaList where fechaActualizacion is not null
        defaultTurnoCajaFiltering("fechaActualizacion.specified=true", "fechaActualizacion.specified=false");
    }

    @Test
    @Transactional
    void getAllTurnoCajasByCajeroIsEqualToSomething() throws Exception {
        UsuarioSistema cajero;
        if (TestUtil.findAll(em, UsuarioSistema.class).isEmpty()) {
            turnoCajaRepository.saveAndFlush(turnoCaja);
            cajero = UsuarioSistemaResourceIT.createEntity();
        } else {
            cajero = TestUtil.findAll(em, UsuarioSistema.class).get(0);
        }
        em.persist(cajero);
        em.flush();
        turnoCaja.setCajero(cajero);
        turnoCajaRepository.saveAndFlush(turnoCaja);
        Long cajeroId = cajero.getId();
        // Get all the turnoCajaList where cajero equals to cajeroId
        defaultTurnoCajaShouldBeFound("cajeroId.equals=" + cajeroId);

        // Get all the turnoCajaList where cajero equals to (cajeroId + 1)
        defaultTurnoCajaShouldNotBeFound("cajeroId.equals=" + (cajeroId + 1));
    }

    private void defaultTurnoCajaFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTurnoCajaShouldBeFound(shouldBeFound);
        defaultTurnoCajaShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTurnoCajaShouldBeFound(String filter) throws Exception {
        restTurnoCajaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(turnoCaja.getId().intValue())))
            .andExpect(jsonPath("$.[*].fechaApertura").value(hasItem(DEFAULT_FECHA_APERTURA.toString())))
            .andExpect(jsonPath("$.[*].montoApertura").value(hasItem(sameNumber(DEFAULT_MONTO_APERTURA))))
            .andExpect(jsonPath("$.[*].fechaCierre").value(hasItem(DEFAULT_FECHA_CIERRE.toString())))
            .andExpect(jsonPath("$.[*].montoEfectivoReal").value(hasItem(sameNumber(DEFAULT_MONTO_EFECTIVO_REAL))))
            .andExpect(jsonPath("$.[*].montoEsperado").value(hasItem(sameNumber(DEFAULT_MONTO_ESPERADO))))
            .andExpect(jsonPath("$.[*].diferencia").value(hasItem(sameNumber(DEFAULT_DIFERENCIA))))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));

        // Check, that the count call also returns 1
        restTurnoCajaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTurnoCajaShouldNotBeFound(String filter) throws Exception {
        restTurnoCajaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTurnoCajaMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTurnoCaja() throws Exception {
        // Get the turnoCaja
        restTurnoCajaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTurnoCaja() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the turnoCaja
        TurnoCaja updatedTurnoCaja = turnoCajaRepository.findById(turnoCaja.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTurnoCaja are not directly saved in db
        em.detach(updatedTurnoCaja);
        updatedTurnoCaja
            .fechaApertura(UPDATED_FECHA_APERTURA)
            .montoApertura(UPDATED_MONTO_APERTURA)
            .fechaCierre(UPDATED_FECHA_CIERRE)
            .montoEfectivoReal(UPDATED_MONTO_EFECTIVO_REAL)
            .montoEsperado(UPDATED_MONTO_ESPERADO)
            .diferencia(UPDATED_DIFERENCIA)
            .observaciones(UPDATED_OBSERVACIONES)
            .estado(UPDATED_ESTADO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(updatedTurnoCaja);

        restTurnoCajaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, turnoCajaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(turnoCajaDTO))
            )
            .andExpect(status().isOk());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTurnoCajaToMatchAllProperties(updatedTurnoCaja);
    }

    @Test
    @Transactional
    void putNonExistingTurnoCaja() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        turnoCaja.setId(longCount.incrementAndGet());

        // Create the TurnoCaja
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTurnoCajaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, turnoCajaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(turnoCajaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTurnoCaja() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        turnoCaja.setId(longCount.incrementAndGet());

        // Create the TurnoCaja
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTurnoCajaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(turnoCajaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTurnoCaja() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        turnoCaja.setId(longCount.incrementAndGet());

        // Create the TurnoCaja
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTurnoCajaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(turnoCajaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTurnoCajaWithPatch() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the turnoCaja using partial update
        TurnoCaja partialUpdatedTurnoCaja = new TurnoCaja();
        partialUpdatedTurnoCaja.setId(turnoCaja.getId());

        partialUpdatedTurnoCaja
            .fechaApertura(UPDATED_FECHA_APERTURA)
            .fechaCierre(UPDATED_FECHA_CIERRE)
            .montoEfectivoReal(UPDATED_MONTO_EFECTIVO_REAL)
            .diferencia(UPDATED_DIFERENCIA);

        restTurnoCajaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTurnoCaja.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTurnoCaja))
            )
            .andExpect(status().isOk());

        // Validate the TurnoCaja in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTurnoCajaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTurnoCaja, turnoCaja),
            getPersistedTurnoCaja(turnoCaja)
        );
    }

    @Test
    @Transactional
    void fullUpdateTurnoCajaWithPatch() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the turnoCaja using partial update
        TurnoCaja partialUpdatedTurnoCaja = new TurnoCaja();
        partialUpdatedTurnoCaja.setId(turnoCaja.getId());

        partialUpdatedTurnoCaja
            .fechaApertura(UPDATED_FECHA_APERTURA)
            .montoApertura(UPDATED_MONTO_APERTURA)
            .fechaCierre(UPDATED_FECHA_CIERRE)
            .montoEfectivoReal(UPDATED_MONTO_EFECTIVO_REAL)
            .montoEsperado(UPDATED_MONTO_ESPERADO)
            .diferencia(UPDATED_DIFERENCIA)
            .observaciones(UPDATED_OBSERVACIONES)
            .estado(UPDATED_ESTADO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restTurnoCajaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTurnoCaja.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTurnoCaja))
            )
            .andExpect(status().isOk());

        // Validate the TurnoCaja in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTurnoCajaUpdatableFieldsEquals(partialUpdatedTurnoCaja, getPersistedTurnoCaja(partialUpdatedTurnoCaja));
    }

    @Test
    @Transactional
    void patchNonExistingTurnoCaja() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        turnoCaja.setId(longCount.incrementAndGet());

        // Create the TurnoCaja
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTurnoCajaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, turnoCajaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(turnoCajaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTurnoCaja() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        turnoCaja.setId(longCount.incrementAndGet());

        // Create the TurnoCaja
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTurnoCajaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(turnoCajaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTurnoCaja() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        turnoCaja.setId(longCount.incrementAndGet());

        // Create the TurnoCaja
        TurnoCajaDTO turnoCajaDTO = turnoCajaMapper.toDto(turnoCaja);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTurnoCajaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(turnoCajaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TurnoCaja in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTurnoCaja() throws Exception {
        // Initialize the database
        insertedTurnoCaja = turnoCajaRepository.saveAndFlush(turnoCaja);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the turnoCaja
        restTurnoCajaMockMvc
            .perform(delete(ENTITY_API_URL_ID, turnoCaja.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return turnoCajaRepository.count();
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

    protected TurnoCaja getPersistedTurnoCaja(TurnoCaja turnoCaja) {
        return turnoCajaRepository.findById(turnoCaja.getId()).orElseThrow();
    }

    protected void assertPersistedTurnoCajaToMatchAllProperties(TurnoCaja expectedTurnoCaja) {
        assertTurnoCajaAllPropertiesEquals(expectedTurnoCaja, getPersistedTurnoCaja(expectedTurnoCaja));
    }

    protected void assertPersistedTurnoCajaToMatchUpdatableProperties(TurnoCaja expectedTurnoCaja) {
        assertTurnoCajaAllUpdatablePropertiesEquals(expectedTurnoCaja, getPersistedTurnoCaja(expectedTurnoCaja));
    }
}
