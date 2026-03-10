package com.mycompany.myapp.service.dto;

import com.mycompany.myapp.domain.enumeration.TipoMovimiento;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.mycompany.myapp.domain.MovimientoCaja} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MovimientoCajaDTO implements Serializable {

    private Long id;

    @NotNull
    private TipoMovimiento tipo;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal monto;

    @NotNull
    @Size(max = 300)
    private String descripcion;

    @NotNull
    private Instant fechaHora;

    @Size(max = 100)
    private String comprobante;

    @Size(max = 50)
    private String creadoPor;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String actualizadoPor;

    private Instant fechaActualizacion;

    private UsuarioSistemaDTO cajero;

    private TurnoCajaDTO turnoCaja;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public void setTipo(TipoMovimiento tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Instant getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Instant fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getComprobante() {
        return comprobante;
    }

    public void setComprobante(String comprobante) {
        this.comprobante = comprobante;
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

    public TurnoCajaDTO getTurnoCaja() {
        return turnoCaja;
    }

    public void setTurnoCaja(TurnoCajaDTO turnoCaja) {
        this.turnoCaja = turnoCaja;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MovimientoCajaDTO)) {
            return false;
        }

        MovimientoCajaDTO movimientoCajaDTO = (MovimientoCajaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, movimientoCajaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MovimientoCajaDTO{" +
            "id=" + getId() +
            ", tipo='" + getTipo() + "'" +
            ", monto=" + getMonto() +
            ", descripcion='" + getDescripcion() + "'" +
            ", fechaHora='" + getFechaHora() + "'" +
            ", comprobante='" + getComprobante() + "'" +
            ", creadoPor='" + getCreadoPor() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", actualizadoPor='" + getActualizadoPor() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", cajero=" + getCajero() +
            ", turnoCaja=" + getTurnoCaja() +
            "}";
    }
}
