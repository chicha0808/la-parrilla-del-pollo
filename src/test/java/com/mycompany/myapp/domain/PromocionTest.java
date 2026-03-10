package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.PedidoTestSamples.*;
import static com.mycompany.myapp.domain.PromocionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class PromocionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Promocion.class);
        Promocion promocion1 = getPromocionSample1();
        Promocion promocion2 = new Promocion();
        assertThat(promocion1).isNotEqualTo(promocion2);

        promocion2.setId(promocion1.getId());
        assertThat(promocion1).isEqualTo(promocion2);

        promocion2 = getPromocionSample2();
        assertThat(promocion1).isNotEqualTo(promocion2);
    }

    @Test
    void pedidosTest() {
        Promocion promocion = getPromocionRandomSampleGenerator();
        Pedido pedidoBack = getPedidoRandomSampleGenerator();

        promocion.addPedidos(pedidoBack);
        assertThat(promocion.getPedidos()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getPromociones()).containsOnly(promocion);

        promocion.removePedidos(pedidoBack);
        assertThat(promocion.getPedidos()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getPromociones()).doesNotContain(promocion);

        promocion.pedidos(new HashSet<>(Set.of(pedidoBack)));
        assertThat(promocion.getPedidos()).containsOnly(pedidoBack);
        assertThat(pedidoBack.getPromociones()).containsOnly(promocion);

        promocion.setPedidos(new HashSet<>());
        assertThat(promocion.getPedidos()).doesNotContain(pedidoBack);
        assertThat(pedidoBack.getPromociones()).doesNotContain(promocion);
    }
}
