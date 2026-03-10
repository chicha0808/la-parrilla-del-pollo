package com.mycompany.myapp.service.dto;

import com.mycompany.myapp.domain.enumeration.EstadoPedido;
import com.mycompany.myapp.domain.enumeration.TipoPedido;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.Pedido} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PedidoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 20)
    private String numeroPedido;

    @NotNull
    private Instant fechaHora;

    @NotNull
    private TipoPedido tipoPedido;

    @NotNull
    private EstadoPedido estadoPedido;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal subtotal;

    @DecimalMin(value = "0")
    private BigDecimal descuento;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal total;

    @Size(max = 500)
    private String observaciones;

    @Min(value = 1)
    private Integer numeroPax;

    private Instant horaEntrega;

    @Size(max = 50)
    private String creadoPor;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String actualizadoPor;

    private Instant fechaActualizacion;

    private DireccionDeliveryDTO direccionDelivery;

    private UsuarioSistemaDTO cajero;

    private MesaDTO mesa;

    private ClienteDTO cliente;

    private TurnoCajaDTO turnoCaja;

    private Set<PromocionDTO> promociones = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(String numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Instant getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Instant fechaHora) {
        this.fechaHora = fechaHora;
    }

    public TipoPedido getTipoPedido() {
        return tipoPedido;
    }

    public void setTipoPedido(TipoPedido tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    public EstadoPedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Integer getNumeroPax() {
        return numeroPax;
    }

    public void setNumeroPax(Integer numeroPax) {
        this.numeroPax = numeroPax;
    }

    public Instant getHoraEntrega() {
        return horaEntrega;
    }

    public void setHoraEntrega(Instant horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public String getCreadoPor() {
        return creadoPor;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public Instant getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getActualizadoPor() {
        return actualizadoPor;
    }

    public void setActualizadoPor(String actualizadoPor) {
        this.actualizadoPor = actualizadoPor;
    }

    public Instant getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public DireccionDeliveryDTO getDireccionDelivery() {
        return direccionDelivery;
    }

    public void setDireccionDelivery(DireccionDeliveryDTO direccionDelivery) {
        this.direccionDelivery = direccionDelivery;
    }

    public UsuarioSistemaDTO getCajero() {
        return cajero;
    }

    public void setCajero(UsuarioSistemaDTO cajero) {
        this.cajero = cajero;
    }

    public MesaDTO getMesa() {
        return mesa;
    }

    public void setMesa(MesaDTO mesa) {
        this.mesa = mesa;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public TurnoCajaDTO getTurnoCaja() {
        return turnoCaja;
    }

    public void setTurnoCaja(TurnoCajaDTO turnoCaja) {
        this.turnoCaja = turnoCaja;
    }

    public Set<PromocionDTO> getPromociones() {
        return promociones;
    }

    public void setPromociones(Set<PromocionDTO> promociones) {
        this.promociones = promociones;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PedidoDTO)) {
            return false;
        }

        PedidoDTO pedidoDTO = (PedidoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, pedidoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PedidoDTO{" +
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
            ", direccionDelivery=" + getDireccionDelivery() +
            ", cajero=" + getCajero() +
            ", mesa=" + getMesa() +
            ", cliente=" + getCliente() +
            ", turnoCaja=" + getTurnoCaja() +
            ", promociones=" + getPromociones() +
            "}";
    }
}
