package com.mycompany.myapp.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.DireccionDelivery} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DireccionDeliveryDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 255)
    private String direccion;

    @Size(max = 200)
    private String referencia;

    @Size(max = 80)
    private String distrito;

    @NotNull
    @Size(max = 15)
    private String telefono;

    @NotNull
    @Size(max = 100)
    private String nombreReceptor;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombreReceptor() {
        return nombreReceptor;
    }

    public void setNombreReceptor(String nombreReceptor) {
        this.nombreReceptor = nombreReceptor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DireccionDeliveryDTO)) {
            return false;
        }

        DireccionDeliveryDTO direccionDeliveryDTO = (DireccionDeliveryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, direccionDeliveryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DireccionDeliveryDTO{" +
            "id=" + getId() +
            ", direccion='" + getDireccion() + "'" +
            ", referencia='" + getReferencia() + "'" +
            ", distrito='" + getDistrito() + "'" +
            ", telefono='" + getTelefono() + "'" +
            ", nombreReceptor='" + getNombreReceptor() + "'" +
            "}";
    }
}
