package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.AmbienteTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AmbienteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Ambiente.class);
        Ambiente ambiente1 = getAmbienteSample1();
        Ambiente ambiente2 = new Ambiente();
        assertThat(ambiente1).isNotEqualTo(ambiente2);

        ambiente2.setId(ambiente1.getId());
        assertThat(ambiente1).isEqualTo(ambiente2);

        ambiente2 = getAmbienteSample2();
        assertThat(ambiente1).isNotEqualTo(ambiente2);
    }
}
