package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MovimientoCajaCriteriaTest {

    @Test
    void newMovimientoCajaCriteriaHasAllFiltersNullTest() {
        var movimientoCajaCriteria = new MovimientoCajaCriteria();
        assertThat(movimientoCajaCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void movimientoCajaCriteriaFluentMethodsCreatesFiltersTest() {
        var movimientoCajaCriteria = new MovimientoCajaCriteria();

        setAllFilters(movimientoCajaCriteria);

        assertThat(movimientoCajaCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void movimientoCajaCriteriaCopyCreatesNullFilterTest() {
        var movimientoCajaCriteria = new MovimientoCajaCriteria();
        var copy = movimientoCajaCriteria.copy();

        assertThat(movimientoCajaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(movimientoCajaCriteria)
        );
    }

    @Test
    void movimientoCajaCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var movimientoCajaCriteria = new MovimientoCajaCriteria();
        setAllFilters(movimientoCajaCriteria);

        var copy = movimientoCajaCriteria.copy();

        assertThat(movimientoCajaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(movimientoCajaCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var movimientoCajaCriteria = new MovimientoCajaCriteria();

        assertThat(movimientoCajaCriteria).hasToString("MovimientoCajaCriteria{}");
    }

    private static void setAllFilters(MovimientoCajaCriteria movimientoCajaCriteria) {
        movimientoCajaCriteria.id();
        movimientoCajaCriteria.tipo();
        movimientoCajaCriteria.monto();
        movimientoCajaCriteria.descripcion();
        movimientoCajaCriteria.fechaHora();
        movimientoCajaCriteria.comprobante();
        movimientoCajaCriteria.creadoPor();
        movimientoCajaCriteria.fechaCreacion();
        movimientoCajaCriteria.actualizadoPor();
        movimientoCajaCriteria.fechaActualizacion();
        movimientoCajaCriteria.cajeroId();
        movimientoCajaCriteria.turnoCajaId();
        movimientoCajaCriteria.distinct();
    }

    private static Condition<MovimientoCajaCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getTipo()) &&
                condition.apply(criteria.getMonto()) &&
                condition.apply(criteria.getDescripcion()) &&
                condition.apply(criteria.getFechaHora()) &&
                condition.apply(criteria.getComprobante()) &&
                condition.apply(criteria.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getCajeroId()) &&
                condition.apply(criteria.getTurnoCajaId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MovimientoCajaCriteria> copyFiltersAre(
        MovimientoCajaCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getTipo(), copy.getTipo()) &&
                condition.apply(criteria.getMonto(), copy.getMonto()) &&
                condition.apply(criteria.getDescripcion(), copy.getDescripcion()) &&
                condition.apply(criteria.getFechaHora(), copy.getFechaHora()) &&
                condition.apply(criteria.getComprobante(), copy.getComprobante()) &&
                condition.apply(criteria.getCreadoPor(), copy.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor(), copy.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getCajeroId(), copy.getCajeroId()) &&
                condition.apply(criteria.getTurnoCajaId(), copy.getTurnoCajaId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
