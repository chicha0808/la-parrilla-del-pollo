package com.mycompany.myapp.service.dto;

import com.mycompany.myapp.domain.enumeration.EstadoMesa;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.Mesa} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MesaDTO implements Serializable {

    private Long id;

    @NotNull
    @Min(value = 1)
    private Integer numero;

    @NotNull
    @Min(value = 1)
    private Integer capacidad;

    @NotNull
    private EstadoMesa estado;

    @Size(max = 255)
    private String qrCode;

    @Size(max = 50)
    private String creadoPor;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String actualizadoPor;

    private Instant fechaActualizacion;

    private AmbienteDTO ambiente;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public EstadoMesa getEstado() {
        return estado;
    }

    public void setEstado(EstadoMesa estado) {
        this.estado = estado;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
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

    public AmbienteDTO getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(AmbienteDTO ambiente) {
        this.ambiente = ambiente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MesaDTO)) {
            return false;
        }

        MesaDTO mesaDTO = (MesaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mesaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MesaDTO{" +
            "id=" + getId() +
            ", numero=" + getNumero() +
            ", capacidad=" + getCapacidad() +
            ", estado='" + getEstado() + "'" +
            ", qrCode='" + getQrCode() + "'" +
            ", creadoPor='" + getCreadoPor() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", actualizadoPor='" + getActualizadoPor() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", ambiente=" + getAmbiente() +
            "}";
    }
}
