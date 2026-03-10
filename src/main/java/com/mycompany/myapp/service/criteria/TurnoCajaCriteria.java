package com.mycompany.myapp.service.criteria;

import com.mycompany.myapp.domain.enumeration.EstadoTurno;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.TurnoCaja} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.TurnoCajaResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /turno-cajas?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TurnoCajaCriteria implements Serializable, Criteria {

    /**
     * Class for filtering EstadoTurno
     */
    public static class EstadoTurnoFilter extends Filter<EstadoTurno> {

        public EstadoTurnoFilter() {}

        public EstadoTurnoFilter(EstadoTurnoFilter filter) {
            super(filter);
        }

        @Override
        public EstadoTurnoFilter copy() {
            return new EstadoTurnoFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private InstantFilter fechaApertura;

    private BigDecimalFilter montoApertura;

    private InstantFilter fechaCierre;

    private BigDecimalFilter montoEfectivoReal;

    private BigDecimalFilter montoEsperado;

    private BigDecimalFilter diferencia;

    private StringFilter observaciones;

    private EstadoTurnoFilter estado;

    private StringFilter creadoPor;

    private InstantFilter fechaCreacion;

    private StringFilter actualizadoPor;

    private InstantFilter fechaActualizacion;

    private LongFilter movimientosId;

    private LongFilter cajeroId;

    private Boolean distinct;

    public TurnoCajaCriteria() {}

    public TurnoCajaCriteria(TurnoCajaCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.fechaApertura = other.optionalFechaApertura().map(InstantFilter::copy).orElse(null);
        this.montoApertura = other.optionalMontoApertura().map(BigDecimalFilter::copy).orElse(null);
        this.fechaCierre = other.optionalFechaCierre().map(InstantFilter::copy).orElse(null);
        this.montoEfectivoReal = other.optionalMontoEfectivoReal().map(BigDecimalFilter::copy).orElse(null);
        this.montoEsperado = other.optionalMontoEsperado().map(BigDecimalFilter::copy).orElse(null);
        this.diferencia = other.optionalDiferencia().map(BigDecimalFilter::copy).orElse(null);
        this.observaciones = other.optionalObservaciones().map(StringFilter::copy).orElse(null);
        this.estado = other.optionalEstado().map(EstadoTurnoFilter::copy).orElse(null);
        this.creadoPor = other.optionalCreadoPor().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.actualizadoPor = other.optionalActualizadoPor().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.movimientosId = other.optionalMovimientosId().map(LongFilter::copy).orElse(null);
        this.cajeroId = other.optionalCajeroId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TurnoCajaCriteria copy() {
        return new TurnoCajaCriteria(this);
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

    public InstantFilter getFechaApertura() {
        return fechaApertura;
    }

    public Optional<InstantFilter> optionalFechaApertura() {
        return Optional.ofNullable(fechaApertura);
    }

    public InstantFilter fechaApertura() {
        if (fechaApertura == null) {
            setFechaApertura(new InstantFilter());
        }
        return fechaApertura;
    }

    public void setFechaApertura(InstantFilter fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public BigDecimalFilter getMontoApertura() {
        return montoApertura;
    }

    public Optional<BigDecimalFilter> optionalMontoApertura() {
        return Optional.ofNullable(montoApertura);
    }

    public BigDecimalFilter montoApertura() {
        if (montoApertura == null) {
            setMontoApertura(new BigDecimalFilter());
        }
        return montoApertura;
    }

    public void setMontoApertura(BigDecimalFilter montoApertura) {
        this.montoApertura = montoApertura;
    }

    public InstantFilter getFechaCierre() {
        return fechaCierre;
    }

    public Optional<InstantFilter> optionalFechaCierre() {
        return Optional.ofNullable(fechaCierre);
    }

    public InstantFilter fechaCierre() {
        if (fechaCierre == null) {
            setFechaCierre(new InstantFilter());
        }
        return fechaCierre;
    }

    public void setFechaCierre(InstantFilter fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public BigDecimalFilter getMontoEfectivoReal() {
        return montoEfectivoReal;
    }

    public Optional<BigDecimalFilter> optionalMontoEfectivoReal() {
        return Optional.ofNullable(montoEfectivoReal);
    }

    public BigDecimalFilter montoEfectivoReal() {
        if (montoEfectivoReal == null) {
            setMontoEfectivoReal(new BigDecimalFilter());
        }
        return montoEfectivoReal;
    }

    public void setMontoEfectivoReal(BigDecimalFilter montoEfectivoReal) {
        this.montoEfectivoReal = montoEfectivoReal;
    }

    public BigDecimalFilter getMontoEsperado() {
        return montoEsperado;
    }

    public Optional<BigDecimalFilter> optionalMontoEsperado() {
        return Optional.ofNullable(montoEsperado);
    }

    public BigDecimalFilter montoEsperado() {
        if (montoEsperado == null) {
            setMontoEsperado(new BigDecimalFilter());
        }
        return montoEsperado;
    }

    public void setMontoEsperado(BigDecimalFilter montoEsperado) {
        this.montoEsperado = montoEsperado;
    }

    public BigDecimalFilter getDiferencia() {
        return diferencia;
    }

    public Optional<BigDecimalFilter> optionalDiferencia() {
        return Optional.ofNullable(diferencia);
    }

    public BigDecimalFilter diferencia() {
        if (diferencia == null) {
            setDiferencia(new BigDecimalFilter());
        }
        return diferencia;
    }

    public void setDiferencia(BigDecimalFilter diferencia) {
        this.diferencia = diferencia;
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

    public EstadoTurnoFilter getEstado() {
        return estado;
    }

    public Optional<EstadoTurnoFilter> optionalEstado() {
        return Optional.ofNullable(estado);
    }

    public EstadoTurnoFilter estado() {
        if (estado == null) {
            setEstado(new EstadoTurnoFilter());
        }
        return estado;
    }

    public void setEstado(EstadoTurnoFilter estado) {
        this.estado = estado;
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

    public LongFilter getMovimientosId() {
        return movimientosId;
    }

    public Optional<LongFilter> optionalMovimientosId() {
        return Optional.ofNullable(movimientosId);
    }

    public LongFilter movimientosId() {
        if (movimientosId == null) {
            setMovimientosId(new LongFilter());
        }
        return movimientosId;
    }

    public void setMovimientosId(LongFilter movimientosId) {
        this.movimientosId = movimientosId;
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
        final TurnoCajaCriteria that = (TurnoCajaCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(fechaApertura, that.fechaApertura) &&
            Objects.equals(montoApertura, that.montoApertura) &&
            Objects.equals(fechaCierre, that.fechaCierre) &&
            Objects.equals(montoEfectivoReal, that.montoEfectivoReal) &&
            Objects.equals(montoEsperado, that.montoEsperado) &&
            Objects.equals(diferencia, that.diferencia) &&
            Objects.equals(observaciones, that.observaciones) &&
            Objects.equals(estado, that.estado) &&
            Objects.equals(creadoPor, that.creadoPor) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(actualizadoPor, that.actualizadoPor) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(movimientosId, that.movimientosId) &&
            Objects.equals(cajeroId, that.cajeroId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            fechaApertura,
            montoApertura,
            fechaCierre,
            montoEfectivoReal,
            montoEsperado,
            diferencia,
            observaciones,
            estado,
            creadoPor,
            fechaCreacion,
            actualizadoPor,
            fechaActualizacion,
            movimientosId,
            cajeroId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TurnoCajaCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalFechaApertura().map(f -> "fechaApertura=" + f + ", ").orElse("") +
            optionalMontoApertura().map(f -> "montoApertura=" + f + ", ").orElse("") +
            optionalFechaCierre().map(f -> "fechaCierre=" + f + ", ").orElse("") +
            optionalMontoEfectivoReal().map(f -> "montoEfectivoReal=" + f + ", ").orElse("") +
            optionalMontoEsperado().map(f -> "montoEsperado=" + f + ", ").orElse("") +
            optionalDiferencia().map(f -> "diferencia=" + f + ", ").orElse("") +
            optionalObservaciones().map(f -> "observaciones=" + f + ", ").orElse("") +
            optionalEstado().map(f -> "estado=" + f + ", ").orElse("") +
            optionalCreadoPor().map(f -> "creadoPor=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalActualizadoPor().map(f -> "actualizadoPor=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalMovimientosId().map(f -> "movimientosId=" + f + ", ").orElse("") +
            optionalCajeroId().map(f -> "cajeroId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
