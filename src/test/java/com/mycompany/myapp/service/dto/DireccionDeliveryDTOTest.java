package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DireccionDeliveryDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(DireccionDeliveryDTO.class);
        DireccionDeliveryDTO direccionDeliveryDTO1 = new DireccionDeliveryDTO();
        direccionDeliveryDTO1.setId(1L);
        DireccionDeliveryDTO direccionDeliveryDTO2 = new DireccionDeliveryDTO();
        assertThat(direccionDeliveryDTO1).isNotEqualTo(direccionDeliveryDTO2);
        direccionDeliveryDTO2.setId(direccionDeliveryDTO1.getId());
        assertThat(direccionDeliveryDTO1).isEqualTo(direccionDeliveryDTO2);
        direccionDeliveryDTO2.setId(2L);
        assertThat(direccionDeliveryDTO1).isNotEqualTo(direccionDeliveryDTO2);
        direccionDeliveryDTO1.setId(null);
        assertThat(direccionDeliveryDTO1).isNotEqualTo(direccionDeliveryDTO2);
    }
}
