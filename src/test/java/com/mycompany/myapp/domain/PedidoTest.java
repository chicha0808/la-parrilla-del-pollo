package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.ClienteTestSamples.*;
import static com.mycompany.myapp.domain.ComprobanteTestSamples.*;
import static com.mycompany.myapp.domain.DetallePedidoTestSamples.*;
import static com.mycompany.myapp.domain.DireccionDeliveryTestSamples.*;
import static com.mycompany.myapp.domain.MesaTestSamples.*;
import static com.mycompany.myapp.domain.PagoTestSamples.*;
import static com.mycompany.myapp.domain.PedidoTestSamples.*;
import static com.mycompany.myapp.domain.PromocionTestSamples.*;
import static com.mycompany.myapp.domain.TurnoCajaTestSamples.*;
import static com.mycompany.myapp.domain.UsuarioSistemaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class PedidoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Pedido.class);
        Pedido pedido1 = getPedidoSample1();
        Pedido pedido2 = new Pedido();
        assertThat(pedido1).isNotEqualTo(pedido2);

        pedido2.setId(pedido1.getId());
        assertThat(pedido1).isEqualTo(pedido2);

        pedido2 = getPedidoSample2();
        assertThat(pedido1).isNotEqualTo(pedido2);
    }

    @Test
    void direccionDeliveryTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        DireccionDelivery direccionDeliveryBack = getDireccionDeliveryRandomSampleGenerator();

        pedido.setDireccionDelivery(direccionDeliveryBack);
        assertThat(pedido.getDireccionDelivery()).isEqualTo(direccionDeliveryBack);

        pedido.direccionDelivery(null);
        assertThat(pedido.getDireccionDelivery()).isNull();
    }

    @Test
    void detallesTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        DetallePedido detallePedidoBack = getDetallePedidoRandomSampleGenerator();

        pedido.addDetalles(detallePedidoBack);
        assertThat(pedido.getDetalles()).containsOnly(detallePedidoBack);
        assertThat(detallePedidoBack.getPedido()).isEqualTo(pedido);

        pedido.removeDetalles(detallePedidoBack);
        assertThat(pedido.getDetalles()).doesNotContain(detallePedidoBack);
        assertThat(detallePedidoBack.getPedido()).isNull();

        pedido.detalles(new HashSet<>(Set.of(detallePedidoBack)));
        assertThat(pedido.getDetalles()).containsOnly(detallePedidoBack);
        assertThat(detallePedidoBack.getPedido()).isEqualTo(pedido);

        pedido.setDetalles(new HashSet<>());
        assertThat(pedido.getDetalles()).doesNotContain(detallePedidoBack);
        assertThat(detallePedidoBack.getPedido()).isNull();
    }

    @Test
    void pagosTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Pago pagoBack = getPagoRandomSampleGenerator();

        pedido.addPagos(pagoBack);
        assertThat(pedido.getPagos()).containsOnly(pagoBack);
        assertThat(pagoBack.getPedido()).isEqualTo(pedido);

        pedido.removePagos(pagoBack);
        assertThat(pedido.getPagos()).doesNotContain(pagoBack);
        assertThat(pagoBack.getPedido()).isNull();

        pedido.pagos(new HashSet<>(Set.of(pagoBack)));
        assertThat(pedido.getPagos()).containsOnly(pagoBack);
        assertThat(pagoBack.getPedido()).isEqualTo(pedido);

        pedido.setPagos(new HashSet<>());
        assertThat(pedido.getPagos()).doesNotContain(pagoBack);
        assertThat(pagoBack.getPedido()).isNull();
    }

    @Test
    void cajeroTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        UsuarioSistema usuarioSistemaBack = getUsuarioSistemaRandomSampleGenerator();

        pedido.setCajero(usuarioSistemaBack);
        assertThat(pedido.getCajero()).isEqualTo(usuarioSistemaBack);

        pedido.cajero(null);
        assertThat(pedido.getCajero()).isNull();
    }

    @Test
    void mesaTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Mesa mesaBack = getMesaRandomSampleGenerator();

        pedido.setMesa(mesaBack);
        assertThat(pedido.getMesa()).isEqualTo(mesaBack);

        pedido.mesa(null);
        assertThat(pedido.getMesa()).isNull();
    }

    @Test
    void clienteTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        pedido.setCliente(clienteBack);
        assertThat(pedido.getCliente()).isEqualTo(clienteBack);

        pedido.cliente(null);
        assertThat(pedido.getCliente()).isNull();
    }

    @Test
    void turnoCajaTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        TurnoCaja turnoCajaBack = getTurnoCajaRandomSampleGenerator();

        pedido.setTurnoCaja(turnoCajaBack);
        assertThat(pedido.getTurnoCaja()).isEqualTo(turnoCajaBack);

        pedido.turnoCaja(null);
        assertThat(pedido.getTurnoCaja()).isNull();
    }

    @Test
    void promocionesTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Promocion promocionBack = getPromocionRandomSampleGenerator();

        pedido.addPromociones(promocionBack);
        assertThat(pedido.getPromociones()).containsOnly(promocionBack);

        pedido.removePromociones(promocionBack);
        assertThat(pedido.getPromociones()).doesNotContain(promocionBack);

        pedido.promociones(new HashSet<>(Set.of(promocionBack)));
        assertThat(pedido.getPromociones()).containsOnly(promocionBack);

        pedido.setPromociones(new HashSet<>());
        assertThat(pedido.getPromociones()).doesNotContain(promocionBack);
    }

    @Test
    void comprobanteTest() {
        Pedido pedido = getPedidoRandomSampleGenerator();
        Comprobante comprobanteBack = getComprobanteRandomSampleGenerator();

        pedido.setComprobante(comprobanteBack);
        assertThat(pedido.getComprobante()).isEqualTo(comprobanteBack);
        assertThat(comprobanteBack.getPedido()).isEqualTo(pedido);

        pedido.comprobante(null);
        assertThat(pedido.getComprobante()).isNull();
        assertThat(comprobanteBack.getPedido()).isNull();
    }
}
