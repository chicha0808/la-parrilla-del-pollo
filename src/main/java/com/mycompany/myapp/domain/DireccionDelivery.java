package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A DireccionDelivery.
 */
@Entity
@Table(name = "direccion_delivery")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DireccionDelivery implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 255)
    @Column(name = "direccion", length = 255, nullable = false)
    private String direccion;

    @Size(max = 200)
    @Column(name = "referencia", length = 200)
    private String referencia;

    @Size(max = 80)
    @Column(name = "distrito", length = 80)
    private String distrito;

    @NotNull
    @Size(max = 15)
    @Column(name = "telefono", length = 15, nullable = false)
    private String telefono;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombre_receptor", length = 100, nullable = false)
    private String nombreReceptor;

    @JsonIgnoreProperties(
        value = { "direccionDelivery", "detalles", "pagos", "cajero", "mesa", "cliente", "turnoCaja", "promociones", "comprobante" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "direccionDelivery")
    private Pedido pedido;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DireccionDelivery id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDireccion() {
        return this.direccion;
    }

    public DireccionDelivery direccion(String direccion) {
        this.setDireccion(direccion);
        return this;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getReferencia() {
        return this.referencia;
    }

    public DireccionDelivery referencia(String referencia) {
        this.setReferencia(referencia);
        return this;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getDistrito() {
        return this.distrito;
    }

    public DireccionDelivery distrito(String distrito) {
        this.setDistrito(distrito);
        return this;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public DireccionDelivery telefono(String telefono) {
        this.setTelefono(telefono);
        return this;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombreReceptor() {
        return this.nombreReceptor;
    }

    public DireccionDelivery nombreReceptor(String nombreReceptor) {
        this.setNombreReceptor(nombreReceptor);
        return this;
    }

    public void setNombreReceptor(String nombreReceptor) {
        this.nombreReceptor = nombreReceptor;
    }

    public Pedido getPedido() {
        return this.pedido;
    }

    public void setPedido(Pedido pedido) {
        if (this.pedido != null) {
            this.pedido.setDireccionDelivery(null);
        }
        if (pedido != null) {
            pedido.setDireccionDelivery(this);
        }
        this.pedido = pedido;
    }

    public DireccionDelivery pedido(Pedido pedido) {
        this.setPedido(pedido);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DireccionDelivery)) {
            return false;
        }
        return getId() != null && getId().equals(((DireccionDelivery) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DireccionDelivery{" +
            "id=" + getId() +
            ", direccion='" + getDireccion() + "'" +
            ", referencia='" + getReferencia() + "'" +
            ", distrito='" + getDistrito() + "'" +
            ", telefono='" + getTelefono() + "'" +
            ", nombreReceptor='" + getNombreReceptor() + "'" +
            "}";
    }
}
