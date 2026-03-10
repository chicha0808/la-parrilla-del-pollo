package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.ComprobanteTestSamples.*;
import static com.mycompany.myapp.domain.PedidoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ComprobanteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Comprobante.class);
        Comprobante comprobante1 = getComprobanteSample1();
        Comprobante comprobante2 = new Comprobante();
        assertThat(comprobante1).isNotEqualTo(comprobante2);

        comprobante2.setId(comprobante1.getId());
        assertThat(comprobante1).isEqualTo(comprobante2);

        comprobante2 = getComprobanteSample2();
        assertThat(comprobante1).isNotEqualTo(comprobante2);
    }

    @Test
    void pedidoTest() {
        Comprobante comprobante = getComprobanteRandomSampleGenerator();
        Pedido pedidoBack = getPedidoRandomSampleGenerator();

        comprobante.setPedido(pedidoBack);
        assertThat(comprobante.getPedido()).isEqualTo(pedidoBack);

        comprobante.pedido(null);
        assertThat(comprobante.getPedido()).isNull();
    }
}
