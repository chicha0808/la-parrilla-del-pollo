package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.EmpleadoTestSamples.*;
import static com.mycompany.myapp.domain.UsuarioSistemaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EmpleadoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Empleado.class);
        Empleado empleado1 = getEmpleadoSample1();
        Empleado empleado2 = new Empleado();
        assertThat(empleado1).isNotEqualTo(empleado2);

        empleado2.setId(empleado1.getId());
        assertThat(empleado1).isEqualTo(empleado2);

        empleado2 = getEmpleadoSample2();
        assertThat(empleado1).isNotEqualTo(empleado2);
    }

    @Test
    void usuarioTest() {
        Empleado empleado = getEmpleadoRandomSampleGenerator();
        UsuarioSistema usuarioSistemaBack = getUsuarioSistemaRandomSampleGenerator();

        empleado.setUsuario(usuarioSistemaBack);
        assertThat(empleado.getUsuario()).isEqualTo(usuarioSistemaBack);
        assertThat(usuarioSistemaBack.getEmpleado()).isEqualTo(empleado);

        empleado.usuario(null);
        assertThat(empleado.getUsuario()).isNull();
        assertThat(usuarioSistemaBack.getEmpleado()).isNull();
    }
}
