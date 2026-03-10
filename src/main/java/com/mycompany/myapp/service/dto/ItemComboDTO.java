package com.mycompany.myapp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.ItemCombo} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ItemComboDTO implements Serializable {

    private Long id;

    @NotNull
    @Min(value = 1)
    private Integer cantidad;

    @Size(max = 100)
    private String descripcionOpcional;

    private ProductoDTO productoHijo;

    private ProductoDTO productoPadre;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getDescripcionOpcional() {
        return descripcionOpcional;
    }

    public void setDescripcionOpcional(String descripcionOpcional) {
        this.descripcionOpcional = descripcionOpcional;
    }

    public ProductoDTO getProductoHijo() {
        return productoHijo;
    }

    public void setProductoHijo(ProductoDTO productoHijo) {
        this.productoHijo = productoHijo;
    }

    public ProductoDTO getProductoPadre() {
        return productoPadre;
    }

    public void setProductoPadre(ProductoDTO productoPadre) {
        this.productoPadre = productoPadre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ItemComboDTO)) {
            return false;
        }

        ItemComboDTO itemComboDTO = (ItemComboDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, itemComboDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ItemComboDTO{" +
            "id=" + getId() +
            ", cantidad=" + getCantidad() +
            ", descripcionOpcional='" + getDescripcionOpcional() + "'" +
            ", productoHijo=" + getProductoHijo() +
            ", productoPadre=" + getProductoPadre() +
            "}";
    }
}
