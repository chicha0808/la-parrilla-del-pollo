package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.PromocionAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.domain.Promocion;
import com.mycompany.myapp.domain.enumeration.TipoDescuento;
import com.mycompany.myapp.repository.PromocionRepository;
import com.mycompany.myapp.service.dto.PromocionDTO;
import com.mycompany.myapp.service.mapper.PromocionMapper;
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
 * Integration tests for the {@link PromocionResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PromocionResourceIT {

    private static final String DEFAULT_CODIGO = "AAAAAAAAAA";
    private static final String UPDATED_CODIGO = "BBBBBBBBBB";

    private static final String DEFAULT_NOMBRE = "AAAAAAAAAA";
    private static final String UPDATED_NOMBRE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPCION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPCION = "BBBBBBBBBB";

    private static final TipoDescuento DEFAULT_TIPO_DESCUENTO = TipoDescuento.PORCENTAJE;
    private static final TipoDescuento UPDATED_TIPO_DESCUENTO = TipoDescuento.MONTO_FIJO;

    private static final BigDecimal DEFAULT_VALOR_DESCUENTO = new BigDecimal(0);
    private static final BigDecimal UPDATED_VALOR_DESCUENTO = new BigDecimal(1);
    private static final BigDecimal SMALLER_VALOR_DESCUENTO = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_MONTO_MINIMO = new BigDecimal(0);
    private static final BigDecimal UPDATED_MONTO_MINIMO = new BigDecimal(1);
    private static final BigDecimal SMALLER_MONTO_MINIMO = new BigDecimal(0 - 1);

    private static final Instant DEFAULT_FECHA_INICIO = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_INICIO = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_FECHA_FIN = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_FIN = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Boolean DEFAULT_SOLO_PARA_LLEVAR = false;
    private static final Boolean UPDATED_SOLO_PARA_LLEVAR = true;

    private static final Boolean DEFAULT_ACTIVO = false;
    private static final Boolean UPDATED_ACTIVO = true;

    private static final String DEFAULT_CREADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_CREADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ACTUALIZADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_ACTUALIZADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/promocions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PromocionRepository promocionRepository;

    @Autowired
    private PromocionMapper promocionMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPromocionMockMvc;

    private Promocion promocion;

    private Promocion insertedPromocion;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Promocion createEntity() {
        return new Promocion()
            .codigo(DEFAULT_CODIGO)
            .nombre(DEFAULT_NOMBRE)
            .descripcion(DEFAULT_DESCRIPCION)
            .tipoDescuento(DEFAULT_TIPO_DESCUENTO)
            .valorDescuento(DEFAULT_VALOR_DESCUENTO)
            .montoMinimo(DEFAULT_MONTO_MINIMO)
            .fechaInicio(DEFAULT_FECHA_INICIO)
            .fechaFin(DEFAULT_FECHA_FIN)
            .soloParaLlevar(DEFAULT_SOLO_PARA_LLEVAR)
            .activo(DEFAULT_ACTIVO)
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
    public static Promocion createUpdatedEntity() {
        return new Promocion()
            .codigo(UPDATED_CODIGO)
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .tipoDescuento(UPDATED_TIPO_DESCUENTO)
            .valorDescuento(UPDATED_VALOR_DESCUENTO)
            .montoMinimo(UPDATED_MONTO_MINIMO)
            .fechaInicio(UPDATED_FECHA_INICIO)
            .fechaFin(UPDATED_FECHA_FIN)
            .soloParaLlevar(UPDATED_SOLO_PARA_LLEVAR)
            .activo(UPDATED_ACTIVO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        promocion = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPromocion != null) {
            promocionRepository.delete(insertedPromocion);
            insertedPromocion = null;
        }
    }

    @Test
    @Transactional
    void createPromocion() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Promocion
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);
        var returnedPromocionDTO = om.readValue(
            restPromocionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PromocionDTO.class
        );

        // Validate the Promocion in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPromocion = promocionMapper.toEntity(returnedPromocionDTO);
        assertPromocionUpdatableFieldsEquals(returnedPromocion, getPersistedPromocion(returnedPromocion));

        insertedPromocion = returnedPromocion;
    }

    @Test
    @Transactional
    void createPromocionWithExistingId() throws Exception {
        // Create the Promocion with an existing ID
        promocion.setId(1L);
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNombreIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        promocion.setNombre(null);

        // Create the Promocion, which fails.
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTipoDescuentoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        promocion.setTipoDescuento(null);

        // Create the Promocion, which fails.
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkValorDescuentoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        promocion.setValorDescuento(null);

        // Create the Promocion, which fails.
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaInicioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        promocion.setFechaInicio(null);

        // Create the Promocion, which fails.
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaFinIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        promocion.setFechaFin(null);

        // Create the Promocion, which fails.
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSoloParaLlevarIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        promocion.setSoloParaLlevar(null);

        // Create the Promocion, which fails.
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActivoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        promocion.setActivo(null);

        // Create the Promocion, which fails.
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        restPromocionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPromocions() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList
        restPromocionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(promocion.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].tipoDescuento").value(hasItem(DEFAULT_TIPO_DESCUENTO.toString())))
            .andExpect(jsonPath("$.[*].valorDescuento").value(hasItem(sameNumber(DEFAULT_VALOR_DESCUENTO))))
            .andExpect(jsonPath("$.[*].montoMinimo").value(hasItem(sameNumber(DEFAULT_MONTO_MINIMO))))
            .andExpect(jsonPath("$.[*].fechaInicio").value(hasItem(DEFAULT_FECHA_INICIO.toString())))
            .andExpect(jsonPath("$.[*].fechaFin").value(hasItem(DEFAULT_FECHA_FIN.toString())))
            .andExpect(jsonPath("$.[*].soloParaLlevar").value(hasItem(DEFAULT_SOLO_PARA_LLEVAR)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @Test
    @Transactional
    void getPromocion() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get the promocion
        restPromocionMockMvc
            .perform(get(ENTITY_API_URL_ID, promocion.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(promocion.getId().intValue()))
            .andExpect(jsonPath("$.codigo").value(DEFAULT_CODIGO))
            .andExpect(jsonPath("$.nombre").value(DEFAULT_NOMBRE))
            .andExpect(jsonPath("$.descripcion").value(DEFAULT_DESCRIPCION))
            .andExpect(jsonPath("$.tipoDescuento").value(DEFAULT_TIPO_DESCUENTO.toString()))
            .andExpect(jsonPath("$.valorDescuento").value(sameNumber(DEFAULT_VALOR_DESCUENTO)))
            .andExpect(jsonPath("$.montoMinimo").value(sameNumber(DEFAULT_MONTO_MINIMO)))
            .andExpect(jsonPath("$.fechaInicio").value(DEFAULT_FECHA_INICIO.toString()))
            .andExpect(jsonPath("$.fechaFin").value(DEFAULT_FECHA_FIN.toString()))
            .andExpect(jsonPath("$.soloParaLlevar").value(DEFAULT_SOLO_PARA_LLEVAR))
            .andExpect(jsonPath("$.activo").value(DEFAULT_ACTIVO))
            .andExpect(jsonPath("$.creadoPor").value(DEFAULT_CREADO_POR))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.actualizadoPor").value(DEFAULT_ACTUALIZADO_POR))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getPromocionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        Long id = promocion.getId();

        defaultPromocionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPromocionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPromocionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPromocionsByCodigoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where codigo equals to
        defaultPromocionFiltering("codigo.equals=" + DEFAULT_CODIGO, "codigo.equals=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllPromocionsByCodigoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where codigo in
        defaultPromocionFiltering("codigo.in=" + DEFAULT_CODIGO + "," + UPDATED_CODIGO, "codigo.in=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllPromocionsByCodigoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where codigo is not null
        defaultPromocionFiltering("codigo.specified=true", "codigo.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByCodigoContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where codigo contains
        defaultPromocionFiltering("codigo.contains=" + DEFAULT_CODIGO, "codigo.contains=" + UPDATED_CODIGO);
    }

    @Test
    @Transactional
    void getAllPromocionsByCodigoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where codigo does not contain
        defaultPromocionFiltering("codigo.doesNotContain=" + UPDATED_CODIGO, "codigo.doesNotContain=" + DEFAULT_CODIGO);
    }

    @Test
    @Transactional
    void getAllPromocionsByNombreIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where nombre equals to
        defaultPromocionFiltering("nombre.equals=" + DEFAULT_NOMBRE, "nombre.equals=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllPromocionsByNombreIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where nombre in
        defaultPromocionFiltering("nombre.in=" + DEFAULT_NOMBRE + "," + UPDATED_NOMBRE, "nombre.in=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllPromocionsByNombreIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where nombre is not null
        defaultPromocionFiltering("nombre.specified=true", "nombre.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByNombreContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where nombre contains
        defaultPromocionFiltering("nombre.contains=" + DEFAULT_NOMBRE, "nombre.contains=" + UPDATED_NOMBRE);
    }

    @Test
    @Transactional
    void getAllPromocionsByNombreNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where nombre does not contain
        defaultPromocionFiltering("nombre.doesNotContain=" + UPDATED_NOMBRE, "nombre.doesNotContain=" + DEFAULT_NOMBRE);
    }

    @Test
    @Transactional
    void getAllPromocionsByDescripcionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where descripcion equals to
        defaultPromocionFiltering("descripcion.equals=" + DEFAULT_DESCRIPCION, "descripcion.equals=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllPromocionsByDescripcionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where descripcion in
        defaultPromocionFiltering(
            "descripcion.in=" + DEFAULT_DESCRIPCION + "," + UPDATED_DESCRIPCION,
            "descripcion.in=" + UPDATED_DESCRIPCION
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByDescripcionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where descripcion is not null
        defaultPromocionFiltering("descripcion.specified=true", "descripcion.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByDescripcionContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where descripcion contains
        defaultPromocionFiltering("descripcion.contains=" + DEFAULT_DESCRIPCION, "descripcion.contains=" + UPDATED_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllPromocionsByDescripcionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where descripcion does not contain
        defaultPromocionFiltering("descripcion.doesNotContain=" + UPDATED_DESCRIPCION, "descripcion.doesNotContain=" + DEFAULT_DESCRIPCION);
    }

    @Test
    @Transactional
    void getAllPromocionsByTipoDescuentoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where tipoDescuento equals to
        defaultPromocionFiltering("tipoDescuento.equals=" + DEFAULT_TIPO_DESCUENTO, "tipoDescuento.equals=" + UPDATED_TIPO_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPromocionsByTipoDescuentoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where tipoDescuento in
        defaultPromocionFiltering(
            "tipoDescuento.in=" + DEFAULT_TIPO_DESCUENTO + "," + UPDATED_TIPO_DESCUENTO,
            "tipoDescuento.in=" + UPDATED_TIPO_DESCUENTO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByTipoDescuentoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where tipoDescuento is not null
        defaultPromocionFiltering("tipoDescuento.specified=true", "tipoDescuento.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByValorDescuentoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where valorDescuento equals to
        defaultPromocionFiltering("valorDescuento.equals=" + DEFAULT_VALOR_DESCUENTO, "valorDescuento.equals=" + UPDATED_VALOR_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPromocionsByValorDescuentoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where valorDescuento in
        defaultPromocionFiltering(
            "valorDescuento.in=" + DEFAULT_VALOR_DESCUENTO + "," + UPDATED_VALOR_DESCUENTO,
            "valorDescuento.in=" + UPDATED_VALOR_DESCUENTO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByValorDescuentoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where valorDescuento is not null
        defaultPromocionFiltering("valorDescuento.specified=true", "valorDescuento.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByValorDescuentoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where valorDescuento is greater than or equal to
        defaultPromocionFiltering(
            "valorDescuento.greaterThanOrEqual=" + DEFAULT_VALOR_DESCUENTO,
            "valorDescuento.greaterThanOrEqual=" + UPDATED_VALOR_DESCUENTO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByValorDescuentoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where valorDescuento is less than or equal to
        defaultPromocionFiltering(
            "valorDescuento.lessThanOrEqual=" + DEFAULT_VALOR_DESCUENTO,
            "valorDescuento.lessThanOrEqual=" + SMALLER_VALOR_DESCUENTO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByValorDescuentoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where valorDescuento is less than
        defaultPromocionFiltering(
            "valorDescuento.lessThan=" + UPDATED_VALOR_DESCUENTO,
            "valorDescuento.lessThan=" + DEFAULT_VALOR_DESCUENTO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByValorDescuentoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where valorDescuento is greater than
        defaultPromocionFiltering(
            "valorDescuento.greaterThan=" + SMALLER_VALOR_DESCUENTO,
            "valorDescuento.greaterThan=" + DEFAULT_VALOR_DESCUENTO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByMontoMinimoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where montoMinimo equals to
        defaultPromocionFiltering("montoMinimo.equals=" + DEFAULT_MONTO_MINIMO, "montoMinimo.equals=" + UPDATED_MONTO_MINIMO);
    }

    @Test
    @Transactional
    void getAllPromocionsByMontoMinimoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where montoMinimo in
        defaultPromocionFiltering(
            "montoMinimo.in=" + DEFAULT_MONTO_MINIMO + "," + UPDATED_MONTO_MINIMO,
            "montoMinimo.in=" + UPDATED_MONTO_MINIMO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByMontoMinimoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where montoMinimo is not null
        defaultPromocionFiltering("montoMinimo.specified=true", "montoMinimo.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByMontoMinimoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where montoMinimo is greater than or equal to
        defaultPromocionFiltering(
            "montoMinimo.greaterThanOrEqual=" + DEFAULT_MONTO_MINIMO,
            "montoMinimo.greaterThanOrEqual=" + UPDATED_MONTO_MINIMO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByMontoMinimoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where montoMinimo is less than or equal to
        defaultPromocionFiltering(
            "montoMinimo.lessThanOrEqual=" + DEFAULT_MONTO_MINIMO,
            "montoMinimo.lessThanOrEqual=" + SMALLER_MONTO_MINIMO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByMontoMinimoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where montoMinimo is less than
        defaultPromocionFiltering("montoMinimo.lessThan=" + UPDATED_MONTO_MINIMO, "montoMinimo.lessThan=" + DEFAULT_MONTO_MINIMO);
    }

    @Test
    @Transactional
    void getAllPromocionsByMontoMinimoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where montoMinimo is greater than
        defaultPromocionFiltering("montoMinimo.greaterThan=" + SMALLER_MONTO_MINIMO, "montoMinimo.greaterThan=" + DEFAULT_MONTO_MINIMO);
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaInicioIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaInicio equals to
        defaultPromocionFiltering("fechaInicio.equals=" + DEFAULT_FECHA_INICIO, "fechaInicio.equals=" + UPDATED_FECHA_INICIO);
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaInicioIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaInicio in
        defaultPromocionFiltering(
            "fechaInicio.in=" + DEFAULT_FECHA_INICIO + "," + UPDATED_FECHA_INICIO,
            "fechaInicio.in=" + UPDATED_FECHA_INICIO
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaInicioIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaInicio is not null
        defaultPromocionFiltering("fechaInicio.specified=true", "fechaInicio.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaFinIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaFin equals to
        defaultPromocionFiltering("fechaFin.equals=" + DEFAULT_FECHA_FIN, "fechaFin.equals=" + UPDATED_FECHA_FIN);
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaFinIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaFin in
        defaultPromocionFiltering("fechaFin.in=" + DEFAULT_FECHA_FIN + "," + UPDATED_FECHA_FIN, "fechaFin.in=" + UPDATED_FECHA_FIN);
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaFinIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaFin is not null
        defaultPromocionFiltering("fechaFin.specified=true", "fechaFin.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsBySoloParaLlevarIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where soloParaLlevar equals to
        defaultPromocionFiltering("soloParaLlevar.equals=" + DEFAULT_SOLO_PARA_LLEVAR, "soloParaLlevar.equals=" + UPDATED_SOLO_PARA_LLEVAR);
    }

    @Test
    @Transactional
    void getAllPromocionsBySoloParaLlevarIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where soloParaLlevar in
        defaultPromocionFiltering(
            "soloParaLlevar.in=" + DEFAULT_SOLO_PARA_LLEVAR + "," + UPDATED_SOLO_PARA_LLEVAR,
            "soloParaLlevar.in=" + UPDATED_SOLO_PARA_LLEVAR
        );
    }

    @Test
    @Transactional
    void getAllPromocionsBySoloParaLlevarIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where soloParaLlevar is not null
        defaultPromocionFiltering("soloParaLlevar.specified=true", "soloParaLlevar.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByActivoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where activo equals to
        defaultPromocionFiltering("activo.equals=" + DEFAULT_ACTIVO, "activo.equals=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllPromocionsByActivoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where activo in
        defaultPromocionFiltering("activo.in=" + DEFAULT_ACTIVO + "," + UPDATED_ACTIVO, "activo.in=" + UPDATED_ACTIVO);
    }

    @Test
    @Transactional
    void getAllPromocionsByActivoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where activo is not null
        defaultPromocionFiltering("activo.specified=true", "activo.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByCreadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where creadoPor equals to
        defaultPromocionFiltering("creadoPor.equals=" + DEFAULT_CREADO_POR, "creadoPor.equals=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPromocionsByCreadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where creadoPor in
        defaultPromocionFiltering("creadoPor.in=" + DEFAULT_CREADO_POR + "," + UPDATED_CREADO_POR, "creadoPor.in=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPromocionsByCreadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where creadoPor is not null
        defaultPromocionFiltering("creadoPor.specified=true", "creadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByCreadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where creadoPor contains
        defaultPromocionFiltering("creadoPor.contains=" + DEFAULT_CREADO_POR, "creadoPor.contains=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPromocionsByCreadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where creadoPor does not contain
        defaultPromocionFiltering("creadoPor.doesNotContain=" + UPDATED_CREADO_POR, "creadoPor.doesNotContain=" + DEFAULT_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaCreacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaCreacion equals to
        defaultPromocionFiltering("fechaCreacion.equals=" + DEFAULT_FECHA_CREACION, "fechaCreacion.equals=" + UPDATED_FECHA_CREACION);
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaCreacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaCreacion in
        defaultPromocionFiltering(
            "fechaCreacion.in=" + DEFAULT_FECHA_CREACION + "," + UPDATED_FECHA_CREACION,
            "fechaCreacion.in=" + UPDATED_FECHA_CREACION
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaCreacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaCreacion is not null
        defaultPromocionFiltering("fechaCreacion.specified=true", "fechaCreacion.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByActualizadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where actualizadoPor equals to
        defaultPromocionFiltering("actualizadoPor.equals=" + DEFAULT_ACTUALIZADO_POR, "actualizadoPor.equals=" + UPDATED_ACTUALIZADO_POR);
    }

    @Test
    @Transactional
    void getAllPromocionsByActualizadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where actualizadoPor in
        defaultPromocionFiltering(
            "actualizadoPor.in=" + DEFAULT_ACTUALIZADO_POR + "," + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.in=" + UPDATED_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByActualizadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where actualizadoPor is not null
        defaultPromocionFiltering("actualizadoPor.specified=true", "actualizadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByActualizadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where actualizadoPor contains
        defaultPromocionFiltering(
            "actualizadoPor.contains=" + DEFAULT_ACTUALIZADO_POR,
            "actualizadoPor.contains=" + UPDATED_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByActualizadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where actualizadoPor does not contain
        defaultPromocionFiltering(
            "actualizadoPor.doesNotContain=" + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.doesNotContain=" + DEFAULT_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaActualizacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaActualizacion equals to
        defaultPromocionFiltering(
            "fechaActualizacion.equals=" + DEFAULT_FECHA_ACTUALIZACION,
            "fechaActualizacion.equals=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaActualizacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaActualizacion in
        defaultPromocionFiltering(
            "fechaActualizacion.in=" + DEFAULT_FECHA_ACTUALIZACION + "," + UPDATED_FECHA_ACTUALIZACION,
            "fechaActualizacion.in=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllPromocionsByFechaActualizacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        // Get all the promocionList where fechaActualizacion is not null
        defaultPromocionFiltering("fechaActualizacion.specified=true", "fechaActualizacion.specified=false");
    }

    @Test
    @Transactional
    void getAllPromocionsByPedidosIsEqualToSomething() throws Exception {
        Pedido pedidos;
        if (TestUtil.findAll(em, Pedido.class).isEmpty()) {
            promocionRepository.saveAndFlush(promocion);
            pedidos = PedidoResourceIT.createEntity();
        } else {
            pedidos = TestUtil.findAll(em, Pedido.class).get(0);
        }
        em.persist(pedidos);
        em.flush();
        promocion.addPedidos(pedidos);
        promocionRepository.saveAndFlush(promocion);
        Long pedidosId = pedidos.getId();
        // Get all the promocionList where pedidos equals to pedidosId
        defaultPromocionShouldBeFound("pedidosId.equals=" + pedidosId);

        // Get all the promocionList where pedidos equals to (pedidosId + 1)
        defaultPromocionShouldNotBeFound("pedidosId.equals=" + (pedidosId + 1));
    }

    private void defaultPromocionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPromocionShouldBeFound(shouldBeFound);
        defaultPromocionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPromocionShouldBeFound(String filter) throws Exception {
        restPromocionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(promocion.getId().intValue())))
            .andExpect(jsonPath("$.[*].codigo").value(hasItem(DEFAULT_CODIGO)))
            .andExpect(jsonPath("$.[*].nombre").value(hasItem(DEFAULT_NOMBRE)))
            .andExpect(jsonPath("$.[*].descripcion").value(hasItem(DEFAULT_DESCRIPCION)))
            .andExpect(jsonPath("$.[*].tipoDescuento").value(hasItem(DEFAULT_TIPO_DESCUENTO.toString())))
            .andExpect(jsonPath("$.[*].valorDescuento").value(hasItem(sameNumber(DEFAULT_VALOR_DESCUENTO))))
            .andExpect(jsonPath("$.[*].montoMinimo").value(hasItem(sameNumber(DEFAULT_MONTO_MINIMO))))
            .andExpect(jsonPath("$.[*].fechaInicio").value(hasItem(DEFAULT_FECHA_INICIO.toString())))
            .andExpect(jsonPath("$.[*].fechaFin").value(hasItem(DEFAULT_FECHA_FIN.toString())))
            .andExpect(jsonPath("$.[*].soloParaLlevar").value(hasItem(DEFAULT_SOLO_PARA_LLEVAR)))
            .andExpect(jsonPath("$.[*].activo").value(hasItem(DEFAULT_ACTIVO)))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));

        // Check, that the count call also returns 1
        restPromocionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPromocionShouldNotBeFound(String filter) throws Exception {
        restPromocionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPromocionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPromocion() throws Exception {
        // Get the promocion
        restPromocionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPromocion() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the promocion
        Promocion updatedPromocion = promocionRepository.findById(promocion.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPromocion are not directly saved in db
        em.detach(updatedPromocion);
        updatedPromocion
            .codigo(UPDATED_CODIGO)
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .tipoDescuento(UPDATED_TIPO_DESCUENTO)
            .valorDescuento(UPDATED_VALOR_DESCUENTO)
            .montoMinimo(UPDATED_MONTO_MINIMO)
            .fechaInicio(UPDATED_FECHA_INICIO)
            .fechaFin(UPDATED_FECHA_FIN)
            .soloParaLlevar(UPDATED_SOLO_PARA_LLEVAR)
            .activo(UPDATED_ACTIVO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        PromocionDTO promocionDTO = promocionMapper.toDto(updatedPromocion);

        restPromocionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, promocionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(promocionDTO))
            )
            .andExpect(status().isOk());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPromocionToMatchAllProperties(updatedPromocion);
    }

    @Test
    @Transactional
    void putNonExistingPromocion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        promocion.setId(longCount.incrementAndGet());

        // Create the Promocion
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPromocionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, promocionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(promocionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPromocion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        promocion.setId(longCount.incrementAndGet());

        // Create the Promocion
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPromocionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(promocionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPromocion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        promocion.setId(longCount.incrementAndGet());

        // Create the Promocion
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPromocionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePromocionWithPatch() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the promocion using partial update
        Promocion partialUpdatedPromocion = new Promocion();
        partialUpdatedPromocion.setId(promocion.getId());

        partialUpdatedPromocion
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .tipoDescuento(UPDATED_TIPO_DESCUENTO)
            .montoMinimo(UPDATED_MONTO_MINIMO)
            .fechaFin(UPDATED_FECHA_FIN)
            .soloParaLlevar(UPDATED_SOLO_PARA_LLEVAR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restPromocionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPromocion.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPromocion))
            )
            .andExpect(status().isOk());

        // Validate the Promocion in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPromocionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPromocion, promocion),
            getPersistedPromocion(promocion)
        );
    }

    @Test
    @Transactional
    void fullUpdatePromocionWithPatch() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the promocion using partial update
        Promocion partialUpdatedPromocion = new Promocion();
        partialUpdatedPromocion.setId(promocion.getId());

        partialUpdatedPromocion
            .codigo(UPDATED_CODIGO)
            .nombre(UPDATED_NOMBRE)
            .descripcion(UPDATED_DESCRIPCION)
            .tipoDescuento(UPDATED_TIPO_DESCUENTO)
            .valorDescuento(UPDATED_VALOR_DESCUENTO)
            .montoMinimo(UPDATED_MONTO_MINIMO)
            .fechaInicio(UPDATED_FECHA_INICIO)
            .fechaFin(UPDATED_FECHA_FIN)
            .soloParaLlevar(UPDATED_SOLO_PARA_LLEVAR)
            .activo(UPDATED_ACTIVO)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restPromocionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPromocion.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPromocion))
            )
            .andExpect(status().isOk());

        // Validate the Promocion in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPromocionUpdatableFieldsEquals(partialUpdatedPromocion, getPersistedPromocion(partialUpdatedPromocion));
    }

    @Test
    @Transactional
    void patchNonExistingPromocion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        promocion.setId(longCount.incrementAndGet());

        // Create the Promocion
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPromocionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, promocionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(promocionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPromocion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        promocion.setId(longCount.incrementAndGet());

        // Create the Promocion
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPromocionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(promocionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPromocion() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        promocion.setId(longCount.incrementAndGet());

        // Create the Promocion
        PromocionDTO promocionDTO = promocionMapper.toDto(promocion);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPromocionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(promocionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Promocion in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePromocion() throws Exception {
        // Initialize the database
        insertedPromocion = promocionRepository.saveAndFlush(promocion);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the promocion
        restPromocionMockMvc
            .perform(delete(ENTITY_API_URL_ID, promocion.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return promocionRepository.count();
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

    protected Promocion getPersistedPromocion(Promocion promocion) {
        return promocionRepository.findById(promocion.getId()).orElseThrow();
    }

    protected void assertPersistedPromocionToMatchAllProperties(Promocion expectedPromocion) {
        assertPromocionAllPropertiesEquals(expectedPromocion, getPersistedPromocion(expectedPromocion));
    }

    protected void assertPersistedPromocionToMatchUpdatableProperties(Promocion expectedPromocion) {
        assertPromocionAllUpdatablePropertiesEquals(expectedPromocion, getPersistedPromocion(expectedPromocion));
    }
}
