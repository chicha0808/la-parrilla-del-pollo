package com.mycompany.myapp.service.criteria;

import com.mycompany.myapp.domain.enumeration.EstadoSunat;
import com.mycompany.myapp.domain.enumeration.TipoComprobante;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.Comprobante} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.ComprobanteResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /comprobantes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ComprobanteCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TipoComprobante
     */
    public static class TipoComprobanteFilter extends Filter<TipoComprobante> {

        public TipoComprobanteFilter() {}

        public TipoComprobanteFilter(TipoComprobanteFilter filter) {
            super(filter);
        }

        @Override
        public TipoComprobanteFilter copy() {
            return new TipoComprobanteFilter(this);
        }
    }

    /**
     * Class for filtering EstadoSunat
     */
    public static class EstadoSunatFilter extends Filter<EstadoSunat> {

        public EstadoSunatFilter() {}

        public EstadoSunatFilter(EstadoSunatFilter filter) {
            super(filter);
        }

        @Override
        public EstadoSunatFilter copy() {
            return new EstadoSunatFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter serie;

    private IntegerFilter correlativo;

    private TipoComprobanteFilter tipo;

    private StringFilter rucEmisor;

    private StringFilter razonSocialEmisor;

    private BigDecimalFilter subtotal;

    private BigDecimalFilter igv;

    private BigDecimalFilter total;

    private StringFilter hashSunat;

    private StringFilter xmlSunat;

    private EstadoSunatFilter estadoSunat;

    private InstantFilter emitidoEn;

    private StringFilter creadoPor;

    private InstantFilter fechaCreacion;

    private StringFilter actualizadoPor;

    private InstantFilter fechaActualizacion;

    private LongFilter pedidoId;

    private Boolean distinct;

    public ComprobanteCriteria() {}

    public ComprobanteCriteria(ComprobanteCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.serie = other.optionalSerie().map(StringFilter::copy).orElse(null);
        this.correlativo = other.optionalCorrelativo().map(IntegerFilter::copy).orElse(null);
        this.tipo = other.optionalTipo().map(TipoComprobanteFilter::copy).orElse(null);
        this.rucEmisor = other.optionalRucEmisor().map(StringFilter::copy).orElse(null);
        this.razonSocialEmisor = other.optionalRazonSocialEmisor().map(StringFilter::copy).orElse(null);
        this.subtotal = other.optionalSubtotal().map(BigDecimalFilter::copy).orElse(null);
        this.igv = other.optionalIgv().map(BigDecimalFilter::copy).orElse(null);
        this.total = other.optionalTotal().map(BigDecimalFilter::copy).orElse(null);
        this.hashSunat = other.optionalHashSunat().map(StringFilter::copy).orElse(null);
        this.xmlSunat = other.optionalXmlSunat().map(StringFilter::copy).orElse(null);
        this.estadoSunat = other.optionalEstadoSunat().map(EstadoSunatFilter::copy).orElse(null);
        this.emitidoEn = other.optionalEmitidoEn().map(InstantFilter::copy).orElse(null);
        this.creadoPor = other.optionalCreadoPor().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.actualizadoPor = other.optionalActualizadoPor().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.pedidoId = other.optionalPedidoId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ComprobanteCriteria copy() {
        return new ComprobanteCriteria(this);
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

    public StringFilter getSerie() {
        return serie;
    }

    public Optional<StringFilter> optionalSerie() {
        return Optional.ofNullable(serie);
    }

    public StringFilter serie() {
        if (serie == null) {
            setSerie(new StringFilter());
        }
        return serie;
    }

    public void setSerie(StringFilter serie) {
        this.serie = serie;
    }

    public IntegerFilter getCorrelativo() {
        return correlativo;
    }

    public Optional<IntegerFilter> optionalCorrelativo() {
        return Optional.ofNullable(correlativo);
    }

    public IntegerFilter correlativo() {
        if (correlativo == null) {
            setCorrelativo(new IntegerFilter());
        }
        return correlativo;
    }

    public void setCorrelativo(IntegerFilter correlativo) {
        this.correlativo = correlativo;
    }

    public TipoComprobanteFilter getTipo() {
        return tipo;
    }

    public Optional<TipoComprobanteFilter> optionalTipo() {
        return Optional.ofNullable(tipo);
    }

    public TipoComprobanteFilter tipo() {
        if (tipo == null) {
            setTipo(new TipoComprobanteFilter());
        }
        return tipo;
    }

    public void setTipo(TipoComprobanteFilter tipo) {
        this.tipo = tipo;
    }

    public StringFilter getRucEmisor() {
        return rucEmisor;
    }

    public Optional<StringFilter> optionalRucEmisor() {
        return Optional.ofNullable(rucEmisor);
    }

    public StringFilter rucEmisor() {
        if (rucEmisor == null) {
            setRucEmisor(new StringFilter());
        }
        return rucEmisor;
    }

    public void setRucEmisor(StringFilter rucEmisor) {
        this.rucEmisor = rucEmisor;
    }

    public StringFilter getRazonSocialEmisor() {
        return razonSocialEmisor;
    }

    public Optional<StringFilter> optionalRazonSocialEmisor() {
        return Optional.ofNullable(razonSocialEmisor);
    }

    public StringFilter razonSocialEmisor() {
        if (razonSocialEmisor == null) {
            setRazonSocialEmisor(new StringFilter());
        }
        return razonSocialEmisor;
    }

    public void setRazonSocialEmisor(StringFilter razonSocialEmisor) {
        this.razonSocialEmisor = razonSocialEmisor;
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

    public BigDecimalFilter getIgv() {
        return igv;
    }

    public Optional<BigDecimalFilter> optionalIgv() {
        return Optional.ofNullable(igv);
    }

    public BigDecimalFilter igv() {
        if (igv == null) {
            setIgv(new BigDecimalFilter());
        }
        return igv;
    }

    public void setIgv(BigDecimalFilter igv) {
        this.igv = igv;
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

    public StringFilter getHashSunat() {
        return hashSunat;
    }

    public Optional<StringFilter> optionalHashSunat() {
        return Optional.ofNullable(hashSunat);
    }

    public StringFilter hashSunat() {
        if (hashSunat == null) {
            setHashSunat(new StringFilter());
        }
        return hashSunat;
    }

    public void setHashSunat(StringFilter hashSunat) {
        this.hashSunat = hashSunat;
    }

    public StringFilter getXmlSunat() {
        return xmlSunat;
    }

    public Optional<StringFilter> optionalXmlSunat() {
        return Optional.ofNullable(xmlSunat);
    }

    public StringFilter xmlSunat() {
        if (xmlSunat == null) {
            setXmlSunat(new StringFilter());
        }
        return xmlSunat;
    }

    public void setXmlSunat(StringFilter xmlSunat) {
        this.xmlSunat = xmlSunat;
    }

    public EstadoSunatFilter getEstadoSunat() {
        return estadoSunat;
    }

    public Optional<EstadoSunatFilter> optionalEstadoSunat() {
        return Optional.ofNullable(estadoSunat);
    }

    public EstadoSunatFilter estadoSunat() {
        if (estadoSunat == null) {
            setEstadoSunat(new EstadoSunatFilter());
        }
        return estadoSunat;
    }

    public void setEstadoSunat(EstadoSunatFilter estadoSunat) {
        this.estadoSunat = estadoSunat;
    }

    public InstantFilter getEmitidoEn() {
        return emitidoEn;
    }

    public Optional<InstantFilter> optionalEmitidoEn() {
        return Optional.ofNullable(emitidoEn);
    }

    public InstantFilter emitidoEn() {
        if (emitidoEn == null) {
            setEmitidoEn(new InstantFilter());
        }
        return emitidoEn;
    }

    public void setEmitidoEn(InstantFilter emitidoEn) {
        this.emitidoEn = emitidoEn;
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

    public LongFilter getPedidoId() {
        return pedidoId;
    }

    public Optional<LongFilter> optionalPedidoId() {
        return Optional.ofNullable(pedidoId);
    }

    public LongFilter pedidoId() {
        if (pedidoId == null) {
            setPedidoId(new LongFilter());
        }
        return pedidoId;
    }

    public void setPedidoId(LongFilter pedidoId) {
        this.pedidoId = pedidoId;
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
        final ComprobanteCriteria that = (ComprobanteCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(serie, that.serie) &&
            Objects.equals(correlativo, that.correlativo) &&
            Objects.equals(tipo, that.tipo) &&
            Objects.equals(rucEmisor, that.rucEmisor) &&
            Objects.equals(razonSocialEmisor, that.razonSocialEmisor) &&
            Objects.equals(subtotal, that.subtotal) &&
            Objects.equals(igv, that.igv) &&
            Objects.equals(total, that.total) &&
            Objects.equals(hashSunat, that.hashSunat) &&
            Objects.equals(xmlSunat, that.xmlSunat) &&
            Objects.equals(estadoSunat, that.estadoSunat) &&
            Objects.equals(emitidoEn, that.emitidoEn) &&
            Objects.equals(creadoPor, that.creadoPor) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(actualizadoPor, that.actualizadoPor) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(pedidoId, that.pedidoId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            serie,
            correlativo,
            tipo,
            rucEmisor,
            razonSocialEmisor,
            subtotal,
            igv,
            total,
            hashSunat,
            xmlSunat,
            estadoSunat,
            emitidoEn,
            creadoPor,
            fechaCreacion,
            actualizadoPor,
            fechaActualizacion,
            pedidoId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ComprobanteCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalSerie().map(f -> "serie=" + f + ", ").orElse("") +
            optionalCorrelativo().map(f -> "correlativo=" + f + ", ").orElse("") +
            optionalTipo().map(f -> "tipo=" + f + ", ").orElse("") +
            optionalRucEmisor().map(f -> "rucEmisor=" + f + ", ").orElse("") +
            optionalRazonSocialEmisor().map(f -> "razonSocialEmisor=" + f + ", ").orElse("") +
            optionalSubtotal().map(f -> "subtotal=" + f + ", ").orElse("") +
            optionalIgv().map(f -> "igv=" + f + ", ").orElse("") +
            optionalTotal().map(f -> "total=" + f + ", ").orElse("") +
            optionalHashSunat().map(f -> "hashSunat=" + f + ", ").orElse("") +
            optionalXmlSunat().map(f -> "xmlSunat=" + f + ", ").orElse("") +
            optionalEstadoSunat().map(f -> "estadoSunat=" + f + ", ").orElse("") +
            optionalEmitidoEn().map(f -> "emitidoEn=" + f + ", ").orElse("") +
            optionalCreadoPor().map(f -> "creadoPor=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalActualizadoPor().map(f -> "actualizadoPor=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalPedidoId().map(f -> "pedidoId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
