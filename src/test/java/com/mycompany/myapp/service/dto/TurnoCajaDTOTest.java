package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TurnoCajaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TurnoCajaDTO.class);
        TurnoCajaDTO turnoCajaDTO1 = new TurnoCajaDTO();
        turnoCajaDTO1.setId(1L);
        TurnoCajaDTO turnoCajaDTO2 = new TurnoCajaDTO();
        assertThat(turnoCajaDTO1).isNotEqualTo(turnoCajaDTO2);
        turnoCajaDTO2.setId(turnoCajaDTO1.getId());
        assertThat(turnoCajaDTO1).isEqualTo(turnoCajaDTO2);
        turnoCajaDTO2.setId(2L);
        assertThat(turnoCajaDTO1).isNotEqualTo(turnoCajaDTO2);
        turnoCajaDTO1.setId(null);
        assertThat(turnoCajaDTO1).isNotEqualTo(turnoCajaDTO2);
    }
}
