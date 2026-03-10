package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ComprobanteCriteriaTest {

    @Test
    void newComprobanteCriteriaHasAllFiltersNullTest() {
        var comprobanteCriteria = new ComprobanteCriteria();
        assertThat(comprobanteCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void comprobanteCriteriaFluentMethodsCreatesFiltersTest() {
        var comprobanteCriteria = new ComprobanteCriteria();

        setAllFilters(comprobanteCriteria);

        assertThat(comprobanteCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void comprobanteCriteriaCopyCreatesNullFilterTest() {
        var comprobanteCriteria = new ComprobanteCriteria();
        var copy = comprobanteCriteria.copy();

        assertThat(comprobanteCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(comprobanteCriteria)
        );
    }

    @Test
    void comprobanteCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var comprobanteCriteria = new ComprobanteCriteria();
        setAllFilters(comprobanteCriteria);

        var copy = comprobanteCriteria.copy();

        assertThat(comprobanteCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(comprobanteCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var comprobanteCriteria = new ComprobanteCriteria();

        assertThat(comprobanteCriteria).hasToString("ComprobanteCriteria{}");
    }

    private static void setAllFilters(ComprobanteCriteria comprobanteCriteria) {
        comprobanteCriteria.id();
        comprobanteCriteria.serie();
        comprobanteCriteria.correlativo();
        comprobanteCriteria.tipo();
        comprobanteCriteria.rucEmisor();
        comprobanteCriteria.razonSocialEmisor();
        comprobanteCriteria.subtotal();
        comprobanteCriteria.igv();
        comprobanteCriteria.total();
        comprobanteCriteria.hashSunat();
        comprobanteCriteria.xmlSunat();
        comprobanteCriteria.estadoSunat();
        comprobanteCriteria.emitidoEn();
        comprobanteCriteria.creadoPor();
        comprobanteCriteria.fechaCreacion();
        comprobanteCriteria.actualizadoPor();
        comprobanteCriteria.fechaActualizacion();
        comprobanteCriteria.pedidoId();
        comprobanteCriteria.distinct();
    }

    private static Condition<ComprobanteCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getSerie()) &&
                condition.apply(criteria.getCorrelativo()) &&
                condition.apply(criteria.getTipo()) &&
                condition.apply(criteria.getRucEmisor()) &&
                condition.apply(criteria.getRazonSocialEmisor()) &&
                condition.apply(criteria.getSubtotal()) &&
                condition.apply(criteria.getIgv()) &&
                condition.apply(criteria.getTotal()) &&
                condition.apply(criteria.getHashSunat()) &&
                condition.apply(criteria.getXmlSunat()) &&
                condition.apply(criteria.getEstadoSunat()) &&
                condition.apply(criteria.getEmitidoEn()) &&
                condition.apply(criteria.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getPedidoId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ComprobanteCriteria> copyFiltersAre(ComprobanteCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getSerie(), copy.getSerie()) &&
                condition.apply(criteria.getCorrelativo(), copy.getCorrelativo()) &&
                condition.apply(criteria.getTipo(), copy.getTipo()) &&
                condition.apply(criteria.getRucEmisor(), copy.getRucEmisor()) &&
                condition.apply(criteria.getRazonSocialEmisor(), copy.getRazonSocialEmisor()) &&
                condition.apply(criteria.getSubtotal(), copy.getSubtotal()) &&
                condition.apply(criteria.getIgv(), copy.getIgv()) &&
                condition.apply(criteria.getTotal(), copy.getTotal()) &&
                condition.apply(criteria.getHashSunat(), copy.getHashSunat()) &&
                condition.apply(criteria.getXmlSunat(), copy.getXmlSunat()) &&
                condition.apply(criteria.getEstadoSunat(), copy.getEstadoSunat()) &&
                condition.apply(criteria.getEmitidoEn(), copy.getEmitidoEn()) &&
                condition.apply(criteria.getCreadoPor(), copy.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor(), copy.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getPedidoId(), copy.getPedidoId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
