package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.myapp.domain.enumeration.EstadoPedido;
import com.mycompany.myapp.domain.enumeration.TipoPedido;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Pedido.
 */
@Entity
@Table(name = "pedido")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Pedido implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 20)
    @Column(name = "numero_pedido", length = 20, nullable = false, unique = true)
    private String numeroPedido;

    @NotNull
    @Column(name = "fecha_hora", nullable = false)
    private Instant fechaHora;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_pedido", nullable = false)
    private TipoPedido tipoPedido;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pedido", nullable = false)
    private EstadoPedido estadoPedido;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "subtotal", precision = 21, scale = 2, nullable = false)
    private BigDecimal subtotal;

    @DecimalMin(value = "0")
    @Column(name = "descuento", precision = 21, scale = 2)
    private BigDecimal descuento;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "total", precision = 21, scale = 2, nullable = false)
    private BigDecimal total;

    @Size(max = 500)
    @Column(name = "observaciones", length = 500)
    private String observaciones;

    @Min(value = 1)
    @Column(name = "numero_pax")
    private Integer numeroPax;

    @Column(name = "hora_entrega")
    private Instant horaEntrega;

    @Size(max = 50)
    @Column(name = "creado_por", length = 50)
    private String creadoPor;

    @Column(name = "fecha_creacion")
    private Instant fechaCreacion;

    @Size(max = 50)
    @Column(name = "actualizado_por", length = 50)
    private String actualizadoPor;

    @Column(name = "fecha_actualizacion")
    private Instant fechaActualizacion;

    @JsonIgnoreProperties(value = { "pedido" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private DireccionDelivery direccionDelivery;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "pedido")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "producto", "variante", "pedido" }, allowSetters = true)
    private Set<DetallePedido> detalles = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "pedido")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "pedido" }, allowSetters = true)
    private Set<Pago> pagos = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "empleado" }, allowSetters = true)
    private UsuarioSistema cajero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "ambiente" }, allowSetters = true)
    private Mesa mesa;

    @ManyToOne(fetch = FetchType.LAZY)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "movimientos", "cajero" }, allowSetters = true)
    private TurnoCaja turnoCaja;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_pedido__promociones",
        joinColumns = @JoinColumn(name = "pedido_id"),
        inverseJoinColumns = @JoinColumn(name = "promociones_id")
    )
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "pedidos" }, allowSetters = true)
    private Set<Promocion> promociones = new HashSet<>();

    @JsonIgnoreProperties(value = { "pedido" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "pedido")
    private Comprobante comprobante;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Pedido id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroPedido() {
        return this.numeroPedido;
    }

    public Pedido numeroPedido(String numeroPedido) {
        this.setNumeroPedido(numeroPedido);
        return this;
    }

    public void setNumeroPedido(String numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Instant getFechaHora() {
        return this.fechaHora;
    }

    public Pedido fechaHora(Instant fechaHora) {
        this.setFechaHora(fechaHora);
        return this;
    }

    public void setFechaHora(Instant fechaHora) {
        this.fechaHora = fechaHora;
    }

    public TipoPedido getTipoPedido() {
        return this.tipoPedido;
    }

    public Pedido tipoPedido(TipoPedido tipoPedido) {
        this.setTipoPedido(tipoPedido);
        return this;
    }

    public void setTipoPedido(TipoPedido tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    public EstadoPedido getEstadoPedido() {
        return this.estadoPedido;
    }

    public Pedido estadoPedido(EstadoPedido estadoPedido) {
        this.setEstadoPedido(estadoPedido);
        return this;
    }

    public void setEstadoPedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public Pedido subtotal(BigDecimal subtotal) {
        this.setSubtotal(subtotal);
        return this;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getDescuento() {
        return this.descuento;
    }

    public Pedido descuento(BigDecimal descuento) {
        this.setDescuento(descuento);
        return this;
    }

    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getTotal() {
        return this.total;
    }

    public Pedido total(BigDecimal total) {
        this.setTotal(total);
        return this;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public Pedido observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Integer getNumeroPax() {
        return this.numeroPax;
    }

    public Pedido numeroPax(Integer numeroPax) {
        this.setNumeroPax(numeroPax);
        return this;
    }

    public void setNumeroPax(Integer numeroPax) {
        this.numeroPax = numeroPax;
    }

    public Instant getHoraEntrega() {
        return this.horaEntrega;
    }

    public Pedido horaEntrega(Instant horaEntrega) {
        this.setHoraEntrega(horaEntrega);
        return this;
    }

    public void setHoraEntrega(Instant horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public String getCreadoPor() {
        return this.creadoPor;
    }

    public Pedido creadoPor(String creadoPor) {
        this.setCreadoPor(creadoPor);
        return this;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Pedido fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getActualizadoPor() {
        return this.actualizadoPor;
    }

    public Pedido actualizadoPor(String actualizadoPor) {
        this.setActualizadoPor(actualizadoPor);
        return this;
    }

    public void setActualizadoPor(String actualizadoPor) {
        this.actualizadoPor = actualizadoPor;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public Pedido fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public DireccionDelivery getDireccionDelivery() {
        return this.direccionDelivery;
    }

    public void setDireccionDelivery(DireccionDelivery direccionDelivery) {
        this.direccionDelivery = direccionDelivery;
    }

    public Pedido direccionDelivery(DireccionDelivery direccionDelivery) {
        this.setDireccionDelivery(direccionDelivery);
        return this;
    }

    public Set<DetallePedido> getDetalles() {
        return this.detalles;
    }

    public void setDetalles(Set<DetallePedido> detallePedidos) {
        if (this.detalles != null) {
            this.detalles.forEach(i -> i.setPedido(null));
        }
        if (detallePedidos != null) {
            detallePedidos.forEach(i -> i.setPedido(this));
        }
        this.detalles = detallePedidos;
    }

    public Pedido detalles(Set<DetallePedido> detallePedidos) {
        this.setDetalles(detallePedidos);
        return this;
    }

    public Pedido addDetalles(DetallePedido detallePedido) {
        this.detalles.add(detallePedido);
        detallePedido.setPedido(this);
        return this;
    }

    public Pedido removeDetalles(DetallePedido detallePedido) {
        this.detalles.remove(detallePedido);
        detallePedido.setPedido(null);
        return this;
    }

    public Set<Pago> getPagos() {
        return this.pagos;
    }

    public void setPagos(Set<Pago> pagos) {
        if (this.pagos != null) {
            this.pagos.forEach(i -> i.setPedido(null));
        }
        if (pagos != null) {
            pagos.forEach(i -> i.setPedido(this));
        }
        this.pagos = pagos;
    }

    public Pedido pagos(Set<Pago> pagos) {
        this.setPagos(pagos);
        return this;
    }

    public Pedido addPagos(Pago pago) {
        this.pagos.add(pago);
        pago.setPedido(this);
        return this;
    }

    public Pedido removePagos(Pago pago) {
        this.pagos.remove(pago);
        pago.setPedido(null);
        return this;
    }

    public UsuarioSistema getCajero() {
        return this.cajero;
    }

    public void setCajero(UsuarioSistema usuarioSistema) {
        this.cajero = usuarioSistema;
    }

    public Pedido cajero(UsuarioSistema usuarioSistema) {
        this.setCajero(usuarioSistema);
        return this;
    }

    public Mesa getMesa() {
        return this.mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public Pedido mesa(Mesa mesa) {
        this.setMesa(mesa);
        return this;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Pedido cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public TurnoCaja getTurnoCaja() {
        return this.turnoCaja;
    }

    public void setTurnoCaja(TurnoCaja turnoCaja) {
        this.turnoCaja = turnoCaja;
    }

    public Pedido turnoCaja(TurnoCaja turnoCaja) {
        this.setTurnoCaja(turnoCaja);
        return this;
    }

    public Set<Promocion> getPromociones() {
        return this.promociones;
    }

    public void setPromociones(Set<Promocion> promocions) {
        this.promociones = promocions;
    }

    public Pedido promociones(Set<Promocion> promocions) {
        this.setPromociones(promocions);
        return this;
    }

    public Pedido addPromociones(Promocion promocion) {
        this.promociones.add(promocion);
        return this;
    }

    public Pedido removePromociones(Promocion promocion) {
        this.promociones.remove(promocion);
        return this;
    }

    public Comprobante getComprobante() {
        return this.comprobante;
    }

    public void setComprobante(Comprobante comprobante) {
        if (this.comprobante != null) {
            this.comprobante.setPedido(null);
        }
        if (comprobante != null) {
            comprobante.setPedido(this);
        }
        this.comprobante = comprobante;
    }

    public Pedido comprobante(Comprobante comprobante) {
        this.setComprobante(comprobante);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Pedido)) {
            return false;
        }
        return getId() != null && getId().equals(((Pedido) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Pedido{" +
            "id=" + getId() +
            ", numeroPedido='" + getNumeroPedido() + "'" +
            ", fechaHora='" + getFechaHora() + "'" +
            ", tipoPedido='" + getTipoPedido() + "'" +
            ", estadoPedido='" + getEstadoPedido() + "'" +
            ", subtotal=" + getSubtotal() +
            ", descuento=" + getDescuento() +
            ", total=" + getTotal() +
            ", observaciones='" + getObservaciones() + "'" +
            ", numeroPax=" + getNumeroPax() +
            ", horaEntrega='" + getHoraEntrega() + "'" +
            ", creadoPor='" + getCreadoPor() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", actualizadoPor='" + getActualizadoPor() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            "}";
    }
}
