package com.mycompany.myapp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.VarianteProducto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VarianteProductoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 80)
    private String nombre;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal precio;

    @NotNull
    private Boolean disponible;

    private ProductoDTO producto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public ProductoDTO getProducto() {
        return producto;
    }

    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VarianteProductoDTO)) {
            return false;
        }

        VarianteProductoDTO varianteProductoDTO = (VarianteProductoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, varianteProductoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VarianteProductoDTO{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", precio=" + getPrecio() +
            ", disponible='" + getDisponible() + "'" +
            ", producto=" + getProducto() +
            "}";
    }
}
