package com.mycompany.myapp.service.criteria;

import com.mycompany.myapp.domain.enumeration.TipoMovimiento;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.MovimientoCaja} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.MovimientoCajaResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /movimiento-cajas?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MovimientoCajaCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TipoMovimiento
     */
    public static class TipoMovimientoFilter extends Filter<TipoMovimiento> {

        public TipoMovimientoFilter() {}

        public TipoMovimientoFilter(TipoMovimientoFilter filter) {
            super(filter);
        }

        @Override
        public TipoMovimientoFilter copy() {
            return new TipoMovimientoFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private TipoMovimientoFilter tipo;

    private BigDecimalFilter monto;

    private StringFilter descripcion;

    private InstantFilter fechaHora;

    private StringFilter comprobante;

    private StringFilter creadoPor;

    private InstantFilter fechaCreacion;

    private StringFilter actualizadoPor;

    private InstantFilter fechaActualizacion;

    private LongFilter cajeroId;

    private LongFilter turnoCajaId;

    private Boolean distinct;

    public MovimientoCajaCriteria() {}

    public MovimientoCajaCriteria(MovimientoCajaCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.tipo = other.optionalTipo().map(TipoMovimientoFilter::copy).orElse(null);
        this.monto = other.optionalMonto().map(BigDecimalFilter::copy).orElse(null);
        this.descripcion = other.optionalDescripcion().map(StringFilter::copy).orElse(null);
        this.fechaHora = other.optionalFechaHora().map(InstantFilter::copy).orElse(null);
        this.comprobante = other.optionalComprobante().map(StringFilter::copy).orElse(null);
        this.creadoPor = other.optionalCreadoPor().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.actualizadoPor = other.optionalActualizadoPor().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.cajeroId = other.optionalCajeroId().map(LongFilter::copy).orElse(null);
        this.turnoCajaId = other.optionalTurnoCajaId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MovimientoCajaCriteria copy() {
        return new MovimientoCajaCriteria(this);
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

    public TipoMovimientoFilter getTipo() {
        return tipo;
    }

    public Optional<TipoMovimientoFilter> optionalTipo() {
        return Optional.ofNullable(tipo);
    }

    public TipoMovimientoFilter tipo() {
        if (tipo == null) {
            setTipo(new TipoMovimientoFilter());
        }
        return tipo;
    }

    public void setTipo(TipoMovimientoFilter tipo) {
        this.tipo = tipo;
    }

    public BigDecimalFilter getMonto() {
        return monto;
    }

    public Optional<BigDecimalFilter> optionalMonto() {
        return Optional.ofNullable(monto);
    }

    public BigDecimalFilter monto() {
        if (monto == null) {
            setMonto(new BigDecimalFilter());
        }
        return monto;
    }

    public void setMonto(BigDecimalFilter monto) {
        this.monto = monto;
    }

    public StringFilter getDescripcion() {
        return descripcion;
    }

    public Optional<StringFilter> optionalDescripcion() {
        return Optional.ofNullable(descripcion);
    }

    public StringFilter descripcion() {
        if (descripcion == null) {
            setDescripcion(new StringFilter());
        }
        return descripcion;
    }

    public void setDescripcion(StringFilter descripcion) {
        this.descripcion = descripcion;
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

    public StringFilter getComprobante() {
        return comprobante;
    }

    public Optional<StringFilter> optionalComprobante() {
        return Optional.ofNullable(comprobante);
    }

    public StringFilter comprobante() {
        if (comprobante == null) {
            setComprobante(new StringFilter());
        }
        return comprobante;
    }

    public void setComprobante(StringFilter comprobante) {
        this.comprobante = comprobante;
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
        final MovimientoCajaCriteria that = (MovimientoCajaCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(tipo, that.tipo) &&
            Objects.equals(monto, that.monto) &&
            Objects.equals(descripcion, that.descripcion) &&
            Objects.equals(fechaHora, that.fechaHora) &&
            Objects.equals(comprobante, that.comprobante) &&
            Objects.equals(creadoPor, that.creadoPor) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(actualizadoPor, that.actualizadoPor) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(cajeroId, that.cajeroId) &&
            Objects.equals(turnoCajaId, that.turnoCajaId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            tipo,
            monto,
            descripcion,
            fechaHora,
            comprobante,
            creadoPor,
            fechaCreacion,
            actualizadoPor,
            fechaActualizacion,
            cajeroId,
            turnoCajaId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MovimientoCajaCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTipo().map(f -> "tipo=" + f + ", ").orElse("") +
            optionalMonto().map(f -> "monto=" + f + ", ").orElse("") +
            optionalDescripcion().map(f -> "descripcion=" + f + ", ").orElse("") +
            optionalFechaHora().map(f -> "fechaHora=" + f + ", ").orElse("") +
            optionalComprobante().map(f -> "comprobante=" + f + ", ").orElse("") +
            optionalCreadoPor().map(f -> "creadoPor=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalActualizadoPor().map(f -> "actualizadoPor=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalCajeroId().map(f -> "cajeroId=" + f + ", ").orElse("") +
            optionalTurnoCajaId().map(f -> "turnoCajaId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
