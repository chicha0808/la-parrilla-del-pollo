package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProductoCriteriaTest {

    @Test
    void newProductoCriteriaHasAllFiltersNullTest() {
        var productoCriteria = new ProductoCriteria();
        assertThat(productoCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void productoCriteriaFluentMethodsCreatesFiltersTest() {
        var productoCriteria = new ProductoCriteria();

        setAllFilters(productoCriteria);

        assertThat(productoCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void productoCriteriaCopyCreatesNullFilterTest() {
        var productoCriteria = new ProductoCriteria();
        var copy = productoCriteria.copy();

        assertThat(productoCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(productoCriteria)
        );
    }

    @Test
    void productoCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var productoCriteria = new ProductoCriteria();
        setAllFilters(productoCriteria);

        var copy = productoCriteria.copy();

        assertThat(productoCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(productoCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var productoCriteria = new ProductoCriteria();

        assertThat(productoCriteria).hasToString("ProductoCriteria{}");
    }

    private static void setAllFilters(ProductoCriteria productoCriteria) {
        productoCriteria.id();
        productoCriteria.codigo();
        productoCriteria.nombre();
        productoCriteria.descripcion();
        productoCriteria.precio();
        productoCriteria.esCombo();
        productoCriteria.estado();
        productoCriteria.imagenUrl();
        productoCriteria.tiempoPreparacion();
        productoCriteria.creadoPor();
        productoCriteria.fechaCreacion();
        productoCriteria.actualizadoPor();
        productoCriteria.fechaActualizacion();
        productoCriteria.itemsComboId();
        productoCriteria.variantesId();
        productoCriteria.categoriaId();
        productoCriteria.distinct();
    }

    private static Condition<ProductoCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCodigo()) &&
                condition.apply(criteria.getNombre()) &&
                condition.apply(criteria.getDescripcion()) &&
                condition.apply(criteria.getPrecio()) &&
                condition.apply(criteria.getEsCombo()) &&
                condition.apply(criteria.getEstado()) &&
                condition.apply(criteria.getImagenUrl()) &&
                condition.apply(criteria.getTiempoPreparacion()) &&
                condition.apply(criteria.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getItemsComboId()) &&
                condition.apply(criteria.getVariantesId()) &&
                condition.apply(criteria.getCategoriaId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProductoCriteria> copyFiltersAre(ProductoCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCodigo(), copy.getCodigo()) &&
                condition.apply(criteria.getNombre(), copy.getNombre()) &&
                condition.apply(criteria.getDescripcion(), copy.getDescripcion()) &&
                condition.apply(criteria.getPrecio(), copy.getPrecio()) &&
                condition.apply(criteria.getEsCombo(), copy.getEsCombo()) &&
                condition.apply(criteria.getEstado(), copy.getEstado()) &&
                condition.apply(criteria.getImagenUrl(), copy.getImagenUrl()) &&
                condition.apply(criteria.getTiempoPreparacion(), copy.getTiempoPreparacion()) &&
                condition.apply(criteria.getCreadoPor(), copy.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor(), copy.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getItemsComboId(), copy.getItemsComboId()) &&
                condition.apply(criteria.getVariantesId(), copy.getVariantesId()) &&
                condition.apply(criteria.getCategoriaId(), copy.getCategoriaId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
