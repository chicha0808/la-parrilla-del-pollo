package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UsuarioSistemaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(UsuarioSistemaDTO.class);
        UsuarioSistemaDTO usuarioSistemaDTO1 = new UsuarioSistemaDTO();
        usuarioSistemaDTO1.setId(1L);
        UsuarioSistemaDTO usuarioSistemaDTO2 = new UsuarioSistemaDTO();
        assertThat(usuarioSistemaDTO1).isNotEqualTo(usuarioSistemaDTO2);
        usuarioSistemaDTO2.setId(usuarioSistemaDTO1.getId());
        assertThat(usuarioSistemaDTO1).isEqualTo(usuarioSistemaDTO2);
        usuarioSistemaDTO2.setId(2L);
        assertThat(usuarioSistemaDTO1).isNotEqualTo(usuarioSistemaDTO2);
        usuarioSistemaDTO1.setId(null);
        assertThat(usuarioSistemaDTO1).isNotEqualTo(usuarioSistemaDTO2);
    }
}
