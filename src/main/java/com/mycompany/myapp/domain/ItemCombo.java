package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ItemCombo.
 */
@Entity
@Table(name = "item_combo")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ItemCombo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Min(value = 1)
    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Size(max = 100)
    @Column(name = "descripcion_opcional", length = 100)
    private String descripcionOpcional;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "itemsCombos", "variantes", "categoria" }, allowSetters = true)
    private Producto productoHijo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "itemsCombos", "variantes", "categoria" }, allowSetters = true)
    private Producto productoPadre;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ItemCombo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return this.cantidad;
    }

    public ItemCombo cantidad(Integer cantidad) {
        this.setCantidad(cantidad);
        return this;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getDescripcionOpcional() {
        return this.descripcionOpcional;
    }

    public ItemCombo descripcionOpcional(String descripcionOpcional) {
        this.setDescripcionOpcional(descripcionOpcional);
        return this;
    }

    public void setDescripcionOpcional(String descripcionOpcional) {
        this.descripcionOpcional = descripcionOpcional;
    }

    public Producto getProductoHijo() {
        return this.productoHijo;
    }

    public void setProductoHijo(Producto producto) {
        this.productoHijo = producto;
    }

    public ItemCombo productoHijo(Producto producto) {
        this.setProductoHijo(producto);
        return this;
    }

    public Producto getProductoPadre() {
        return this.productoPadre;
    }

    public void setProductoPadre(Producto producto) {
        this.productoPadre = producto;
    }

    public ItemCombo productoPadre(Producto producto) {
        this.setProductoPadre(producto);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ItemCombo)) {
            return false;
        }
        return getId() != null && getId().equals(((ItemCombo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ItemCombo{" +
            "id=" + getId() +
            ", cantidad=" + getCantidad() +
            ", descripcionOpcional='" + getDescripcionOpcional() + "'" +
            "}";
    }
}
