package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DetallePedidoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DetallePedidoDTO.class);
        DetallePedidoDTO detallePedidoDTO1 = new DetallePedidoDTO();
        detallePedidoDTO1.setId(1L);
        DetallePedidoDTO detallePedidoDTO2 = new DetallePedidoDTO();
        assertThat(detallePedidoDTO1).isNotEqualTo(detallePedidoDTO2);
        detallePedidoDTO2.setId(detallePedidoDTO1.getId());
        assertThat(detallePedidoDTO1).isEqualTo(detallePedidoDTO2);
        detallePedidoDTO2.setId(2L);
        assertThat(detallePedidoDTO1).isNotEqualTo(detallePedidoDTO2);
        detallePedidoDTO1.setId(null);
        assertThat(detallePedidoDTO1).isNotEqualTo(detallePedidoDTO2);
    }
}
