package com.mycompany.myapp.service.dto;

import com.mycompany.myapp.domain.enumeration.EstadoTurno;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.TurnoCaja} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TurnoCajaDTO implements Serializable {

    private Long id;

    @NotNull
    private Instant fechaApertura;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal montoApertura;

    private Instant fechaCierre;

    @DecimalMin(value = "0")
    private BigDecimal montoEfectivoReal;

    @DecimalMin(value = "0")
    private BigDecimal montoEsperado;

    private BigDecimal diferencia;

    @Size(max = 500)
    private String observaciones;

    @NotNull
    private EstadoTurno estado;

    @Size(max = 50)
    private String creadoPor;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String actualizadoPor;

    private Instant fechaActualizacion;

    private UsuarioSistemaDTO cajero;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(Instant fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public BigDecimal getMontoApertura() {
        return montoApertura;
    }

    public void setMontoApertura(BigDecimal montoApertura) {
        this.montoApertura = montoApertura;
    }

    public Instant getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(Instant fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public BigDecimal getMontoEfectivoReal() {
        return montoEfectivoReal;
    }

    public void setMontoEfectivoReal(BigDecimal montoEfectivoReal) {
        this.montoEfectivoReal = montoEfectivoReal;
    }

    public BigDecimal getMontoEsperado() {
        return montoEsperado;
    }

    public void setMontoEsperado(BigDecimal montoEsperado) {
        this.montoEsperado = montoEsperado;
    }

    public BigDecimal getDiferencia() {
        return diferencia;
    }

    public void setDiferencia(BigDecimal diferencia) {
        this.diferencia = diferencia;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public EstadoTurno getEstado() {
        return estado;
    }

    public void setEstado(EstadoTurno estado) {
        this.estado = estado;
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

    public UsuarioSistemaDTO getCajero() {
        return cajero;
    }

    public void setCajero(UsuarioSistemaDTO cajero) {
        this.cajero = cajero;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TurnoCajaDTO)) {
            return false;
        }

        TurnoCajaDTO turnoCajaDTO = (TurnoCajaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, turnoCajaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TurnoCajaDTO{" +
            "id=" + getId() +
            ", fechaApertura='" + getFechaApertura() + "'" +
            ", montoApertura=" + getMontoApertura() +
            ", fechaCierre='" + getFechaCierre() + "'" +
            ", montoEfectivoReal=" + getMontoEfectivoReal() +
            ", montoEsperado=" + getMontoEsperado() +
            ", diferencia=" + getDiferencia() +
            ", observaciones='" + getObservaciones() + "'" +
            ", estado='" + getEstado() + "'" +
            ", creadoPor='" + getCreadoPor() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", actualizadoPor='" + getActualizadoPor() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", cajero=" + getCajero() +
            "}";
    }
}
