package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MovimientoCajaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MovimientoCajaDTO.class);
        MovimientoCajaDTO movimientoCajaDTO1 = new MovimientoCajaDTO();
        movimientoCajaDTO1.setId(1L);
        MovimientoCajaDTO movimientoCajaDTO2 = new MovimientoCajaDTO();
        assertThat(movimientoCajaDTO1).isNotEqualTo(movimientoCajaDTO2);
        movimientoCajaDTO2.setId(movimientoCajaDTO1.getId());
        assertThat(movimientoCajaDTO1).isEqualTo(movimientoCajaDTO2);
        movimientoCajaDTO2.setId(2L);
        assertThat(movimientoCajaDTO1).isNotEqualTo(movimientoCajaDTO2);
        movimientoCajaDTO1.setId(null);
        assertThat(movimientoCajaDTO1).isNotEqualTo(movimientoCajaDTO2);
    }
}
