package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.DetallePedidoTestSamples.*;
import static com.mycompany.myapp.domain.PedidoTestSamples.*;
import static com.mycompany.myapp.domain.ProductoTestSamples.*;
import static com.mycompany.myapp.domain.VarianteProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DetallePedidoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetallePedido.class);
        DetallePedido detallePedido1 = getDetallePedidoSample1();
        DetallePedido detallePedido2 = new DetallePedido();
        assertThat(detallePedido1).isNotEqualTo(detallePedido2);

        detallePedido2.setId(detallePedido1.getId());
        assertThat(detallePedido1).isEqualTo(detallePedido2);

        detallePedido2 = getDetallePedidoSample2();
        assertThat(detallePedido1).isNotEqualTo(detallePedido2);
    }

    @Test
    void productoTest() {
        DetallePedido detallePedido = getDetallePedidoRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        detallePedido.setProducto(productoBack);
        assertThat(detallePedido.getProducto()).isEqualTo(productoBack);

        detallePedido.producto(null);
        assertThat(detallePedido.getProducto()).isNull();
    }

    @Test
    void varianteTest() {
        DetallePedido detallePedido = getDetallePedidoRandomSampleGenerator();
        VarianteProducto varianteProductoBack = getVarianteProductoRandomSampleGenerator();

        detallePedido.setVariante(varianteProductoBack);
        assertThat(detallePedido.getVariante()).isEqualTo(varianteProductoBack);

        detallePedido.variante(null);
        assertThat(detallePedido.getVariante()).isNull();
    }

    @Test
    void pedidoTest() {
        DetallePedido detallePedido = getDetallePedidoRandomSampleGenerator();
        Pedido pedidoBack = getPedidoRandomSampleGenerator();

        detallePedido.setPedido(pedidoBack);
        assertThat(detallePedido.getPedido()).isEqualTo(pedidoBack);

        detallePedido.pedido(null);
        assertThat(detallePedido.getPedido()).isNull();
    }
}
