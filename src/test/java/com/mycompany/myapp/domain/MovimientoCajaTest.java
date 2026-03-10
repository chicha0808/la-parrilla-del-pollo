package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MovimientoCajaTestSamples.*;
import static com.mycompany.myapp.domain.TurnoCajaTestSamples.*;
import static com.mycompany.myapp.domain.UsuarioSistemaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MovimientoCajaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MovimientoCaja.class);
        MovimientoCaja movimientoCaja1 = getMovimientoCajaSample1();
        MovimientoCaja movimientoCaja2 = new MovimientoCaja();
        assertThat(movimientoCaja1).isNotEqualTo(movimientoCaja2);

        movimientoCaja2.setId(movimientoCaja1.getId());
        assertThat(movimientoCaja1).isEqualTo(movimientoCaja2);

        movimientoCaja2 = getMovimientoCajaSample2();
        assertThat(movimientoCaja1).isNotEqualTo(movimientoCaja2);
    }

    @Test
    void cajeroTest() {
        MovimientoCaja movimientoCaja = getMovimientoCajaRandomSampleGenerator();
        UsuarioSistema usuarioSistemaBack = getUsuarioSistemaRandomSampleGenerator();

        movimientoCaja.setCajero(usuarioSistemaBack);
        assertThat(movimientoCaja.getCajero()).isEqualTo(usuarioSistemaBack);

        movimientoCaja.cajero(null);
        assertThat(movimientoCaja.getCajero()).isNull();
    }

    @Test
    void turnoCajaTest() {
        MovimientoCaja movimientoCaja = getMovimientoCajaRandomSampleGenerator();
        TurnoCaja turnoCajaBack = getTurnoCajaRandomSampleGenerator();

        movimientoCaja.setTurnoCaja(turnoCajaBack);
        assertThat(movimientoCaja.getTurnoCaja()).isEqualTo(turnoCajaBack);

        movimientoCaja.turnoCaja(null);
        assertThat(movimientoCaja.getTurnoCaja()).isNull();
    }
}
