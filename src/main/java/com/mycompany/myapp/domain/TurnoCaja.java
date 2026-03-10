package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.myapp.domain.enumeration.EstadoTurno;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A TurnoCaja.
 */
@Entity
@Table(name = "turno_caja")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TurnoCaja implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_apertura", nullable = false)
    private Instant fechaApertura;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "monto_apertura", precision = 21, scale = 2, nullable = false)
    private BigDecimal montoApertura;

    @Column(name = "fecha_cierre")
    private Instant fechaCierre;

    @DecimalMin(value = "0")
    @Column(name = "monto_efectivo_real", precision = 21, scale = 2)
    private BigDecimal montoEfectivoReal;

    @DecimalMin(value = "0")
    @Column(name = "monto_esperado", precision = 21, scale = 2)
    private BigDecimal montoEsperado;

    @Column(name = "diferencia", precision = 21, scale = 2)
    private BigDecimal diferencia;

    @Size(max = 500)
    @Column(name = "observaciones", length = 500)
    private String observaciones;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoTurno estado;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "turnoCaja")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "cajero", "turnoCaja" }, allowSetters = true)
    private Set<MovimientoCaja> movimientos = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "empleado" }, allowSetters = true)
    private UsuarioSistema cajero;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public TurnoCaja id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaApertura() {
        return this.fechaApertura;
    }

    public TurnoCaja fechaApertura(Instant fechaApertura) {
        this.setFechaApertura(fechaApertura);
        return this;
    }

    public void setFechaApertura(Instant fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public BigDecimal getMontoApertura() {
        return this.montoApertura;
    }

    public TurnoCaja montoApertura(BigDecimal montoApertura) {
        this.setMontoApertura(montoApertura);
        return this;
    }

    public void setMontoApertura(BigDecimal montoApertura) {
        this.montoApertura = montoApertura;
    }

    public Instant getFechaCierre() {
        return this.fechaCierre;
    }

    public TurnoCaja fechaCierre(Instant fechaCierre) {
        this.setFechaCierre(fechaCierre);
        return this;
    }

    public void setFechaCierre(Instant fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    public BigDecimal getMontoEfectivoReal() {
        return this.montoEfectivoReal;
    }

    public TurnoCaja montoEfectivoReal(BigDecimal montoEfectivoReal) {
        this.setMontoEfectivoReal(montoEfectivoReal);
        return this;
    }

    public void setMontoEfectivoReal(BigDecimal montoEfectivoReal) {
        this.montoEfectivoReal = montoEfectivoReal;
    }

    public BigDecimal getMontoEsperado() {
        return this.montoEsperado;
    }

    public TurnoCaja montoEsperado(BigDecimal montoEsperado) {
        this.setMontoEsperado(montoEsperado);
        return this;
    }

    public void setMontoEsperado(BigDecimal montoEsperado) {
        this.montoEsperado = montoEsperado;
    }

    public BigDecimal getDiferencia() {
        return this.diferencia;
    }

    public TurnoCaja diferencia(BigDecimal diferencia) {
        this.setDiferencia(diferencia);
        return this;
    }

    public void setDiferencia(BigDecimal diferencia) {
        this.diferencia = diferencia;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public TurnoCaja observaciones(String observaciones) {
        this.setObservaciones(observaciones);
        return this;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public EstadoTurno getEstado() {
        return this.estado;
    }

    public TurnoCaja estado(EstadoTurno estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoTurno estado) {
        this.estado = estado;
    }

    public String getCreadoPor() {
        return this.creadoPor;
    }

    public TurnoCaja creadoPor(String creadoPor) {
        this.setCreadoPor(creadoPor);
        return this;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public TurnoCaja fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getActualizadoPor() {
        return this.actualizadoPor;
    }

    public TurnoCaja actualizadoPor(String actualizadoPor) {
        this.setActualizadoPor(actualizadoPor);
        return this;
    }

    public void setActualizadoPor(String actualizadoPor) {
        this.actualizadoPor = actualizadoPor;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public TurnoCaja fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Set<MovimientoCaja> getMovimientos() {
        return this.movimientos;
    }

    public void setMovimientos(Set<MovimientoCaja> movimientoCajas) {
        if (this.movimientos != null) {
            this.movimientos.forEach(i -> i.setTurnoCaja(null));
        }
        if (movimientoCajas != null) {
            movimientoCajas.forEach(i -> i.setTurnoCaja(this));
        }
        this.movimientos = movimientoCajas;
    }

    public TurnoCaja movimientos(Set<MovimientoCaja> movimientoCajas) {
        this.setMovimientos(movimientoCajas);
        return this;
    }

    public TurnoCaja addMovimientos(MovimientoCaja movimientoCaja) {
        this.movimientos.add(movimientoCaja);
        movimientoCaja.setTurnoCaja(this);
        return this;
    }

    public TurnoCaja removeMovimientos(MovimientoCaja movimientoCaja) {
        this.movimientos.remove(movimientoCaja);
        movimientoCaja.setTurnoCaja(null);
        return this;
    }

    public UsuarioSistema getCajero() {
        return this.cajero;
    }

    public void setCajero(UsuarioSistema usuarioSistema) {
        this.cajero = usuarioSistema;
    }

    public TurnoCaja cajero(UsuarioSistema usuarioSistema) {
        this.setCajero(usuarioSistema);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TurnoCaja)) {
            return false;
        }
        return getId() != null && getId().equals(((TurnoCaja) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TurnoCaja{" +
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
            "}";
    }
}
