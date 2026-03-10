package com.mycompany.myapp.service.criteria;

import com.mycompany.myapp.domain.enumeration.EstadoPedido;
import com.mycompany.myapp.domain.enumeration.TipoPedido;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.Pedido} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.PedidoResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /pedidos?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PedidoCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TipoPedido
     */
    public static class TipoPedidoFilter extends Filter<TipoPedido> {

        public TipoPedidoFilter() {}

        public TipoPedidoFilter(TipoPedidoFilter filter) {
            super(filter);
        }

        @Override
        public TipoPedidoFilter copy() {
            return new TipoPedidoFilter(this);
        }
    }

    /**
     * Class for filtering EstadoPedido
     */
    public static class EstadoPedidoFilter extends Filter<EstadoPedido> {

        public EstadoPedidoFilter() {}

        public EstadoPedidoFilter(EstadoPedidoFilter filter) {
            super(filter);
        }

        @Override
        public EstadoPedidoFilter copy() {
            return new EstadoPedidoFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter numeroPedido;

    private InstantFilter fechaHora;

    private TipoPedidoFilter tipoPedido;

    private EstadoPedidoFilter estadoPedido;

    private BigDecimalFilter subtotal;

    private BigDecimalFilter descuento;

    private BigDecimalFilter total;

    private StringFilter observaciones;

    private IntegerFilter numeroPax;

    private InstantFilter horaEntrega;

    private StringFilter creadoPor;

    private InstantFilter fechaCreacion;

    private StringFilter actualizadoPor;

    private InstantFilter fechaActualizacion;

    private LongFilter direccionDeliveryId;

    private LongFilter detallesId;

    private LongFilter pagosId;

    private LongFilter cajeroId;

    private LongFilter mesaId;

    private LongFilter clienteId;

    private LongFilter turnoCajaId;

    private LongFilter promocionesId;

    private LongFilter comprobanteId;

    private Boolean distinct;

    public PedidoCriteria() {}

    public PedidoCriteria(PedidoCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.numeroPedido = other.optionalNumeroPedido().map(StringFilter::copy).orElse(null);
        this.fechaHora = other.optionalFechaHora().map(InstantFilter::copy).orElse(null);
        this.tipoPedido = other.optionalTipoPedido().map(TipoPedidoFilter::copy).orElse(null);
        this.estadoPedido = other.optionalEstadoPedido().map(EstadoPedidoFilter::copy).orElse(null);
        this.subtotal = other.optionalSubtotal().map(BigDecimalFilter::copy).orElse(null);
        this.descuento = other.optionalDescuento().map(BigDecimalFilter::copy).orElse(null);
        this.total = other.optionalTotal().map(BigDecimalFilter::copy).orElse(null);
        this.observaciones = other.optionalObservaciones().map(StringFilter::copy).orElse(null);
        this.numeroPax = other.optionalNumeroPax().map(IntegerFilter::copy).orElse(null);
        this.horaEntrega = other.optionalHoraEntrega().map(InstantFilter::copy).orElse(null);
        this.creadoPor = other.optionalCreadoPor().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.actualizadoPor = other.optionalActualizadoPor().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.direccionDeliveryId = other.optionalDireccionDeliveryId().map(LongFilter::copy).orElse(null);
        this.detallesId = other.optionalDetallesId().map(LongFilter::copy).orElse(null);
        this.pagosId = other.optionalPagosId().map(LongFilter::copy).orElse(null);
        this.cajeroId = other.optionalCajeroId().map(LongFilter::copy).orElse(null);
        this.mesaId = other.optionalMesaId().map(LongFilter::copy).orElse(null);
        this.clienteId = other.optionalClienteId().map(LongFilter::copy).orElse(null);
        this.turnoCajaId = other.optionalTurnoCajaId().map(LongFilter::copy).orElse(null);
        this.promocionesId = other.optionalPromocionesId().map(LongFilter::copy).orElse(null);
        this.comprobanteId = other.optionalComprobanteId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PedidoCriteria copy() {
        return new PedidoCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getNumeroPedido() {
        return numeroPedido;
    }

    public Optional<StringFilter> optionalNumeroPedido() {
        return Optional.ofNullable(numeroPedido);
    }

    public StringFilter numeroPedido() {
        if (numeroPedido == null) {
            setNumeroPedido(new StringFilter());
        }
        return numeroPedido;
    }

    public void setNumeroPedido(StringFilter numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public InstantFilter getFechaHora() {
        return fechaHora;
    }

    public Optional<InstantFilter> optionalFechaHora() {
        return Optional.ofNullable(fechaHora);
    }

    public InstantFilter fechaHora() {
        if (fechaHora == null) {
            setFechaHora(new InstantFilter());
        }
        return fechaHora;
    }

    public void setFechaHora(InstantFilter fechaHora) {
        this.fechaHora = fechaHora;
    }

    public TipoPedidoFilter getTipoPedido() {
        return tipoPedido;
    }

    public Optional<TipoPedidoFilter> optionalTipoPedido() {
        return Optional.ofNullable(tipoPedido);
    }

    public TipoPedidoFilter tipoPedido() {
        if (tipoPedido == null) {
            setTipoPedido(new TipoPedidoFilter());
        }
        return tipoPedido;
    }

    public void setTipoPedido(TipoPedidoFilter tipoPedido) {
        this.tipoPedido = tipoPedido;
    }

    public EstadoPedidoFilter getEstadoPedido() {
        return estadoPedido;
    }

    public Optional<EstadoPedidoFilter> optionalEstadoPedido() {
        return Optional.ofNullable(estadoPedido);
    }

    public EstadoPedidoFilter estadoPedido() {
        if (estadoPedido == null) {
            setEstadoPedido(new EstadoPedidoFilter());
        }
        return estadoPedido;
    }

    public void setEstadoPedido(EstadoPedidoFilter estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public BigDecimalFilter getSubtotal() {
        return subtotal;
    }

    public Optional<BigDecimalFilter> optionalSubtotal() {
        return Optional.ofNullable(subtotal);
    }

    public BigDecimalFilter subtotal() {
        if (subtotal == null) {
            setSubtotal(new BigDecimalFilter());
        }
        return subtotal;
    }

    public void setSubtotal(BigDecimalFilter subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimalFilter getDescuento() {
        return descuento;
    }

    public Optional<BigDecimalFilter> optionalDescuento() {
        return Optional.ofNullable(descuento);
    }

    public BigDecimalFilter descuento() {
        if (descuento == null) {
            setDescuento(new BigDecimalFilter());
        }
        return descuento;
    }

    public void setDescuento(BigDecimalFilter descuento) {
        this.descuento = descuento;
    }

    public BigDecimalFilter getTotal() {
        return total;
    }

    public Optional<BigDecimalFilter> optionalTotal() {
        return Optional.ofNullable(total);
    }

    public BigDecimalFilter total() {
        if (total == null) {
            setTotal(new BigDecimalFilter());
        }
        return total;
    }

    public void setTotal(BigDecimalFilter total) {
        this.total = total;
    }

    public StringFilter getObservaciones() {
        return observaciones;
    }

    public Optional<StringFilter> optionalObservaciones() {
        return Optional.ofNullable(observaciones);
    }

    public StringFilter observaciones() {
        if (observaciones == null) {
            setObservaciones(new StringFilter());
        }
        return observaciones;
    }

    public void setObservaciones(StringFilter observaciones) {
        this.observaciones = observaciones;
    }

    public IntegerFilter getNumeroPax() {
        return numeroPax;
    }

    public Optional<IntegerFilter> optionalNumeroPax() {
        return Optional.ofNullable(numeroPax);
    }

    public IntegerFilter numeroPax() {
        if (numeroPax == null) {
            setNumeroPax(new IntegerFilter());
        }
        return numeroPax;
    }

    public void setNumeroPax(IntegerFilter numeroPax) {
        this.numeroPax = numeroPax;
    }

    public InstantFilter getHoraEntrega() {
        return horaEntrega;
    }

    public Optional<InstantFilter> optionalHoraEntrega() {
        return Optional.ofNullable(horaEntrega);
    }

    public InstantFilter horaEntrega() {
        if (horaEntrega == null) {
            setHoraEntrega(new InstantFilter());
        }
        return horaEntrega;
    }

    public void setHoraEntrega(InstantFilter horaEntrega) {
        this.horaEntrega = horaEntrega;
    }

    public StringFilter getCreadoPor() {
        return creadoPor;
    }

    public Optional<StringFilter> optionalCreadoPor() {
        return Optional.ofNullable(creadoPor);
    }

    public StringFilter creadoPor() {
        if (creadoPor == null) {
            setCreadoPor(new StringFilter());
        }
        return creadoPor;
    }

    public void setCreadoPor(StringFilter creadoPor) {
        this.creadoPor = creadoPor;
    }

    public InstantFilter getFechaCreacion() {
        return fechaCreacion;
    }

    public Optional<InstantFilter> optionalFechaCreacion() {
        return Optional.ofNullable(fechaCreacion);
    }

    public InstantFilter fechaCreacion() {
        if (fechaCreacion == null) {
            setFechaCreacion(new InstantFilter());
        }
        return fechaCreacion;
    }

    public void setFechaCreacion(InstantFilter fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public StringFilter getActualizadoPor() {
        return actualizadoPor;
    }

    public Optional<StringFilter> optionalActualizadoPor() {
        return Optional.ofNullable(actualizadoPor);
    }

    public StringFilter actualizadoPor() {
        if (actualizadoPor == null) {
            setActualizadoPor(new StringFilter());
        }
        return actualizadoPor;
    }

    public void setActualizadoPor(StringFilter actualizadoPor) {
        this.actualizadoPor = actualizadoPor;
    }

    public InstantFilter getFechaActualizacion() {
        return fechaActualizacion;
    }

    public Optional<InstantFilter> optionalFechaActualizacion() {
        return Optional.ofNullable(fechaActualizacion);
    }

    public InstantFilter fechaActualizacion() {
        if (fechaActualizacion == null) {
            setFechaActualizacion(new InstantFilter());
        }
        return fechaActualizacion;
    }

    public void setFechaActualizacion(InstantFilter fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public LongFilter getDireccionDeliveryId() {
        return direccionDeliveryId;
    }

    public Optional<LongFilter> optionalDireccionDeliveryId() {
        return Optional.ofNullable(direccionDeliveryId);
    }

    public LongFilter direccionDeliveryId() {
        if (direccionDeliveryId == null) {
            setDireccionDeliveryId(new LongFilter());
        }
        return direccionDeliveryId;
    }

    public void setDireccionDeliveryId(LongFilter direccionDeliveryId) {
        this.direccionDeliveryId = direccionDeliveryId;
    }

    public LongFilter getDetallesId() {
        return detallesId;
    }

    public Optional<LongFilter> optionalDetallesId() {
        return Optional.ofNullable(detallesId);
    }

    public LongFilter detallesId() {
        if (detallesId == null) {
            setDetallesId(new LongFilter());
        }
        return detallesId;
    }

    public void setDetallesId(LongFilter detallesId) {
        this.detallesId = detallesId;
    }

    public LongFilter getPagosId() {
        return pagosId;
    }

    public Optional<LongFilter> optionalPagosId() {
        return Optional.ofNullable(pagosId);
    }

    public LongFilter pagosId() {
        if (pagosId == null) {
            setPagosId(new LongFilter());
        }
        return pagosId;
    }

    public void setPagosId(LongFilter pagosId) {
        this.pagosId = pagosId;
    }

    public LongFilter getCajeroId() {
        return cajeroId;
    }

    public Optional<LongFilter> optionalCajeroId() {
        return Optional.ofNullable(cajeroId);
    }

    public LongFilter cajeroId() {
        if (cajeroId == null) {
            setCajeroId(new LongFilter());
        }
        return cajeroId;
    }

    public void setCajeroId(LongFilter cajeroId) {
        this.cajeroId = cajeroId;
    }

    public LongFilter getMesaId() {
        return mesaId;
    }

    public Optional<LongFilter> optionalMesaId() {
        return Optional.ofNullable(mesaId);
    }

    public LongFilter mesaId() {
        if (mesaId == null) {
            setMesaId(new LongFilter());
        }
        return mesaId;
    }

    public void setMesaId(LongFilter mesaId) {
        this.mesaId = mesaId;
    }

    public LongFilter getClienteId() {
        return clienteId;
    }

    public Optional<LongFilter> optionalClienteId() {
        return Optional.ofNullable(clienteId);
    }

    public LongFilter clienteId() {
        if (clienteId == null) {
            setClienteId(new LongFilter());
        }
        return clienteId;
    }

    public void setClienteId(LongFilter clienteId) {
        this.clienteId = clienteId;
    }

    public LongFilter getTurnoCajaId() {
        return turnoCajaId;
    }

    public Optional<LongFilter> optionalTurnoCajaId() {
        return Optional.ofNullable(turnoCajaId);
    }

    public LongFilter turnoCajaId() {
        if (turnoCajaId == null) {
            setTurnoCajaId(new LongFilter());
        }
        return turnoCajaId;
    }

    public void setTurnoCajaId(LongFilter turnoCajaId) {
        this.turnoCajaId = turnoCajaId;
    }

    public LongFilter getPromocionesId() {
        return promocionesId;
    }

    public Optional<LongFilter> optionalPromocionesId() {
        return Optional.ofNullable(promocionesId);
    }

    public LongFilter promocionesId() {
        if (promocionesId == null) {
            setPromocionesId(new LongFilter());
        }
        return promocionesId;
    }

    public void setPromocionesId(LongFilter promocionesId) {
        this.promocionesId = promocionesId;
    }

    public LongFilter getComprobanteId() {
        return comprobanteId;
    }

    public Optional<LongFilter> optionalComprobanteId() {
        return Optional.ofNullable(comprobanteId);
    }

    public LongFilter comprobanteId() {
        if (comprobanteId == null) {
            setComprobanteId(new LongFilter());
        }
        return comprobanteId;
    }

    public void setComprobanteId(LongFilter comprobanteId) {
        this.comprobanteId = comprobanteId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final PedidoCriteria that = (PedidoCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(numeroPedido, that.numeroPedido) &&
            Objects.equals(fechaHora, that.fechaHora) &&
            Objects.equals(tipoPedido, that.tipoPedido) &&
            Objects.equals(estadoPedido, that.estadoPedido) &&
            Objects.equals(subtotal, that.subtotal) &&
            Objects.equals(descuento, that.descuento) &&
            Objects.equals(total, that.total) &&
            Objects.equals(observaciones, that.observaciones) &&
            Objects.equals(numeroPax, that.numeroPax) &&
            Objects.equals(horaEntrega, that.horaEntrega) &&
            Objects.equals(creadoPor, that.creadoPor) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(actualizadoPor, that.actualizadoPor) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(direccionDeliveryId, that.direccionDeliveryId) &&
            Objects.equals(detallesId, that.detallesId) &&
            Objects.equals(pagosId, that.pagosId) &&
            Objects.equals(cajeroId, that.cajeroId) &&
            Objects.equals(mesaId, that.mesaId) &&
            Objects.equals(clienteId, that.clienteId) &&
            Objects.equals(turnoCajaId, that.turnoCajaId) &&
            Objects.equals(promocionesId, that.promocionesId) &&
            Objects.equals(comprobanteId, that.comprobanteId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            numeroPedido,
            fechaHora,
            tipoPedido,
            estadoPedido,
            subtotal,
            descuento,
            total,
            observaciones,
            numeroPax,
            horaEntrega,
            creadoPor,
            fechaCreacion,
            actualizadoPor,
            fechaActualizacion,
            direccionDeliveryId,
            detallesId,
            pagosId,
            cajeroId,
            mesaId,
            clienteId,
            turnoCajaId,
            promocionesId,
            comprobanteId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PedidoCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalNumeroPedido().map(f -> "numeroPedido=" + f + ", ").orElse("") +
            optionalFechaHora().map(f -> "fechaHora=" + f + ", ").orElse("") +
            optionalTipoPedido().map(f -> "tipoPedido=" + f + ", ").orElse("") +
            optionalEstadoPedido().map(f -> "estadoPedido=" + f + ", ").orElse("") +
            optionalSubtotal().map(f -> "subtotal=" + f + ", ").orElse("") +
            optionalDescuento().map(f -> "descuento=" + f + ", ").orElse("") +
            optionalTotal().map(f -> "total=" + f + ", ").orElse("") +
            optionalObservaciones().map(f -> "observaciones=" + f + ", ").orElse("") +
            optionalNumeroPax().map(f -> "numeroPax=" + f + ", ").orElse("") +
            optionalHoraEntrega().map(f -> "horaEntrega=" + f + ", ").orElse("") +
            optionalCreadoPor().map(f -> "creadoPor=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalActualizadoPor().map(f -> "actualizadoPor=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalDireccionDeliveryId().map(f -> "direccionDeliveryId=" + f + ", ").orElse("") +
            optionalDetallesId().map(f -> "detallesId=" + f + ", ").orElse("") +
            optionalPagosId().map(f -> "pagosId=" + f + ", ").orElse("") +
            optionalCajeroId().map(f -> "cajeroId=" + f + ", ").orElse("") +
            optionalMesaId().map(f -> "mesaId=" + f + ", ").orElse("") +
            optionalClienteId().map(f -> "clienteId=" + f + ", ").orElse("") +
            optionalTurnoCajaId().map(f -> "turnoCajaId=" + f + ", ").orElse("") +
            optionalPromocionesId().map(f -> "promocionesId=" + f + ", ").orElse("") +
            optionalComprobanteId().map(f -> "comprobanteId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
