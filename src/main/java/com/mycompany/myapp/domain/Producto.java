package com.mycompany.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.mycompany.myapp.domain.enumeration.EstadoProducto;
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
 * A Producto.
 */
@Entity
@Table(name = "producto")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 30)
    @Column(name = "codigo", length = 30, nullable = false, unique = true)
    private String codigo;

    @NotNull
    @Size(max = 150)
    @Column(name = "nombre", length = 150, nullable = false)
    private String nombre;

    @Size(max = 500)
    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "precio", precision = 21, scale = 2, nullable = false)
    private BigDecimal precio;

    @NotNull
    @Column(name = "es_combo", nullable = false)
    private Boolean esCombo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoProducto estado;

    @Size(max = 500)
    @Column(name = "imagen_url", length = 500)
    private String imagenUrl;

    @Min(value = 0)
    @Column(name = "tiempo_preparacion")
    private Integer tiempoPreparacion;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "productoPadre")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "productoHijo", "productoPadre" }, allowSetters = true)
    private Set<ItemCombo> itemsCombos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "producto")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "producto" }, allowSetters = true)
    private Set<VarianteProducto> variantes = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "productos" }, allowSetters = true)
    private Categoria categoria;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Producto id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public Producto codigo(String codigo) {
        this.setCodigo(codigo);
        return this;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Producto nombre(String nombre) {
        this.setNombre(nombre);
        return this;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Producto descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return this.precio;
    }

    public Producto precio(BigDecimal precio) {
        this.setPrecio(precio);
        return this;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Boolean getEsCombo() {
        return this.esCombo;
    }

    public Producto esCombo(Boolean esCombo) {
        this.setEsCombo(esCombo);
        return this;
    }

    public void setEsCombo(Boolean esCombo) {
        this.esCombo = esCombo;
    }

    public EstadoProducto getEstado() {
        return this.estado;
    }

    public Producto estado(EstadoProducto estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoProducto estado) {
        this.estado = estado;
    }

    public String getImagenUrl() {
        return this.imagenUrl;
    }

    public Producto imagenUrl(String imagenUrl) {
        this.setImagenUrl(imagenUrl);
        return this;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public Integer getTiempoPreparacion() {
        return this.tiempoPreparacion;
    }

    public Producto tiempoPreparacion(Integer tiempoPreparacion) {
        this.setTiempoPreparacion(tiempoPreparacion);
        return this;
    }

    public void setTiempoPreparacion(Integer tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
    }

    public String getCreadoPor() {
        return this.creadoPor;
    }

    public Producto creadoPor(String creadoPor) {
        this.setCreadoPor(creadoPor);
        return this;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Producto fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getActualizadoPor() {
        return this.actualizadoPor;
    }

    public Producto actualizadoPor(String actualizadoPor) {
        this.setActualizadoPor(actualizadoPor);
        return this;
    }

    public void setActualizadoPor(String actualizadoPor) {
        this.actualizadoPor = actualizadoPor;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public Producto fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Set<ItemCombo> getItemsCombos() {
        return this.itemsCombos;
    }

    public void setItemsCombos(Set<ItemCombo> itemCombos) {
        if (this.itemsCombos != null) {
            this.itemsCombos.forEach(i -> i.setProductoPadre(null));
        }
        if (itemCombos != null) {
            itemCombos.forEach(i -> i.setProductoPadre(this));
        }
        this.itemsCombos = itemCombos;
    }

    public Producto itemsCombos(Set<ItemCombo> itemCombos) {
        this.setItemsCombos(itemCombos);
        return this;
    }

    public Producto addItemsCombo(ItemCombo itemCombo) {
        this.itemsCombos.add(itemCombo);
        itemCombo.setProductoPadre(this);
        return this;
    }

    public Producto removeItemsCombo(ItemCombo itemCombo) {
        this.itemsCombos.remove(itemCombo);
        itemCombo.setProductoPadre(null);
        return this;
    }

    public Set<VarianteProducto> getVariantes() {
        return this.variantes;
    }

    public void setVariantes(Set<VarianteProducto> varianteProductos) {
        if (this.variantes != null) {
            this.variantes.forEach(i -> i.setProducto(null));
        }
        if (varianteProductos != null) {
            varianteProductos.forEach(i -> i.setProducto(this));
        }
        this.variantes = varianteProductos;
    }

    public Producto variantes(Set<VarianteProducto> varianteProductos) {
        this.setVariantes(varianteProductos);
        return this;
    }

    public Producto addVariantes(VarianteProducto varianteProducto) {
        this.variantes.add(varianteProducto);
        varianteProducto.setProducto(this);
        return this;
    }

    public Producto removeVariantes(VarianteProducto varianteProducto) {
        this.variantes.remove(varianteProducto);
        varianteProducto.setProducto(null);
        return this;
    }

    public Categoria getCategoria() {
        return this.categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Producto categoria(Categoria categoria) {
        this.setCategoria(categoria);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Producto)) {
            return false;
        }
        return getId() != null && getId().equals(((Producto) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Producto{" +
            "id=" + getId() +
            ", codigo='" + getCodigo() + "'" +
            ", nombre='" + getNombre() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", precio=" + getPrecio() +
            ", esCombo='" + getEsCombo() + "'" +
            ", estado='" + getEstado() + "'" +
            ", imagenUrl='" + getImagenUrl() + "'" +
            ", tiempoPreparacion=" + getTiempoPreparacion() +
            ", creadoPor='" + getCreadoPor() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", actualizadoPor='" + getActualizadoPor() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            "}";
    }
}
