package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.EmpleadoTestSamples.*;
import static com.mycompany.myapp.domain.UsuarioSistemaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class UsuarioSistemaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(UsuarioSistema.class);
        UsuarioSistema usuarioSistema1 = getUsuarioSistemaSample1();
        UsuarioSistema usuarioSistema2 = new UsuarioSistema();
        assertThat(usuarioSistema1).isNotEqualTo(usuarioSistema2);

        usuarioSistema2.setId(usuarioSistema1.getId());
        assertThat(usuarioSistema1).isEqualTo(usuarioSistema2);

        usuarioSistema2 = getUsuarioSistemaSample2();
        assertThat(usuarioSistema1).isNotEqualTo(usuarioSistema2);
    }

    @Test
    void empleadoTest() {
        UsuarioSistema usuarioSistema = getUsuarioSistemaRandomSampleGenerator();
        Empleado empleadoBack = getEmpleadoRandomSampleGenerator();

        usuarioSistema.setEmpleado(empleadoBack);
        assertThat(usuarioSistema.getEmpleado()).isEqualTo(empleadoBack);

        usuarioSistema.empleado(null);
        assertThat(usuarioSistema.getEmpleado()).isNull();
    }
}
