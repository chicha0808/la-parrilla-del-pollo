package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.DireccionDeliveryTestSamples.*;
import static com.mycompany.myapp.domain.PedidoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DireccionDeliveryTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DireccionDelivery.class);
        DireccionDelivery direccionDelivery1 = getDireccionDeliverySample1();
        DireccionDelivery direccionDelivery2 = new DireccionDelivery();
        assertThat(direccionDelivery1).isNotEqualTo(direccionDelivery2);

        direccionDelivery2.setId(direccionDelivery1.getId());
        assertThat(direccionDelivery1).isEqualTo(direccionDelivery2);

        direccionDelivery2 = getDireccionDeliverySample2();
        assertThat(direccionDelivery1).isNotEqualTo(direccionDelivery2);
    }

    @Test
    void pedidoTest() {
        DireccionDelivery direccionDelivery = getDireccionDeliveryRandomSampleGenerator();
        Pedido pedidoBack = getPedidoRandomSampleGenerator();

        direccionDelivery.setPedido(pedidoBack);
        assertThat(direccionDelivery.getPedido()).isEqualTo(pedidoBack);
        assertThat(pedidoBack.getDireccionDelivery()).isEqualTo(direccionDelivery);

        direccionDelivery.pedido(null);
        assertThat(direccionDelivery.getPedido()).isNull();
        assertThat(pedidoBack.getDireccionDelivery()).isNull();
    }
}
