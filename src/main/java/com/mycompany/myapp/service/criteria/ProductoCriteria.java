package com.mycompany.myapp.service.criteria;

import com.mycompany.myapp.domain.enumeration.EstadoProducto;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.mycompany.myapp.domain.Producto} entity. This class is used
 * in {@link com.mycompany.myapp.web.rest.ProductoResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /productos?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProductoCriteria implements Serializable, Criteria {

    /**
     * Class for filtering EstadoProducto
     */
    public static class EstadoProductoFilter extends Filter<EstadoProducto> {

        public EstadoProductoFilter() {}

        public EstadoProductoFilter(EstadoProductoFilter filter) {
            super(filter);
        }

        @Override
        public EstadoProductoFilter copy() {
            return new EstadoProductoFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigo;

    private StringFilter nombre;

    private StringFilter descripcion;

    private BigDecimalFilter precio;

    private BooleanFilter esCombo;

    private EstadoProductoFilter estado;

    private StringFilter imagenUrl;

    private IntegerFilter tiempoPreparacion;

    private StringFilter creadoPor;

    private InstantFilter fechaCreacion;

    private StringFilter actualizadoPor;

    private InstantFilter fechaActualizacion;

    private LongFilter itemsComboId;

    private LongFilter variantesId;

    private LongFilter categoriaId;

    private Boolean distinct;

    public ProductoCriteria() {}

    public ProductoCriteria(ProductoCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.codigo = other.optionalCodigo().map(StringFilter::copy).orElse(null);
        this.nombre = other.optionalNombre().map(StringFilter::copy).orElse(null);
        this.descripcion = other.optionalDescripcion().map(StringFilter::copy).orElse(null);
        this.precio = other.optionalPrecio().map(BigDecimalFilter::copy).orElse(null);
        this.esCombo = other.optionalEsCombo().map(BooleanFilter::copy).orElse(null);
        this.estado = other.optionalEstado().map(EstadoProductoFilter::copy).orElse(null);
        this.imagenUrl = other.optionalImagenUrl().map(StringFilter::copy).orElse(null);
        this.tiempoPreparacion = other.optionalTiempoPreparacion().map(IntegerFilter::copy).orElse(null);
        this.creadoPor = other.optionalCreadoPor().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.actualizadoPor = other.optionalActualizadoPor().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.itemsComboId = other.optionalItemsComboId().map(LongFilter::copy).orElse(null);
        this.variantesId = other.optionalVariantesId().map(LongFilter::copy).orElse(null);
        this.categoriaId = other.optionalCategoriaId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProductoCriteria copy() {
        return new ProductoCriteria(this);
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

    public StringFilter getCodigo() {
        return codigo;
    }

    public Optional<StringFilter> optionalCodigo() {
        return Optional.ofNullable(codigo);
    }

    public StringFilter codigo() {
        if (codigo == null) {
            setCodigo(new StringFilter());
        }
        return codigo;
    }

    public void setCodigo(StringFilter codigo) {
        this.codigo = codigo;
    }

    public StringFilter getNombre() {
        return nombre;
    }

    public Optional<StringFilter> optionalNombre() {
        return Optional.ofNullable(nombre);
    }

    public StringFilter nombre() {
        if (nombre == null) {
            setNombre(new StringFilter());
        }
        return nombre;
    }

    public void setNombre(StringFilter nombre) {
        this.nombre = nombre;
    }

    public StringFilter getDescripcion() {
        return descripcion;
    }

    public Optional<StringFilter> optionalDescripcion() {
        return Optional.ofNullable(descripcion);
    }

    public StringFilter descripcion() {
        if (descripcion == null) {
            setDescripcion(new StringFilter());
        }
        return descripcion;
    }

    public void setDescripcion(StringFilter descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimalFilter getPrecio() {
        return precio;
    }

    public Optional<BigDecimalFilter> optionalPrecio() {
        return Optional.ofNullable(precio);
    }

    public BigDecimalFilter precio() {
        if (precio == null) {
            setPrecio(new BigDecimalFilter());
        }
        return precio;
    }

    public void setPrecio(BigDecimalFilter precio) {
        this.precio = precio;
    }

    public BooleanFilter getEsCombo() {
        return esCombo;
    }

    public Optional<BooleanFilter> optionalEsCombo() {
        return Optional.ofNullable(esCombo);
    }

    public BooleanFilter esCombo() {
        if (esCombo == null) {
            setEsCombo(new BooleanFilter());
        }
        return esCombo;
    }

    public void setEsCombo(BooleanFilter esCombo) {
        this.esCombo = esCombo;
    }

    public EstadoProductoFilter getEstado() {
        return estado;
    }

    public Optional<EstadoProductoFilter> optionalEstado() {
        return Optional.ofNullable(estado);
    }

    public EstadoProductoFilter estado() {
        if (estado == null) {
            setEstado(new EstadoProductoFilter());
        }
        return estado;
    }

    public void setEstado(EstadoProductoFilter estado) {
        this.estado = estado;
    }

    public StringFilter getImagenUrl() {
        return imagenUrl;
    }

    public Optional<StringFilter> optionalImagenUrl() {
        return Optional.ofNullable(imagenUrl);
    }

    public StringFilter imagenUrl() {
        if (imagenUrl == null) {
            setImagenUrl(new StringFilter());
        }
        return imagenUrl;
    }

    public void setImagenUrl(StringFilter imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public IntegerFilter getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public Optional<IntegerFilter> optionalTiempoPreparacion() {
        return Optional.ofNullable(tiempoPreparacion);
    }

    public IntegerFilter tiempoPreparacion() {
        if (tiempoPreparacion == null) {
            setTiempoPreparacion(new IntegerFilter());
        }
        return tiempoPreparacion;
    }

    public void setTiempoPreparacion(IntegerFilter tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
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

    public LongFilter getItemsComboId() {
        return itemsComboId;
    }

    public Optional<LongFilter> optionalItemsComboId() {
        return Optional.ofNullable(itemsComboId);
    }

    public LongFilter itemsComboId() {
        if (itemsComboId == null) {
            setItemsComboId(new LongFilter());
        }
        return itemsComboId;
    }

    public void setItemsComboId(LongFilter itemsComboId) {
        this.itemsComboId = itemsComboId;
    }

    public LongFilter getVariantesId() {
        return variantesId;
    }

    public Optional<LongFilter> optionalVariantesId() {
        return Optional.ofNullable(variantesId);
    }

    public LongFilter variantesId() {
        if (variantesId == null) {
            setVariantesId(new LongFilter());
        }
        return variantesId;
    }

    public void setVariantesId(LongFilter variantesId) {
        this.variantesId = variantesId;
    }

    public LongFilter getCategoriaId() {
        return categoriaId;
    }

    public Optional<LongFilter> optionalCategoriaId() {
        return Optional.ofNullable(categoriaId);
    }

    public LongFilter categoriaId() {
        if (categoriaId == null) {
            setCategoriaId(new LongFilter());
        }
        return categoriaId;
    }

    public void setCategoriaId(LongFilter categoriaId) {
        this.categoriaId = categoriaId;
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
        final ProductoCriteria that = (ProductoCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigo, that.codigo) &&
            Objects.equals(nombre, that.nombre) &&
            Objects.equals(descripcion, that.descripcion) &&
            Objects.equals(precio, that.precio) &&
            Objects.equals(esCombo, that.esCombo) &&
            Objects.equals(estado, that.estado) &&
            Objects.equals(imagenUrl, that.imagenUrl) &&
            Objects.equals(tiempoPreparacion, that.tiempoPreparacion) &&
            Objects.equals(creadoPor, that.creadoPor) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(actualizadoPor, that.actualizadoPor) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(itemsComboId, that.itemsComboId) &&
            Objects.equals(variantesId, that.variantesId) &&
            Objects.equals(categoriaId, that.categoriaId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codigo,
            nombre,
            descripcion,
            precio,
            esCombo,
            estado,
            imagenUrl,
            tiempoPreparacion,
            creadoPor,
            fechaCreacion,
            actualizadoPor,
            fechaActualizacion,
            itemsComboId,
            variantesId,
            categoriaId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProductoCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCodigo().map(f -> "codigo=" + f + ", ").orElse("") +
            optionalNombre().map(f -> "nombre=" + f + ", ").orElse("") +
            optionalDescripcion().map(f -> "descripcion=" + f + ", ").orElse("") +
            optionalPrecio().map(f -> "precio=" + f + ", ").orElse("") +
            optionalEsCombo().map(f -> "esCombo=" + f + ", ").orElse("") +
            optionalEstado().map(f -> "estado=" + f + ", ").orElse("") +
            optionalImagenUrl().map(f -> "imagenUrl=" + f + ", ").orElse("") +
            optionalTiempoPreparacion().map(f -> "tiempoPreparacion=" + f + ", ").orElse("") +
            optionalCreadoPor().map(f -> "creadoPor=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalActualizadoPor().map(f -> "actualizadoPor=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalItemsComboId().map(f -> "itemsComboId=" + f + ", ").orElse("") +
            optionalVariantesId().map(f -> "variantesId=" + f + ", ").orElse("") +
            optionalCategoriaId().map(f -> "categoriaId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
