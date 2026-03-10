package com.mycompany.myapp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PedidoCriteriaTest {

    @Test
    void newPedidoCriteriaHasAllFiltersNullTest() {
        var pedidoCriteria = new PedidoCriteria();
        assertThat(pedidoCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void pedidoCriteriaFluentMethodsCreatesFiltersTest() {
        var pedidoCriteria = new PedidoCriteria();

        setAllFilters(pedidoCriteria);

        assertThat(pedidoCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void pedidoCriteriaCopyCreatesNullFilterTest() {
        var pedidoCriteria = new PedidoCriteria();
        var copy = pedidoCriteria.copy();

        assertThat(pedidoCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(pedidoCriteria)
        );
    }

    @Test
    void pedidoCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var pedidoCriteria = new PedidoCriteria();
        setAllFilters(pedidoCriteria);

        var copy = pedidoCriteria.copy();

        assertThat(pedidoCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(pedidoCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var pedidoCriteria = new PedidoCriteria();

        assertThat(pedidoCriteria).hasToString("PedidoCriteria{}");
    }

    private static void setAllFilters(PedidoCriteria pedidoCriteria) {
        pedidoCriteria.id();
        pedidoCriteria.numeroPedido();
        pedidoCriteria.fechaHora();
        pedidoCriteria.tipoPedido();
        pedidoCriteria.estadoPedido();
        pedidoCriteria.subtotal();
        pedidoCriteria.descuento();
        pedidoCriteria.total();
        pedidoCriteria.observaciones();
        pedidoCriteria.numeroPax();
        pedidoCriteria.horaEntrega();
        pedidoCriteria.creadoPor();
        pedidoCriteria.fechaCreacion();
        pedidoCriteria.actualizadoPor();
        pedidoCriteria.fechaActualizacion();
        pedidoCriteria.direccionDeliveryId();
        pedidoCriteria.detallesId();
        pedidoCriteria.pagosId();
        pedidoCriteria.cajeroId();
        pedidoCriteria.mesaId();
        pedidoCriteria.clienteId();
        pedidoCriteria.turnoCajaId();
        pedidoCriteria.promocionesId();
        pedidoCriteria.comprobanteId();
        pedidoCriteria.distinct();
    }

    private static Condition<PedidoCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getNumeroPedido()) &&
                condition.apply(criteria.getFechaHora()) &&
                condition.apply(criteria.getTipoPedido()) &&
                condition.apply(criteria.getEstadoPedido()) &&
                condition.apply(criteria.getSubtotal()) &&
                condition.apply(criteria.getDescuento()) &&
                condition.apply(criteria.getTotal()) &&
                condition.apply(criteria.getObservaciones()) &&
                condition.apply(criteria.getNumeroPax()) &&
                condition.apply(criteria.getHoraEntrega()) &&
                condition.apply(criteria.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getDireccionDeliveryId()) &&
                condition.apply(criteria.getDetallesId()) &&
                condition.apply(criteria.getPagosId()) &&
                condition.apply(criteria.getCajeroId()) &&
                condition.apply(criteria.getMesaId()) &&
                condition.apply(criteria.getClienteId()) &&
                condition.apply(criteria.getTurnoCajaId()) &&
                condition.apply(criteria.getPromocionesId()) &&
                condition.apply(criteria.getComprobanteId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PedidoCriteria> copyFiltersAre(PedidoCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getNumeroPedido(), copy.getNumeroPedido()) &&
                condition.apply(criteria.getFechaHora(), copy.getFechaHora()) &&
                condition.apply(criteria.getTipoPedido(), copy.getTipoPedido()) &&
                condition.apply(criteria.getEstadoPedido(), copy.getEstadoPedido()) &&
                condition.apply(criteria.getSubtotal(), copy.getSubtotal()) &&
                condition.apply(criteria.getDescuento(), copy.getDescuento()) &&
                condition.apply(criteria.getTotal(), copy.getTotal()) &&
                condition.apply(criteria.getObservaciones(), copy.getObservaciones()) &&
                condition.apply(criteria.getNumeroPax(), copy.getNumeroPax()) &&
                condition.apply(criteria.getHoraEntrega(), copy.getHoraEntrega()) &&
                condition.apply(criteria.getCreadoPor(), copy.getCreadoPor()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getActualizadoPor(), copy.getActualizadoPor()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getDireccionDeliveryId(), copy.getDireccionDeliveryId()) &&
                condition.apply(criteria.getDetallesId(), copy.getDetallesId()) &&
                condition.apply(criteria.getPagosId(), copy.getPagosId()) &&
                condition.apply(criteria.getCajeroId(), copy.getCajeroId()) &&
                condition.apply(criteria.getMesaId(), copy.getMesaId()) &&
                condition.apply(criteria.getClienteId(), copy.getClienteId()) &&
                condition.apply(criteria.getTurnoCajaId(), copy.getTurnoCajaId()) &&
                condition.apply(criteria.getPromocionesId(), copy.getPromocionesId()) &&
                condition.apply(criteria.getComprobanteId(), copy.getComprobanteId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
