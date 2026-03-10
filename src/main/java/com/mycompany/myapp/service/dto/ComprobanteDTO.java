package com.mycompany.myapp.service.dto;

import com.mycompany.myapp.domain.enumeration.EstadoSunat;
import com.mycompany.myapp.domain.enumeration.TipoComprobante;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.Comprobante} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ComprobanteDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 5)
    private String serie;

    @NotNull
    @Min(value = 1)
    private Integer correlativo;

    @NotNull
    private TipoComprobante tipo;

    @NotNull
    @Size(max = 11)
    private String rucEmisor;

    @NotNull
    @Size(max = 200)
    private String razonSocialEmisor;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal subtotal;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal igv;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal total;

    @Size(max = 512)
    private String hashSunat;

    @Size(max = 2000)
    private String xmlSunat;

    @NotNull
    private EstadoSunat estadoSunat;

    @NotNull
    private Instant emitidoEn;

    @Size(max = 50)
    private String creadoPor;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String actualizadoPor;

    private Instant fechaActualizacion;

    private PedidoDTO pedido;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Integer getCorrelativo() {
        return correlativo;
    }

    public void setCorrelativo(Integer correlativo) {
        this.correlativo = correlativo;
    }

    public TipoComprobante getTipo() {
        return tipo;
    }

    public void setTipo(TipoComprobante tipo) {
        this.tipo = tipo;
    }

    public String getRucEmisor() {
        return rucEmisor;
    }

    public void setRucEmisor(String rucEmisor) {
        this.rucEmisor = rucEmisor;
    }

    public String getRazonSocialEmisor() {
        return razonSocialEmisor;
    }

    public void setRazonSocialEmisor(String razonSocialEmisor) {
        this.razonSocialEmisor = razonSocialEmisor;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getIgv() {
        return igv;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getHashSunat() {
        return hashSunat;
    }

    public void setHashSunat(String hashSunat) {
        this.hashSunat = hashSunat;
    }

    public String getXmlSunat() {
        return xmlSunat;
    }

    public void setXmlSunat(String xmlSunat) {
        this.xmlSunat = xmlSunat;
    }

    public EstadoSunat getEstadoSunat() {
        return estadoSunat;
    }

    public void setEstadoSunat(EstadoSunat estadoSunat) {
        this.estadoSunat = estadoSunat;
    }

    public Instant getEmitidoEn() {
        return emitidoEn;
    }

    public void setEmitidoEn(Instant emitidoEn) {
        this.emitidoEn = emitidoEn;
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

    public PedidoDTO getPedido() {
        return pedido;
    }

    public void setPedido(PedidoDTO pedido) {
        this.pedido = pedido;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ComprobanteDTO)) {
            return false;
        }

        ComprobanteDTO comprobanteDTO = (ComprobanteDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, comprobanteDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ComprobanteDTO{" +
            "id=" + getId() +
            ", serie='" + getSerie() + "'" +
            ", correlativo=" + getCorrelativo() +
            ", tipo='" + getTipo() + "'" +
            ", rucEmisor='" + getRucEmisor() + "'" +
            ", razonSocialEmisor='" + getRazonSocialEmisor() + "'" +
            ", subtotal=" + getSubtotal() +
            ", igv=" + getIgv() +
            ", total=" + getTotal() +
            ", hashSunat='" + getHashSunat() + "'" +
            ", xmlSunat='" + getXmlSunat() + "'" +
            ", estadoSunat='" + getEstadoSunat() + "'" +
            ", emitidoEn='" + getEmitidoEn() + "'" +
            ", creadoPor='" + getCreadoPor() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", actualizadoPor='" + getActualizadoPor() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", pedido=" + getPedido() +
            "}";
    }
}
