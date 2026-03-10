package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TurnoCajaCriteriaTest {

    @Test
    void newTurnoCajaCriteriaHasAllFiltersNullTest() {
        var turnoCajaCriteria = new TurnoCajaCriteria();
        assertThat(turnoCajaCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void turnoCajaCriteriaFluentMethodsCreatesFiltersTest() {
        var turnoCajaCriteria = new TurnoCajaCriteria();

        setAllFilters(turnoCajaCriteria);

        assertThat(turnoCajaCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void turnoCajaCriteriaCopyCreatesNullFilterTest() {
        var turnoCajaCriteria = new TurnoCajaCriteria();
        var copy = turnoCajaCriteria.copy();

        assertThat(turnoCajaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(turnoCajaCriteria)
        );
    }

    @Test
    void turnoCajaCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var turnoCajaCriteria = new TurnoCajaCriteria();
        setAllFilters(turnoCajaCriteria);

        var copy = turnoCajaCriteria.copy();

        assertThat(turnoCajaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(turnoCajaCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var turnoCajaCriteria = new TurnoCajaCriteria();

        assertThat(turnoCajaCriteria).hasToString("TurnoCajaCriteria{}");
    }

    private static void setAllFilters(TurnoCajaCriteria turnoCajaCriteria) {
        turnoCajaCriteria.id();
        turnoCajaCriteria.fechaApertura();
        turnoCajaCriteria.montoApertura();
        turnoCajaCriteria.fechaCierre();
        turnoCajaCriteria.montoEfectivoReal();
        turnoCajaCriteria.montoEsperado();
        turnoCajaCriteria.diferencia();
        turnoCajaCriteria.observaciones();
        turnoCajaCriteria.estado();
        turnoCajaCriteria.creadoPor();
        turnoCajaCriteria.fechaCreacion();
        turnoCajaCriteria.actualizadoPor();
        turnoCajaCriteria.fechaActualizacion();
        turnoCajaCriteria.movimientosId();
        turnoCajaCriteria.cajeroId();
        turnoCajaCriteria.distinct();
    }

    private static Condition<TurnoCajaCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getFechaApertura()) &&
                condition.apply(criteria.getMontoApertura()) &&
                condition.apply(criteria.getFechaCierre()) &&
                condition.apply(criteria.getMontoEfectivoReal()) &&
                condition.apply(criteria.getMontoEsperado()) &&
                condition.apply(criteria.getDiferencia()) &&
                condition.apply(criteria.getObservaciones()) &&
                condition.apply(criteria.getEstado()) &&
                condition.apply(criteria.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getMovimientosId()) &&
                condition.apply(criteria.getCajeroId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TurnoCajaCriteria> copyFiltersAre(TurnoCajaCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getFechaApertura(), copy.getFechaApertura()) &&
                condition.apply(criteria.getMontoApertura(), copy.getMontoApertura()) &&
                condition.apply(criteria.getFechaCierre(), copy.getFechaCierre()) &&
                condition.apply(criteria.getMontoEfectivoReal(), copy.getMontoEfectivoReal()) &&
                condition.apply(criteria.getMontoEsperado(), copy.getMontoEsperado()) &&
                condition.apply(criteria.getDiferencia(), copy.getDiferencia()) &&
                condition.apply(criteria.getObservaciones(), copy.getObservaciones()) &&
                condition.apply(criteria.getEstado(), copy.getEstado()) &&
                condition.apply(criteria.getCreadoPor(), copy.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor(), copy.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getMovimientosId(), copy.getMovimientosId()) &&
                condition.apply(criteria.getCajeroId(), copy.getCajeroId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
