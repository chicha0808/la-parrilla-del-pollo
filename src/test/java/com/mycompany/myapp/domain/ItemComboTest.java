package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.ItemComboTestSamples.*;
import static com.mycompany.myapp.domain.ProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ItemComboTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ItemCombo.class);
        ItemCombo itemCombo1 = getItemComboSample1();
        ItemCombo itemCombo2 = new ItemCombo();
        assertThat(itemCombo1).isNotEqualTo(itemCombo2);

        itemCombo2.setId(itemCombo1.getId());
        assertThat(itemCombo1).isEqualTo(itemCombo2);

        itemCombo2 = getItemComboSample2();
        assertThat(itemCombo1).isNotEqualTo(itemCombo2);
    }

    @Test
    void productoHijoTest() {
        ItemCombo itemCombo = getItemComboRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        itemCombo.setProductoHijo(productoBack);
        assertThat(itemCombo.getProductoHijo()).isEqualTo(productoBack);

        itemCombo.productoHijo(null);
        assertThat(itemCombo.getProductoHijo()).isNull();
    }

    @Test
    void productoPadreTest() {
        ItemCombo itemCombo = getItemComboRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        itemCombo.setProductoPadre(productoBack);
        assertThat(itemCombo.getProductoPadre()).isEqualTo(productoBack);

        itemCombo.productoPadre(null);
        assertThat(itemCombo.getProductoPadre()).isNull();
    }
}
