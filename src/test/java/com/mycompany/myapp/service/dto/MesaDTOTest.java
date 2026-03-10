package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MesaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MesaDTO.class);
        MesaDTO mesaDTO1 = new MesaDTO();
        mesaDTO1.setId(1L);
        MesaDTO mesaDTO2 = new MesaDTO();
        assertThat(mesaDTO1).isNotEqualTo(mesaDTO2);
        mesaDTO2.setId(mesaDTO1.getId());
        assertThat(mesaDTO1).isEqualTo(mesaDTO2);
        mesaDTO2.setId(2L);
        assertThat(mesaDTO1).isNotEqualTo(mesaDTO2);
        mesaDTO1.setId(null);
        assertThat(mesaDTO1).isNotEqualTo(mesaDTO2);
    }
}
