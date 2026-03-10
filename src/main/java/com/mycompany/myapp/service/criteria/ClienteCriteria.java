package com.mycompany.myapp.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.Cliente} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.ClienteResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /clientes?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClienteCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter nombres;

    private StringFilter apellidos;

    private StringFilter dni;

    private StringFilter ruc;

    private StringFilter telefono;

    private StringFilter correo;

    private StringFilter direccion;

    private IntegerFilter puntosFidelidad;

    private LocalDateFilter fechaRegistro;

    private StringFilter creadoPor;

    private InstantFilter fechaCreacion;

    private StringFilter actualizadoPor;

    private InstantFilter fechaActualizacion;

    private Boolean distinct;

    public ClienteCriteria() {}

    public ClienteCriteria(ClienteCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.nombres = other.optionalNombres().map(StringFilter::copy).orElse(null);
        this.apellidos = other.optionalApellidos().map(StringFilter::copy).orElse(null);
        this.dni = other.optionalDni().map(StringFilter::copy).orElse(null);
        this.ruc = other.optionalRuc().map(StringFilter::copy).orElse(null);
        this.telefono = other.optionalTelefono().map(StringFilter::copy).orElse(null);
        this.correo = other.optionalCorreo().map(StringFilter::copy).orElse(null);
        this.direccion = other.optionalDireccion().map(StringFilter::copy).orElse(null);
        this.puntosFidelidad = other.optionalPuntosFidelidad().map(IntegerFilter::copy).orElse(null);
        this.fechaRegistro = other.optionalFechaRegistro().map(LocalDateFilter::copy).orElse(null);
        this.creadoPor = other.optionalCreadoPor().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.actualizadoPor = other.optionalActualizadoPor().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ClienteCriteria copy() {
        return new ClienteCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getNombres() {
        return nombres;
    }

    public Optional<StringFilter> optionalNombres() {
        return Optional.ofNullable(nombres);
    }

    public StringFilter nombres() {
        if (nombres == null) {
            setNombres(new StringFilter());
        }
        return nombres;
    }

    public void setNombres(StringFilter nombres) {
        this.nombres = nombres;
    }

    public StringFilter getApellidos() {
        return apellidos;
    }

    public Optional<StringFilter> optionalApellidos() {
        return Optional.ofNullable(apellidos);
    }

    public StringFilter apellidos() {
        if (apellidos == null) {
            setApellidos(new StringFilter());
        }
        return apellidos;
    }

    public void setApellidos(StringFilter apellidos) {
        this.apellidos = apellidos;
    }

    public StringFilter getDni() {
        return dni;
    }

    public Optional<StringFilter> optionalDni() {
        return Optional.ofNullable(dni);
    }

    public StringFilter dni() {
        if (dni == null) {
            setDni(new StringFilter());
        }
        return dni;
    }

    public void setDni(StringFilter dni) {
        this.dni = dni;
    }

    public StringFilter getRuc() {
        return ruc;
    }

    public Optional<StringFilter> optionalRuc() {
        return Optional.ofNullable(ruc);
    }

    public StringFilter ruc() {
        if (ruc == null) {
            setRuc(new StringFilter());
        }
        return ruc;
    }

    public void setRuc(StringFilter ruc) {
        this.ruc = ruc;
    }

    public StringFilter getTelefono() {
        return telefono;
    }

    public Optional<StringFilter> optionalTelefono() {
        return Optional.ofNullable(telefono);
    }

    public StringFilter telefono() {
        if (telefono == null) {
            setTelefono(new StringFilter());
        }
        return telefono;
    }

    public void setTelefono(StringFilter telefono) {
        this.telefono = telefono;
    }

    public StringFilter getCorreo() {
        return correo;
    }

    public Optional<StringFilter> optionalCorreo() {
        return Optional.ofNullable(correo);
    }

    public StringFilter correo() {
        if (correo == null) {
            setCorreo(new StringFilter());
        }
        return correo;
    }

    public void setCorreo(StringFilter correo) {
        this.correo = correo;
    }

    public StringFilter getDireccion() {
        return direccion;
    }

    public Optional<StringFilter> optionalDireccion() {
        return Optional.ofNullable(direccion);
    }

    public StringFilter direccion() {
        if (direccion == null) {
            setDireccion(new StringFilter());
        }
        return direccion;
    }

    public void setDireccion(StringFilter direccion) {
        this.direccion = direccion;
    }

    public IntegerFilter getPuntosFidelidad() {
        return puntosFidelidad;
    }

    public Optional<IntegerFilter> optionalPuntosFidelidad() {
        return Optional.ofNullable(puntosFidelidad);
    }

    public IntegerFilter puntosFidelidad() {
        if (puntosFidelidad == null) {
            setPuntosFidelidad(new IntegerFilter());
        }
        return puntosFidelidad;
    }

    public void setPuntosFidelidad(IntegerFilter puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }

    public LocalDateFilter getFechaRegistro() {
        return fechaRegistro;
    }

    public Optional<LocalDateFilter> optionalFechaRegistro() {
        return Optional.ofNullable(fechaRegistro);
    }

    public LocalDateFilter fechaRegistro() {
        if (fechaRegistro == null) {
            setFechaRegistro(new LocalDateFilter());
        }
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateFilter fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public StringFilter getCreadoPor() {
        return creadoPor;
    }

    public Optional<StringFilter> optionalCreadoPor() {
        return Optional.ofNullable(creadoPor);
    }

    public StringFilter creadoPor() {
        if (creadoPor == null) {
            setCreadoPor(new StringFilter());
        }
        return creadoPor;
    }

    public void setCreadoPor(StringFilter creadoPor) {
        this.creadoPor = creadoPor;
    }

    public InstantFilter getFechaCreacion() {
        return fechaCreacion;
    }

    public Optional<InstantFilter> optionalFechaCreacion() {
        return Optional.ofNullable(fechaCreacion);
    }

    public InstantFilter fechaCreacion() {
        if (fechaCreacion == null) {
            setFechaCreacion(new InstantFilter());
        }
        return fechaCreacion;
    }

    public void setFechaCreacion(InstantFilter fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public StringFilter getActualizadoPor() {
        return actualizadoPor;
    }

    public Optional<StringFilter> optionalActualizadoPor() {
        return Optional.ofNullable(actualizadoPor);
    }

    public StringFilter actualizadoPor() {
        if (actualizadoPor == null) {
            setActualizadoPor(new StringFilter());
        }
        return actualizadoPor;
    }

    public void setActualizadoPor(StringFilter actualizadoPor) {
        this.actualizadoPor = actualizadoPor;
    }

    public InstantFilter getFechaActualizacion() {
        return fechaActualizacion;
    }

    public Optional<InstantFilter> optionalFechaActualizacion() {
        return Optional.ofNullable(fechaActualizacion);
    }

    public InstantFilter fechaActualizacion() {
        if (fechaActualizacion == null) {
            setFechaActualizacion(new InstantFilter());
        }
        return fechaActualizacion;
    }

    public void setFechaActualizacion(InstantFilter fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ClienteCriteria that = (ClienteCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(nombres, that.nombres) &&
            Objects.equals(apellidos, that.apellidos) &&
            Objects.equals(dni, that.dni) &&
            Objects.equals(ruc, that.ruc) &&
            Objects.equals(telefono, that.telefono) &&
            Objects.equals(correo, that.correo) &&
            Objects.equals(direccion, that.direccion) &&
            Objects.equals(puntosFidelidad, that.puntosFidelidad) &&
            Objects.equals(fechaRegistro, that.fechaRegistro) &&
            Objects.equals(creadoPor, that.creadoPor) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(actualizadoPor, that.actualizadoPor) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            nombres,
            apellidos,
            dni,
            ruc,
            telefono,
            correo,
            direccion,
            puntosFidelidad,
            fechaRegistro,
            creadoPor,
            fechaCreacion,
            actualizadoPor,
            fechaActualizacion,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClienteCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalNombres().map(f -> "nombres=" + f + ", ").orElse("") +
            optionalApellidos().map(f -> "apellidos=" + f + ", ").orElse("") +
            optionalDni().map(f -> "dni=" + f + ", ").orElse("") +
            optionalRuc().map(f -> "ruc=" + f + ", ").orElse("") +
            optionalTelefono().map(f -> "telefono=" + f + ", ").orElse("") +
            optionalCorreo().map(f -> "correo=" + f + ", ").orElse("") +
            optionalDireccion().map(f -> "direccion=" + f + ", ").orElse("") +
            optionalPuntosFidelidad().map(f -> "puntosFidelidad=" + f + ", ").orElse("") +
            optionalFechaRegistro().map(f -> "fechaRegistro=" + f + ", ").orElse("") +
            optionalCreadoPor().map(f -> "creadoPor=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalActualizadoPor().map(f -> "actualizadoPor=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
