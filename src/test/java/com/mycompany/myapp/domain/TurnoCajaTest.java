package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.MovimientoCajaTestSamples.*;
import static com.mycompany.myapp.domain.TurnoCajaTestSamples.*;
import static com.mycompany.myapp.domain.UsuarioSistemaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class TurnoCajaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TurnoCaja.class);
        TurnoCaja turnoCaja1 = getTurnoCajaSample1();
        TurnoCaja turnoCaja2 = new TurnoCaja();
        assertThat(turnoCaja1).isNotEqualTo(turnoCaja2);

        turnoCaja2.setId(turnoCaja1.getId());
        assertThat(turnoCaja1).isEqualTo(turnoCaja2);

        turnoCaja2 = getTurnoCajaSample2();
        assertThat(turnoCaja1).isNotEqualTo(turnoCaja2);
    }

    @Test
    void movimientosTest() {
        TurnoCaja turnoCaja = getTurnoCajaRandomSampleGenerator();
        MovimientoCaja movimientoCajaBack = getMovimientoCajaRandomSampleGenerator();

        turnoCaja.addMovimientos(movimientoCajaBack);
        assertThat(turnoCaja.getMovimientos()).containsOnly(movimientoCajaBack);
        assertThat(movimientoCajaBack.getTurnoCaja()).isEqualTo(turnoCaja);

        turnoCaja.removeMovimientos(movimientoCajaBack);
        assertThat(turnoCaja.getMovimientos()).doesNotContain(movimientoCajaBack);
        assertThat(movimientoCajaBack.getTurnoCaja()).isNull();

        turnoCaja.movimientos(new HashSet<>(Set.of(movimientoCajaBack)));
        assertThat(turnoCaja.getMovimientos()).containsOnly(movimientoCajaBack);
        assertThat(movimientoCajaBack.getTurnoCaja()).isEqualTo(turnoCaja);

        turnoCaja.setMovimientos(new HashSet<>());
        assertThat(turnoCaja.getMovimientos()).doesNotContain(movimientoCajaBack);
        assertThat(movimientoCajaBack.getTurnoCaja()).isNull();
    }

    @Test
    void cajeroTest() {
        TurnoCaja turnoCaja = getTurnoCajaRandomSampleGenerator();
        UsuarioSistema usuarioSistemaBack = getUsuarioSistemaRandomSampleGenerator();

        turnoCaja.setCajero(usuarioSistemaBack);
        assertThat(turnoCaja.getCajero()).isEqualTo(usuarioSistemaBack);

        turnoCaja.cajero(null);
        assertThat(turnoCaja.getCajero()).isNull();
    }
}
