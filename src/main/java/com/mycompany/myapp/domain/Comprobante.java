package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.myapp.domain.enumeration.EstadoSunat;
import com.mycompany.myapp.domain.enumeration.TipoComprobante;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Comprobante.
 */
@Entity
@Table(name = "comprobante")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Comprobante implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 5)
    @Column(name = "serie", length = 5, nullable = false)
    private String serie;

    @NotNull
    @Min(value = 1)
    @Column(name = "correlativo", nullable = false)
    private Integer correlativo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoComprobante tipo;

    @NotNull
    @Size(max = 11)
    @Column(name = "ruc_emisor", length = 11, nullable = false)
    private String rucEmisor;

    @NotNull
    @Size(max = 200)
    @Column(name = "razon_social_emisor", length = 200, nullable = false)
    private String razonSocialEmisor;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "subtotal", precision = 21, scale = 2, nullable = false)
    private BigDecimal subtotal;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "igv", precision = 21, scale = 2, nullable = false)
    private BigDecimal igv;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "total", precision = 21, scale = 2, nullable = false)
    private BigDecimal total;

    @Size(max = 512)
    @Column(name = "hash_sunat", length = 512)
    private String hashSunat;

    @Size(max = 2000)
    @Column(name = "xml_sunat", length = 2000)
    private String xmlSunat;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_sunat", nullable = false)
    private EstadoSunat estadoSunat;

    @NotNull
    @Column(name = "emitido_en", nullable = false)
    private Instant emitidoEn;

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

    @JsonIgnoreProperties(
        value = { "direccionDelivery", "detalles", "pagos", "cajero", "mesa", "cliente", "turnoCaja", "promociones", "comprobante" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private Pedido pedido;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Comprobante id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSerie() {
        return this.serie;
    }

    public Comprobante serie(String serie) {
        this.setSerie(serie);
        return this;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public Integer getCorrelativo() {
        return this.correlativo;
    }

    public Comprobante correlativo(Integer correlativo) {
        this.setCorrelativo(correlativo);
        return this;
    }

    public void setCorrelativo(Integer correlativo) {
        this.correlativo = correlativo;
    }

    public TipoComprobante getTipo() {
        return this.tipo;
    }

    public Comprobante tipo(TipoComprobante tipo) {
        this.setTipo(tipo);
        return this;
    }

    public void setTipo(TipoComprobante tipo) {
        this.tipo = tipo;
    }

    public String getRucEmisor() {
        return this.rucEmisor;
    }

    public Comprobante rucEmisor(String rucEmisor) {
        this.setRucEmisor(rucEmisor);
        return this;
    }

    public void setRucEmisor(String rucEmisor) {
        this.rucEmisor = rucEmisor;
    }

    public String getRazonSocialEmisor() {
        return this.razonSocialEmisor;
    }

    public Comprobante razonSocialEmisor(String razonSocialEmisor) {
        this.setRazonSocialEmisor(razonSocialEmisor);
        return this;
    }

    public void setRazonSocialEmisor(String razonSocialEmisor) {
        this.razonSocialEmisor = razonSocialEmisor;
    }

    public BigDecimal getSubtotal() {
        return this.subtotal;
    }

    public Comprobante subtotal(BigDecimal subtotal) {
        this.setSubtotal(subtotal);
        return this;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getIgv() {
        return this.igv;
    }

    public Comprobante igv(BigDecimal igv) {
        this.setIgv(igv);
        return this;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public BigDecimal getTotal() {
        return this.total;
    }

    public Comprobante total(BigDecimal total) {
        this.setTotal(total);
        return this;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getHashSunat() {
        return this.hashSunat;
    }

    public Comprobante hashSunat(String hashSunat) {
        this.setHashSunat(hashSunat);
        return this;
    }

    public void setHashSunat(String hashSunat) {
        this.hashSunat = hashSunat;
    }

    public String getXmlSunat() {
        return this.xmlSunat;
    }

    public Comprobante xmlSunat(String xmlSunat) {
        this.setXmlSunat(xmlSunat);
        return this;
    }

    public void setXmlSunat(String xmlSunat) {
        this.xmlSunat = xmlSunat;
    }

    public EstadoSunat getEstadoSunat() {
        return this.estadoSunat;
    }

    public Comprobante estadoSunat(EstadoSunat estadoSunat) {
        this.setEstadoSunat(estadoSunat);
        return this;
    }

    public void setEstadoSunat(EstadoSunat estadoSunat) {
        this.estadoSunat = estadoSunat;
    }

    public Instant getEmitidoEn() {
        return this.emitidoEn;
    }

    public Comprobante emitidoEn(Instant emitidoEn) {
        this.setEmitidoEn(emitidoEn);
        return this;
    }

    public void setEmitidoEn(Instant emitidoEn) {
        this.emitidoEn = emitidoEn;
    }

    public String getCreadoPor() {
        return this.creadoPor;
    }

    public Comprobante creadoPor(String creadoPor) {
        this.setCreadoPor(creadoPor);
        return this;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Comprobante fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getActualizadoPor() {
        return this.actualizadoPor;
    }

    public Comprobante actualizadoPor(String actualizadoPor) {
        this.setActualizadoPor(actualizadoPor);
        return this;
    }

    public void setActualizadoPor(String actualizadoPor) {
        this.actualizadoPor = actualizadoPor;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public Comprobante fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Pedido getPedido() {
        return this.pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Comprobante pedido(Pedido pedido) {
        this.setPedido(pedido);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Comprobante)) {
            return false;
        }
        return getId() != null && getId().equals(((Comprobante) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Comprobante{" +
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
            "}";
    }
}
