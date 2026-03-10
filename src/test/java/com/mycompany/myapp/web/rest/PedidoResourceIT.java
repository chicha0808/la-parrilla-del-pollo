package com.mycompany.myapp.web.rest;

import static com.mycompany.myapp.domain.PedidoAsserts.*;
import static com.mycompany.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.mycompany.myapp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mycompany.myapp.IntegrationTest;
import com.mycompany.myapp.domain.Cliente;
import com.mycompany.myapp.domain.DireccionDelivery;
import com.mycompany.myapp.domain.Mesa;
import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.domain.Promocion;
import com.mycompany.myapp.domain.TurnoCaja;
import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.domain.enumeration.EstadoPedido;
import com.mycompany.myapp.domain.enumeration.TipoPedido;
import com.mycompany.myapp.repository.PedidoRepository;
import com.mycompany.myapp.service.PedidoService;
import com.mycompany.myapp.service.dto.PedidoDTO;
import com.mycompany.myapp.service.mapper.PedidoMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link PedidoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class PedidoResourceIT {

    private static final String DEFAULT_NUMERO_PEDIDO = "AAAAAAAAAA";
    private static final String UPDATED_NUMERO_PEDIDO = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_HORA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_HORA = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final TipoPedido DEFAULT_TIPO_PEDIDO = TipoPedido.EN_LOCAL;
    private static final TipoPedido UPDATED_TIPO_PEDIDO = TipoPedido.PARA_LLEVAR;

    private static final EstadoPedido DEFAULT_ESTADO_PEDIDO = EstadoPedido.PENDIENTE;
    private static final EstadoPedido UPDATED_ESTADO_PEDIDO = EstadoPedido.EN_PREPARACION;

    private static final BigDecimal DEFAULT_SUBTOTAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_SUBTOTAL = new BigDecimal(1);
    private static final BigDecimal SMALLER_SUBTOTAL = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_DESCUENTO = new BigDecimal(0);
    private static final BigDecimal UPDATED_DESCUENTO = new BigDecimal(1);
    private static final BigDecimal SMALLER_DESCUENTO = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_TOTAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_TOTAL = new BigDecimal(1);
    private static final BigDecimal SMALLER_TOTAL = new BigDecimal(0 - 1);

    private static final String DEFAULT_OBSERVACIONES = "AAAAAAAAAA";
    private static final String UPDATED_OBSERVACIONES = "BBBBBBBBBB";

    private static final Integer DEFAULT_NUMERO_PAX = 1;
    private static final Integer UPDATED_NUMERO_PAX = 2;
    private static final Integer SMALLER_NUMERO_PAX = 1 - 1;

    private static final Instant DEFAULT_HORA_ENTREGA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_HORA_ENTREGA = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_CREADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_CREACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_CREACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ACTUALIZADO_POR = "AAAAAAAAAA";
    private static final String UPDATED_ACTUALIZADO_POR = "BBBBBBBBBB";

    private static final Instant DEFAULT_FECHA_ACTUALIZACION = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA_ACTUALIZACION = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/pedidos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Mock
    private PedidoRepository pedidoRepositoryMock;

    @Autowired
    private PedidoMapper pedidoMapper;

    @Mock
    private PedidoService pedidoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPedidoMockMvc;

    private Pedido pedido;

    private Pedido insertedPedido;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Pedido createEntity() {
        return new Pedido()
            .numeroPedido(DEFAULT_NUMERO_PEDIDO)
            .fechaHora(DEFAULT_FECHA_HORA)
            .tipoPedido(DEFAULT_TIPO_PEDIDO)
            .estadoPedido(DEFAULT_ESTADO_PEDIDO)
            .subtotal(DEFAULT_SUBTOTAL)
            .descuento(DEFAULT_DESCUENTO)
            .total(DEFAULT_TOTAL)
            .observaciones(DEFAULT_OBSERVACIONES)
            .numeroPax(DEFAULT_NUMERO_PAX)
            .horaEntrega(DEFAULT_HORA_ENTREGA)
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
    public static Pedido createUpdatedEntity() {
        return new Pedido()
            .numeroPedido(UPDATED_NUMERO_PEDIDO)
            .fechaHora(UPDATED_FECHA_HORA)
            .tipoPedido(UPDATED_TIPO_PEDIDO)
            .estadoPedido(UPDATED_ESTADO_PEDIDO)
            .subtotal(UPDATED_SUBTOTAL)
            .descuento(UPDATED_DESCUENTO)
            .total(UPDATED_TOTAL)
            .observaciones(UPDATED_OBSERVACIONES)
            .numeroPax(UPDATED_NUMERO_PAX)
            .horaEntrega(UPDATED_HORA_ENTREGA)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
    }

    @BeforeEach
    void initTest() {
        pedido = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPedido != null) {
            pedidoRepository.delete(insertedPedido);
            insertedPedido = null;
        }
    }

    @Test
    @Transactional
    void createPedido() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Pedido
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);
        var returnedPedidoDTO = om.readValue(
            restPedidoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PedidoDTO.class
        );

        // Validate the Pedido in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPedido = pedidoMapper.toEntity(returnedPedidoDTO);
        assertPedidoUpdatableFieldsEquals(returnedPedido, getPersistedPedido(returnedPedido));

        insertedPedido = returnedPedido;
    }

    @Test
    @Transactional
    void createPedidoWithExistingId() throws Exception {
        // Create the Pedido with an existing ID
        pedido.setId(1L);
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNumeroPedidoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pedido.setNumeroPedido(null);

        // Create the Pedido, which fails.
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        restPedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFechaHoraIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pedido.setFechaHora(null);

        // Create the Pedido, which fails.
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        restPedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTipoPedidoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pedido.setTipoPedido(null);

        // Create the Pedido, which fails.
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        restPedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoPedidoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pedido.setEstadoPedido(null);

        // Create the Pedido, which fails.
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        restPedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSubtotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pedido.setSubtotal(null);

        // Create the Pedido, which fails.
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        restPedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        pedido.setTotal(null);

        // Create the Pedido, which fails.
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        restPedidoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPedidos() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList
        restPedidoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(pedido.getId().intValue())))
            .andExpect(jsonPath("$.[*].numeroPedido").value(hasItem(DEFAULT_NUMERO_PEDIDO)))
            .andExpect(jsonPath("$.[*].fechaHora").value(hasItem(DEFAULT_FECHA_HORA.toString())))
            .andExpect(jsonPath("$.[*].tipoPedido").value(hasItem(DEFAULT_TIPO_PEDIDO.toString())))
            .andExpect(jsonPath("$.[*].estadoPedido").value(hasItem(DEFAULT_ESTADO_PEDIDO.toString())))
            .andExpect(jsonPath("$.[*].subtotal").value(hasItem(sameNumber(DEFAULT_SUBTOTAL))))
            .andExpect(jsonPath("$.[*].descuento").value(hasItem(sameNumber(DEFAULT_DESCUENTO))))
            .andExpect(jsonPath("$.[*].total").value(hasItem(sameNumber(DEFAULT_TOTAL))))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)))
            .andExpect(jsonPath("$.[*].numeroPax").value(hasItem(DEFAULT_NUMERO_PAX)))
            .andExpect(jsonPath("$.[*].horaEntrega").value(hasItem(DEFAULT_HORA_ENTREGA.toString())))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPedidosWithEagerRelationshipsIsEnabled() throws Exception {
        when(pedidoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPedidoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(pedidoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPedidosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(pedidoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPedidoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(pedidoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getPedido() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get the pedido
        restPedidoMockMvc
            .perform(get(ENTITY_API_URL_ID, pedido.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(pedido.getId().intValue()))
            .andExpect(jsonPath("$.numeroPedido").value(DEFAULT_NUMERO_PEDIDO))
            .andExpect(jsonPath("$.fechaHora").value(DEFAULT_FECHA_HORA.toString()))
            .andExpect(jsonPath("$.tipoPedido").value(DEFAULT_TIPO_PEDIDO.toString()))
            .andExpect(jsonPath("$.estadoPedido").value(DEFAULT_ESTADO_PEDIDO.toString()))
            .andExpect(jsonPath("$.subtotal").value(sameNumber(DEFAULT_SUBTOTAL)))
            .andExpect(jsonPath("$.descuento").value(sameNumber(DEFAULT_DESCUENTO)))
            .andExpect(jsonPath("$.total").value(sameNumber(DEFAULT_TOTAL)))
            .andExpect(jsonPath("$.observaciones").value(DEFAULT_OBSERVACIONES))
            .andExpect(jsonPath("$.numeroPax").value(DEFAULT_NUMERO_PAX))
            .andExpect(jsonPath("$.horaEntrega").value(DEFAULT_HORA_ENTREGA.toString()))
            .andExpect(jsonPath("$.creadoPor").value(DEFAULT_CREADO_POR))
            .andExpect(jsonPath("$.fechaCreacion").value(DEFAULT_FECHA_CREACION.toString()))
            .andExpect(jsonPath("$.actualizadoPor").value(DEFAULT_ACTUALIZADO_POR))
            .andExpect(jsonPath("$.fechaActualizacion").value(DEFAULT_FECHA_ACTUALIZACION.toString()));
    }

    @Test
    @Transactional
    void getPedidosByIdFiltering() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        Long id = pedido.getId();

        defaultPedidoFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPedidoFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPedidoFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPedidoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPedido equals to
        defaultPedidoFiltering("numeroPedido.equals=" + DEFAULT_NUMERO_PEDIDO, "numeroPedido.equals=" + UPDATED_NUMERO_PEDIDO);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPedidoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPedido in
        defaultPedidoFiltering(
            "numeroPedido.in=" + DEFAULT_NUMERO_PEDIDO + "," + UPDATED_NUMERO_PEDIDO,
            "numeroPedido.in=" + UPDATED_NUMERO_PEDIDO
        );
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPedidoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPedido is not null
        defaultPedidoFiltering("numeroPedido.specified=true", "numeroPedido.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPedidoContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPedido contains
        defaultPedidoFiltering("numeroPedido.contains=" + DEFAULT_NUMERO_PEDIDO, "numeroPedido.contains=" + UPDATED_NUMERO_PEDIDO);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPedidoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPedido does not contain
        defaultPedidoFiltering(
            "numeroPedido.doesNotContain=" + UPDATED_NUMERO_PEDIDO,
            "numeroPedido.doesNotContain=" + DEFAULT_NUMERO_PEDIDO
        );
    }

    @Test
    @Transactional
    void getAllPedidosByFechaHoraIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaHora equals to
        defaultPedidoFiltering("fechaHora.equals=" + DEFAULT_FECHA_HORA, "fechaHora.equals=" + UPDATED_FECHA_HORA);
    }

    @Test
    @Transactional
    void getAllPedidosByFechaHoraIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaHora in
        defaultPedidoFiltering("fechaHora.in=" + DEFAULT_FECHA_HORA + "," + UPDATED_FECHA_HORA, "fechaHora.in=" + UPDATED_FECHA_HORA);
    }

    @Test
    @Transactional
    void getAllPedidosByFechaHoraIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaHora is not null
        defaultPedidoFiltering("fechaHora.specified=true", "fechaHora.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByTipoPedidoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where tipoPedido equals to
        defaultPedidoFiltering("tipoPedido.equals=" + DEFAULT_TIPO_PEDIDO, "tipoPedido.equals=" + UPDATED_TIPO_PEDIDO);
    }

    @Test
    @Transactional
    void getAllPedidosByTipoPedidoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where tipoPedido in
        defaultPedidoFiltering("tipoPedido.in=" + DEFAULT_TIPO_PEDIDO + "," + UPDATED_TIPO_PEDIDO, "tipoPedido.in=" + UPDATED_TIPO_PEDIDO);
    }

    @Test
    @Transactional
    void getAllPedidosByTipoPedidoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where tipoPedido is not null
        defaultPedidoFiltering("tipoPedido.specified=true", "tipoPedido.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByEstadoPedidoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where estadoPedido equals to
        defaultPedidoFiltering("estadoPedido.equals=" + DEFAULT_ESTADO_PEDIDO, "estadoPedido.equals=" + UPDATED_ESTADO_PEDIDO);
    }

    @Test
    @Transactional
    void getAllPedidosByEstadoPedidoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where estadoPedido in
        defaultPedidoFiltering(
            "estadoPedido.in=" + DEFAULT_ESTADO_PEDIDO + "," + UPDATED_ESTADO_PEDIDO,
            "estadoPedido.in=" + UPDATED_ESTADO_PEDIDO
        );
    }

    @Test
    @Transactional
    void getAllPedidosByEstadoPedidoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where estadoPedido is not null
        defaultPedidoFiltering("estadoPedido.specified=true", "estadoPedido.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosBySubtotalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where subtotal equals to
        defaultPedidoFiltering("subtotal.equals=" + DEFAULT_SUBTOTAL, "subtotal.equals=" + UPDATED_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosBySubtotalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where subtotal in
        defaultPedidoFiltering("subtotal.in=" + DEFAULT_SUBTOTAL + "," + UPDATED_SUBTOTAL, "subtotal.in=" + UPDATED_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosBySubtotalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where subtotal is not null
        defaultPedidoFiltering("subtotal.specified=true", "subtotal.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosBySubtotalIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where subtotal is greater than or equal to
        defaultPedidoFiltering("subtotal.greaterThanOrEqual=" + DEFAULT_SUBTOTAL, "subtotal.greaterThanOrEqual=" + UPDATED_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosBySubtotalIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where subtotal is less than or equal to
        defaultPedidoFiltering("subtotal.lessThanOrEqual=" + DEFAULT_SUBTOTAL, "subtotal.lessThanOrEqual=" + SMALLER_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosBySubtotalIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where subtotal is less than
        defaultPedidoFiltering("subtotal.lessThan=" + UPDATED_SUBTOTAL, "subtotal.lessThan=" + DEFAULT_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosBySubtotalIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where subtotal is greater than
        defaultPedidoFiltering("subtotal.greaterThan=" + SMALLER_SUBTOTAL, "subtotal.greaterThan=" + DEFAULT_SUBTOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosByDescuentoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where descuento equals to
        defaultPedidoFiltering("descuento.equals=" + DEFAULT_DESCUENTO, "descuento.equals=" + UPDATED_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPedidosByDescuentoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where descuento in
        defaultPedidoFiltering("descuento.in=" + DEFAULT_DESCUENTO + "," + UPDATED_DESCUENTO, "descuento.in=" + UPDATED_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPedidosByDescuentoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where descuento is not null
        defaultPedidoFiltering("descuento.specified=true", "descuento.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByDescuentoIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where descuento is greater than or equal to
        defaultPedidoFiltering("descuento.greaterThanOrEqual=" + DEFAULT_DESCUENTO, "descuento.greaterThanOrEqual=" + UPDATED_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPedidosByDescuentoIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where descuento is less than or equal to
        defaultPedidoFiltering("descuento.lessThanOrEqual=" + DEFAULT_DESCUENTO, "descuento.lessThanOrEqual=" + SMALLER_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPedidosByDescuentoIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where descuento is less than
        defaultPedidoFiltering("descuento.lessThan=" + UPDATED_DESCUENTO, "descuento.lessThan=" + DEFAULT_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPedidosByDescuentoIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where descuento is greater than
        defaultPedidoFiltering("descuento.greaterThan=" + SMALLER_DESCUENTO, "descuento.greaterThan=" + DEFAULT_DESCUENTO);
    }

    @Test
    @Transactional
    void getAllPedidosByTotalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where total equals to
        defaultPedidoFiltering("total.equals=" + DEFAULT_TOTAL, "total.equals=" + UPDATED_TOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosByTotalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where total in
        defaultPedidoFiltering("total.in=" + DEFAULT_TOTAL + "," + UPDATED_TOTAL, "total.in=" + UPDATED_TOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosByTotalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where total is not null
        defaultPedidoFiltering("total.specified=true", "total.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByTotalIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where total is greater than or equal to
        defaultPedidoFiltering("total.greaterThanOrEqual=" + DEFAULT_TOTAL, "total.greaterThanOrEqual=" + UPDATED_TOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosByTotalIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where total is less than or equal to
        defaultPedidoFiltering("total.lessThanOrEqual=" + DEFAULT_TOTAL, "total.lessThanOrEqual=" + SMALLER_TOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosByTotalIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where total is less than
        defaultPedidoFiltering("total.lessThan=" + UPDATED_TOTAL, "total.lessThan=" + DEFAULT_TOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosByTotalIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where total is greater than
        defaultPedidoFiltering("total.greaterThan=" + SMALLER_TOTAL, "total.greaterThan=" + DEFAULT_TOTAL);
    }

    @Test
    @Transactional
    void getAllPedidosByObservacionesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where observaciones equals to
        defaultPedidoFiltering("observaciones.equals=" + DEFAULT_OBSERVACIONES, "observaciones.equals=" + UPDATED_OBSERVACIONES);
    }

    @Test
    @Transactional
    void getAllPedidosByObservacionesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where observaciones in
        defaultPedidoFiltering(
            "observaciones.in=" + DEFAULT_OBSERVACIONES + "," + UPDATED_OBSERVACIONES,
            "observaciones.in=" + UPDATED_OBSERVACIONES
        );
    }

    @Test
    @Transactional
    void getAllPedidosByObservacionesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where observaciones is not null
        defaultPedidoFiltering("observaciones.specified=true", "observaciones.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByObservacionesContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where observaciones contains
        defaultPedidoFiltering("observaciones.contains=" + DEFAULT_OBSERVACIONES, "observaciones.contains=" + UPDATED_OBSERVACIONES);
    }

    @Test
    @Transactional
    void getAllPedidosByObservacionesNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where observaciones does not contain
        defaultPedidoFiltering(
            "observaciones.doesNotContain=" + UPDATED_OBSERVACIONES,
            "observaciones.doesNotContain=" + DEFAULT_OBSERVACIONES
        );
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPaxIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPax equals to
        defaultPedidoFiltering("numeroPax.equals=" + DEFAULT_NUMERO_PAX, "numeroPax.equals=" + UPDATED_NUMERO_PAX);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPaxIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPax in
        defaultPedidoFiltering("numeroPax.in=" + DEFAULT_NUMERO_PAX + "," + UPDATED_NUMERO_PAX, "numeroPax.in=" + UPDATED_NUMERO_PAX);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPaxIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPax is not null
        defaultPedidoFiltering("numeroPax.specified=true", "numeroPax.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPaxIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPax is greater than or equal to
        defaultPedidoFiltering("numeroPax.greaterThanOrEqual=" + DEFAULT_NUMERO_PAX, "numeroPax.greaterThanOrEqual=" + UPDATED_NUMERO_PAX);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPaxIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPax is less than or equal to
        defaultPedidoFiltering("numeroPax.lessThanOrEqual=" + DEFAULT_NUMERO_PAX, "numeroPax.lessThanOrEqual=" + SMALLER_NUMERO_PAX);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPaxIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPax is less than
        defaultPedidoFiltering("numeroPax.lessThan=" + UPDATED_NUMERO_PAX, "numeroPax.lessThan=" + DEFAULT_NUMERO_PAX);
    }

    @Test
    @Transactional
    void getAllPedidosByNumeroPaxIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where numeroPax is greater than
        defaultPedidoFiltering("numeroPax.greaterThan=" + SMALLER_NUMERO_PAX, "numeroPax.greaterThan=" + DEFAULT_NUMERO_PAX);
    }

    @Test
    @Transactional
    void getAllPedidosByHoraEntregaIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where horaEntrega equals to
        defaultPedidoFiltering("horaEntrega.equals=" + DEFAULT_HORA_ENTREGA, "horaEntrega.equals=" + UPDATED_HORA_ENTREGA);
    }

    @Test
    @Transactional
    void getAllPedidosByHoraEntregaIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where horaEntrega in
        defaultPedidoFiltering(
            "horaEntrega.in=" + DEFAULT_HORA_ENTREGA + "," + UPDATED_HORA_ENTREGA,
            "horaEntrega.in=" + UPDATED_HORA_ENTREGA
        );
    }

    @Test
    @Transactional
    void getAllPedidosByHoraEntregaIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where horaEntrega is not null
        defaultPedidoFiltering("horaEntrega.specified=true", "horaEntrega.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByCreadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where creadoPor equals to
        defaultPedidoFiltering("creadoPor.equals=" + DEFAULT_CREADO_POR, "creadoPor.equals=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPedidosByCreadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where creadoPor in
        defaultPedidoFiltering("creadoPor.in=" + DEFAULT_CREADO_POR + "," + UPDATED_CREADO_POR, "creadoPor.in=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPedidosByCreadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where creadoPor is not null
        defaultPedidoFiltering("creadoPor.specified=true", "creadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByCreadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where creadoPor contains
        defaultPedidoFiltering("creadoPor.contains=" + DEFAULT_CREADO_POR, "creadoPor.contains=" + UPDATED_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPedidosByCreadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where creadoPor does not contain
        defaultPedidoFiltering("creadoPor.doesNotContain=" + UPDATED_CREADO_POR, "creadoPor.doesNotContain=" + DEFAULT_CREADO_POR);
    }

    @Test
    @Transactional
    void getAllPedidosByFechaCreacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaCreacion equals to
        defaultPedidoFiltering("fechaCreacion.equals=" + DEFAULT_FECHA_CREACION, "fechaCreacion.equals=" + UPDATED_FECHA_CREACION);
    }

    @Test
    @Transactional
    void getAllPedidosByFechaCreacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaCreacion in
        defaultPedidoFiltering(
            "fechaCreacion.in=" + DEFAULT_FECHA_CREACION + "," + UPDATED_FECHA_CREACION,
            "fechaCreacion.in=" + UPDATED_FECHA_CREACION
        );
    }

    @Test
    @Transactional
    void getAllPedidosByFechaCreacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaCreacion is not null
        defaultPedidoFiltering("fechaCreacion.specified=true", "fechaCreacion.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByActualizadoPorIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where actualizadoPor equals to
        defaultPedidoFiltering("actualizadoPor.equals=" + DEFAULT_ACTUALIZADO_POR, "actualizadoPor.equals=" + UPDATED_ACTUALIZADO_POR);
    }

    @Test
    @Transactional
    void getAllPedidosByActualizadoPorIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where actualizadoPor in
        defaultPedidoFiltering(
            "actualizadoPor.in=" + DEFAULT_ACTUALIZADO_POR + "," + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.in=" + UPDATED_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllPedidosByActualizadoPorIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where actualizadoPor is not null
        defaultPedidoFiltering("actualizadoPor.specified=true", "actualizadoPor.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByActualizadoPorContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where actualizadoPor contains
        defaultPedidoFiltering("actualizadoPor.contains=" + DEFAULT_ACTUALIZADO_POR, "actualizadoPor.contains=" + UPDATED_ACTUALIZADO_POR);
    }

    @Test
    @Transactional
    void getAllPedidosByActualizadoPorNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where actualizadoPor does not contain
        defaultPedidoFiltering(
            "actualizadoPor.doesNotContain=" + UPDATED_ACTUALIZADO_POR,
            "actualizadoPor.doesNotContain=" + DEFAULT_ACTUALIZADO_POR
        );
    }

    @Test
    @Transactional
    void getAllPedidosByFechaActualizacionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaActualizacion equals to
        defaultPedidoFiltering(
            "fechaActualizacion.equals=" + DEFAULT_FECHA_ACTUALIZACION,
            "fechaActualizacion.equals=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllPedidosByFechaActualizacionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaActualizacion in
        defaultPedidoFiltering(
            "fechaActualizacion.in=" + DEFAULT_FECHA_ACTUALIZACION + "," + UPDATED_FECHA_ACTUALIZACION,
            "fechaActualizacion.in=" + UPDATED_FECHA_ACTUALIZACION
        );
    }

    @Test
    @Transactional
    void getAllPedidosByFechaActualizacionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        // Get all the pedidoList where fechaActualizacion is not null
        defaultPedidoFiltering("fechaActualizacion.specified=true", "fechaActualizacion.specified=false");
    }

    @Test
    @Transactional
    void getAllPedidosByDireccionDeliveryIsEqualToSomething() throws Exception {
        DireccionDelivery direccionDelivery;
        if (TestUtil.findAll(em, DireccionDelivery.class).isEmpty()) {
            pedidoRepository.saveAndFlush(pedido);
            direccionDelivery = DireccionDeliveryResourceIT.createEntity();
        } else {
            direccionDelivery = TestUtil.findAll(em, DireccionDelivery.class).get(0);
        }
        em.persist(direccionDelivery);
        em.flush();
        pedido.setDireccionDelivery(direccionDelivery);
        pedidoRepository.saveAndFlush(pedido);
        Long direccionDeliveryId = direccionDelivery.getId();
        // Get all the pedidoList where direccionDelivery equals to direccionDeliveryId
        defaultPedidoShouldBeFound("direccionDeliveryId.equals=" + direccionDeliveryId);

        // Get all the pedidoList where direccionDelivery equals to (direccionDeliveryId + 1)
        defaultPedidoShouldNotBeFound("direccionDeliveryId.equals=" + (direccionDeliveryId + 1));
    }

    @Test
    @Transactional
    void getAllPedidosByCajeroIsEqualToSomething() throws Exception {
        UsuarioSistema cajero;
        if (TestUtil.findAll(em, UsuarioSistema.class).isEmpty()) {
            pedidoRepository.saveAndFlush(pedido);
            cajero = UsuarioSistemaResourceIT.createEntity();
        } else {
            cajero = TestUtil.findAll(em, UsuarioSistema.class).get(0);
        }
        em.persist(cajero);
        em.flush();
        pedido.setCajero(cajero);
        pedidoRepository.saveAndFlush(pedido);
        Long cajeroId = cajero.getId();
        // Get all the pedidoList where cajero equals to cajeroId
        defaultPedidoShouldBeFound("cajeroId.equals=" + cajeroId);

        // Get all the pedidoList where cajero equals to (cajeroId + 1)
        defaultPedidoShouldNotBeFound("cajeroId.equals=" + (cajeroId + 1));
    }

    @Test
    @Transactional
    void getAllPedidosByMesaIsEqualToSomething() throws Exception {
        Mesa mesa;
        if (TestUtil.findAll(em, Mesa.class).isEmpty()) {
            pedidoRepository.saveAndFlush(pedido);
            mesa = MesaResourceIT.createEntity();
        } else {
            mesa = TestUtil.findAll(em, Mesa.class).get(0);
        }
        em.persist(mesa);
        em.flush();
        pedido.setMesa(mesa);
        pedidoRepository.saveAndFlush(pedido);
        Long mesaId = mesa.getId();
        // Get all the pedidoList where mesa equals to mesaId
        defaultPedidoShouldBeFound("mesaId.equals=" + mesaId);

        // Get all the pedidoList where mesa equals to (mesaId + 1)
        defaultPedidoShouldNotBeFound("mesaId.equals=" + (mesaId + 1));
    }

    @Test
    @Transactional
    void getAllPedidosByClienteIsEqualToSomething() throws Exception {
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            pedidoRepository.saveAndFlush(pedido);
            cliente = ClienteResourceIT.createEntity();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).get(0);
        }
        em.persist(cliente);
        em.flush();
        pedido.setCliente(cliente);
        pedidoRepository.saveAndFlush(pedido);
        Long clienteId = cliente.getId();
        // Get all the pedidoList where cliente equals to clienteId
        defaultPedidoShouldBeFound("clienteId.equals=" + clienteId);

        // Get all the pedidoList where cliente equals to (clienteId + 1)
        defaultPedidoShouldNotBeFound("clienteId.equals=" + (clienteId + 1));
    }

    @Test
    @Transactional
    void getAllPedidosByTurnoCajaIsEqualToSomething() throws Exception {
        TurnoCaja turnoCaja;
        if (TestUtil.findAll(em, TurnoCaja.class).isEmpty()) {
            pedidoRepository.saveAndFlush(pedido);
            turnoCaja = TurnoCajaResourceIT.createEntity();
        } else {
            turnoCaja = TestUtil.findAll(em, TurnoCaja.class).get(0);
        }
        em.persist(turnoCaja);
        em.flush();
        pedido.setTurnoCaja(turnoCaja);
        pedidoRepository.saveAndFlush(pedido);
        Long turnoCajaId = turnoCaja.getId();
        // Get all the pedidoList where turnoCaja equals to turnoCajaId
        defaultPedidoShouldBeFound("turnoCajaId.equals=" + turnoCajaId);

        // Get all the pedidoList where turnoCaja equals to (turnoCajaId + 1)
        defaultPedidoShouldNotBeFound("turnoCajaId.equals=" + (turnoCajaId + 1));
    }

    @Test
    @Transactional
    void getAllPedidosByPromocionesIsEqualToSomething() throws Exception {
        Promocion promociones;
        if (TestUtil.findAll(em, Promocion.class).isEmpty()) {
            pedidoRepository.saveAndFlush(pedido);
            promociones = PromocionResourceIT.createEntity();
        } else {
            promociones = TestUtil.findAll(em, Promocion.class).get(0);
        }
        em.persist(promociones);
        em.flush();
        pedido.addPromociones(promociones);
        pedidoRepository.saveAndFlush(pedido);
        Long promocionesId = promociones.getId();
        // Get all the pedidoList where promociones equals to promocionesId
        defaultPedidoShouldBeFound("promocionesId.equals=" + promocionesId);

        // Get all the pedidoList where promociones equals to (promocionesId + 1)
        defaultPedidoShouldNotBeFound("promocionesId.equals=" + (promocionesId + 1));
    }

    private void defaultPedidoFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPedidoShouldBeFound(shouldBeFound);
        defaultPedidoShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPedidoShouldBeFound(String filter) throws Exception {
        restPedidoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(pedido.getId().intValue())))
            .andExpect(jsonPath("$.[*].numeroPedido").value(hasItem(DEFAULT_NUMERO_PEDIDO)))
            .andExpect(jsonPath("$.[*].fechaHora").value(hasItem(DEFAULT_FECHA_HORA.toString())))
            .andExpect(jsonPath("$.[*].tipoPedido").value(hasItem(DEFAULT_TIPO_PEDIDO.toString())))
            .andExpect(jsonPath("$.[*].estadoPedido").value(hasItem(DEFAULT_ESTADO_PEDIDO.toString())))
            .andExpect(jsonPath("$.[*].subtotal").value(hasItem(sameNumber(DEFAULT_SUBTOTAL))))
            .andExpect(jsonPath("$.[*].descuento").value(hasItem(sameNumber(DEFAULT_DESCUENTO))))
            .andExpect(jsonPath("$.[*].total").value(hasItem(sameNumber(DEFAULT_TOTAL))))
            .andExpect(jsonPath("$.[*].observaciones").value(hasItem(DEFAULT_OBSERVACIONES)))
            .andExpect(jsonPath("$.[*].numeroPax").value(hasItem(DEFAULT_NUMERO_PAX)))
            .andExpect(jsonPath("$.[*].horaEntrega").value(hasItem(DEFAULT_HORA_ENTREGA.toString())))
            .andExpect(jsonPath("$.[*].creadoPor").value(hasItem(DEFAULT_CREADO_POR)))
            .andExpect(jsonPath("$.[*].fechaCreacion").value(hasItem(DEFAULT_FECHA_CREACION.toString())))
            .andExpect(jsonPath("$.[*].actualizadoPor").value(hasItem(DEFAULT_ACTUALIZADO_POR)))
            .andExpect(jsonPath("$.[*].fechaActualizacion").value(hasItem(DEFAULT_FECHA_ACTUALIZACION.toString())));

        // Check, that the count call also returns 1
        restPedidoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPedidoShouldNotBeFound(String filter) throws Exception {
        restPedidoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPedidoMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPedido() throws Exception {
        // Get the pedido
        restPedidoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPedido() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pedido
        Pedido updatedPedido = pedidoRepository.findById(pedido.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPedido are not directly saved in db
        em.detach(updatedPedido);
        updatedPedido
            .numeroPedido(UPDATED_NUMERO_PEDIDO)
            .fechaHora(UPDATED_FECHA_HORA)
            .tipoPedido(UPDATED_TIPO_PEDIDO)
            .estadoPedido(UPDATED_ESTADO_PEDIDO)
            .subtotal(UPDATED_SUBTOTAL)
            .descuento(UPDATED_DESCUENTO)
            .total(UPDATED_TOTAL)
            .observaciones(UPDATED_OBSERVACIONES)
            .numeroPax(UPDATED_NUMERO_PAX)
            .horaEntrega(UPDATED_HORA_ENTREGA)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);
        PedidoDTO pedidoDTO = pedidoMapper.toDto(updatedPedido);

        restPedidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, pedidoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO))
            )
            .andExpect(status().isOk());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPedidoToMatchAllProperties(updatedPedido);
    }

    @Test
    @Transactional
    void putNonExistingPedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pedido.setId(longCount.incrementAndGet());

        // Create the Pedido
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPedidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, pedidoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pedido.setId(longCount.incrementAndGet());

        // Create the Pedido
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPedidoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(pedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pedido.setId(longCount.incrementAndGet());

        // Create the Pedido
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPedidoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePedidoWithPatch() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pedido using partial update
        Pedido partialUpdatedPedido = new Pedido();
        partialUpdatedPedido.setId(pedido.getId());

        partialUpdatedPedido
            .numeroPedido(UPDATED_NUMERO_PEDIDO)
            .estadoPedido(UPDATED_ESTADO_PEDIDO)
            .subtotal(UPDATED_SUBTOTAL)
            .descuento(UPDATED_DESCUENTO)
            .observaciones(UPDATED_OBSERVACIONES)
            .numeroPax(UPDATED_NUMERO_PAX)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restPedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPedido.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPedido))
            )
            .andExpect(status().isOk());

        // Validate the Pedido in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPedidoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedPedido, pedido), getPersistedPedido(pedido));
    }

    @Test
    @Transactional
    void fullUpdatePedidoWithPatch() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the pedido using partial update
        Pedido partialUpdatedPedido = new Pedido();
        partialUpdatedPedido.setId(pedido.getId());

        partialUpdatedPedido
            .numeroPedido(UPDATED_NUMERO_PEDIDO)
            .fechaHora(UPDATED_FECHA_HORA)
            .tipoPedido(UPDATED_TIPO_PEDIDO)
            .estadoPedido(UPDATED_ESTADO_PEDIDO)
            .subtotal(UPDATED_SUBTOTAL)
            .descuento(UPDATED_DESCUENTO)
            .total(UPDATED_TOTAL)
            .observaciones(UPDATED_OBSERVACIONES)
            .numeroPax(UPDATED_NUMERO_PAX)
            .horaEntrega(UPDATED_HORA_ENTREGA)
            .creadoPor(UPDATED_CREADO_POR)
            .fechaCreacion(UPDATED_FECHA_CREACION)
            .actualizadoPor(UPDATED_ACTUALIZADO_POR)
            .fechaActualizacion(UPDATED_FECHA_ACTUALIZACION);

        restPedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPedido.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPedido))
            )
            .andExpect(status().isOk());

        // Validate the Pedido in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPedidoUpdatableFieldsEquals(partialUpdatedPedido, getPersistedPedido(partialUpdatedPedido));
    }

    @Test
    @Transactional
    void patchNonExistingPedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pedido.setId(longCount.incrementAndGet());

        // Create the Pedido
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, pedidoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(pedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pedido.setId(longCount.incrementAndGet());

        // Create the Pedido
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPedidoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(pedidoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPedido() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        pedido.setId(longCount.incrementAndGet());

        // Create the Pedido
        PedidoDTO pedidoDTO = pedidoMapper.toDto(pedido);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPedidoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(pedidoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Pedido in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePedido() throws Exception {
        // Initialize the database
        insertedPedido = pedidoRepository.saveAndFlush(pedido);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the pedido
        restPedidoMockMvc
            .perform(delete(ENTITY_API_URL_ID, pedido.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return pedidoRepository.count();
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

    protected Pedido getPersistedPedido(Pedido pedido) {
        return pedidoRepository.findById(pedido.getId()).orElseThrow();
    }

    protected void assertPersistedPedidoToMatchAllProperties(Pedido expectedPedido) {
        assertPedidoAllPropertiesEquals(expectedPedido, getPersistedPedido(expectedPedido));
    }

    protected void assertPersistedPedidoToMatchUpdatableProperties(Pedido expectedPedido) {
        assertPedidoAllUpdatablePropertiesEquals(expectedPedido, getPersistedPedido(expectedPedido));
    }
}
