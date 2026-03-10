package com.mycompany.myapp.service.criteria;

import com.mycompany.myapp.domain.enumeration.TipoDescuento;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.Promocion} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.PromocionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /promocions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PromocionCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TipoDescuento
     */
    public static class TipoDescuentoFilter extends Filter<TipoDescuento> {

        public TipoDescuentoFilter() {}

        public TipoDescuentoFilter(TipoDescuentoFilter filter) {
            super(filter);
        }

        @Override
        public TipoDescuentoFilter copy() {
            return new TipoDescuentoFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigo;

    private StringFilter nombre;

    private StringFilter descripcion;

    private TipoDescuentoFilter tipoDescuento;

    private BigDecimalFilter valorDescuento;

    private BigDecimalFilter montoMinimo;

    private InstantFilter fechaInicio;

    private InstantFilter fechaFin;

    private BooleanFilter soloParaLlevar;

    private BooleanFilter activo;

    private StringFilter creadoPor;

    private InstantFilter fechaCreacion;

    private StringFilter actualizadoPor;

    private InstantFilter fechaActualizacion;

    private LongFilter pedidosId;

    private Boolean distinct;

    public PromocionCriteria() {}

    public PromocionCriteria(PromocionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.codigo = other.optionalCodigo().map(StringFilter::copy).orElse(null);
        this.nombre = other.optionalNombre().map(StringFilter::copy).orElse(null);
        this.descripcion = other.optionalDescripcion().map(StringFilter::copy).orElse(null);
        this.tipoDescuento = other.optionalTipoDescuento().map(TipoDescuentoFilter::copy).orElse(null);
        this.valorDescuento = other.optionalValorDescuento().map(BigDecimalFilter::copy).orElse(null);
        this.montoMinimo = other.optionalMontoMinimo().map(BigDecimalFilter::copy).orElse(null);
        this.fechaInicio = other.optionalFechaInicio().map(InstantFilter::copy).orElse(null);
        this.fechaFin = other.optionalFechaFin().map(InstantFilter::copy).orElse(null);
        this.soloParaLlevar = other.optionalSoloParaLlevar().map(BooleanFilter::copy).orElse(null);
        this.activo = other.optionalActivo().map(BooleanFilter::copy).orElse(null);
        this.creadoPor = other.optionalCreadoPor().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.actualizadoPor = other.optionalActualizadoPor().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.pedidosId = other.optionalPedidosId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PromocionCriteria copy() {
        return new PromocionCriteria(this);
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

    public StringFilter getCodigo() {
        return codigo;
    }

    public Optional<StringFilter> optionalCodigo() {
        return Optional.ofNullable(codigo);
    }

    public StringFilter codigo() {
        if (codigo == null) {
            setCodigo(new StringFilter());
        }
        return codigo;
    }

    public void setCodigo(StringFilter codigo) {
        this.codigo = codigo;
    }

    public StringFilter getNombre() {
        return nombre;
    }

    public Optional<StringFilter> optionalNombre() {
        return Optional.ofNullable(nombre);
    }

    public StringFilter nombre() {
        if (nombre == null) {
            setNombre(new StringFilter());
        }
        return nombre;
    }

    public void setNombre(StringFilter nombre) {
        this.nombre = nombre;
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

    public TipoDescuentoFilter getTipoDescuento() {
        return tipoDescuento;
    }

    public Optional<TipoDescuentoFilter> optionalTipoDescuento() {
        return Optional.ofNullable(tipoDescuento);
    }

    public TipoDescuentoFilter tipoDescuento() {
        if (tipoDescuento == null) {
            setTipoDescuento(new TipoDescuentoFilter());
        }
        return tipoDescuento;
    }

    public void setTipoDescuento(TipoDescuentoFilter tipoDescuento) {
        this.tipoDescuento = tipoDescuento;
    }

    public BigDecimalFilter getValorDescuento() {
        return valorDescuento;
    }

    public Optional<BigDecimalFilter> optionalValorDescuento() {
        return Optional.ofNullable(valorDescuento);
    }

    public BigDecimalFilter valorDescuento() {
        if (valorDescuento == null) {
            setValorDescuento(new BigDecimalFilter());
        }
        return valorDescuento;
    }

    public void setValorDescuento(BigDecimalFilter valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public BigDecimalFilter getMontoMinimo() {
        return montoMinimo;
    }

    public Optional<BigDecimalFilter> optionalMontoMinimo() {
        return Optional.ofNullable(montoMinimo);
    }

    public BigDecimalFilter montoMinimo() {
        if (montoMinimo == null) {
            setMontoMinimo(new BigDecimalFilter());
        }
        return montoMinimo;
    }

    public void setMontoMinimo(BigDecimalFilter montoMinimo) {
        this.montoMinimo = montoMinimo;
    }

    public InstantFilter getFechaInicio() {
        return fechaInicio;
    }

    public Optional<InstantFilter> optionalFechaInicio() {
        return Optional.ofNullable(fechaInicio);
    }

    public InstantFilter fechaInicio() {
        if (fechaInicio == null) {
            setFechaInicio(new InstantFilter());
        }
        return fechaInicio;
    }

    public void setFechaInicio(InstantFilter fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public InstantFilter getFechaFin() {
        return fechaFin;
    }

    public Optional<InstantFilter> optionalFechaFin() {
        return Optional.ofNullable(fechaFin);
    }

    public InstantFilter fechaFin() {
        if (fechaFin == null) {
            setFechaFin(new InstantFilter());
        }
        return fechaFin;
    }

    public void setFechaFin(InstantFilter fechaFin) {
        this.fechaFin = fechaFin;
    }

    public BooleanFilter getSoloParaLlevar() {
        return soloParaLlevar;
    }

    public Optional<BooleanFilter> optionalSoloParaLlevar() {
        return Optional.ofNullable(soloParaLlevar);
    }

    public BooleanFilter soloParaLlevar() {
        if (soloParaLlevar == null) {
            setSoloParaLlevar(new BooleanFilter());
        }
        return soloParaLlevar;
    }

    public void setSoloParaLlevar(BooleanFilter soloParaLlevar) {
        this.soloParaLlevar = soloParaLlevar;
    }

    public BooleanFilter getActivo() {
        return activo;
    }

    public Optional<BooleanFilter> optionalActivo() {
        return Optional.ofNullable(activo);
    }

    public BooleanFilter activo() {
        if (activo == null) {
            setActivo(new BooleanFilter());
        }
        return activo;
    }

    public void setActivo(BooleanFilter activo) {
        this.activo = activo;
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

    public LongFilter getPedidosId() {
        return pedidosId;
    }

    public Optional<LongFilter> optionalPedidosId() {
        return Optional.ofNullable(pedidosId);
    }

    public LongFilter pedidosId() {
        if (pedidosId == null) {
            setPedidosId(new LongFilter());
        }
        return pedidosId;
    }

    public void setPedidosId(LongFilter pedidosId) {
        this.pedidosId = pedidosId;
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
        final PromocionCriteria that = (PromocionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigo, that.codigo) &&
            Objects.equals(nombre, that.nombre) &&
            Objects.equals(descripcion, that.descripcion) &&
            Objects.equals(tipoDescuento, that.tipoDescuento) &&
            Objects.equals(valorDescuento, that.valorDescuento) &&
            Objects.equals(montoMinimo, that.montoMinimo) &&
            Objects.equals(fechaInicio, that.fechaInicio) &&
            Objects.equals(fechaFin, that.fechaFin) &&
            Objects.equals(soloParaLlevar, that.soloParaLlevar) &&
            Objects.equals(activo, that.activo) &&
            Objects.equals(creadoPor, that.creadoPor) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(actualizadoPor, that.actualizadoPor) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(pedidosId, that.pedidosId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codigo,
            nombre,
            descripcion,
            tipoDescuento,
            valorDescuento,
            montoMinimo,
            fechaInicio,
            fechaFin,
            soloParaLlevar,
            activo,
            creadoPor,
            fechaCreacion,
            actualizadoPor,
            fechaActualizacion,
            pedidosId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PromocionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCodigo().map(f -> "codigo=" + f + ", ").orElse("") +
            optionalNombre().map(f -> "nombre=" + f + ", ").orElse("") +
            optionalDescripcion().map(f -> "descripcion=" + f + ", ").orElse("") +
            optionalTipoDescuento().map(f -> "tipoDescuento=" + f + ", ").orElse("") +
            optionalValorDescuento().map(f -> "valorDescuento=" + f + ", ").orElse("") +
            optionalMontoMinimo().map(f -> "montoMinimo=" + f + ", ").orElse("") +
            optionalFechaInicio().map(f -> "fechaInicio=" + f + ", ").orElse("") +
            optionalFechaFin().map(f -> "fechaFin=" + f + ", ").orElse("") +
            optionalSoloParaLlevar().map(f -> "soloParaLlevar=" + f + ", ").orElse("") +
            optionalActivo().map(f -> "activo=" + f + ", ").orElse("") +
            optionalCreadoPor().map(f -> "creadoPor=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalActualizadoPor().map(f -> "actualizadoPor=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalPedidosId().map(f -> "pedidosId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
