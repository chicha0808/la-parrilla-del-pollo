package com.mycompany.myapp.domain;

import static com.mycompany.myapp.domain.CategoriaTestSamples.*;
import static com.mycompany.myapp.domain.ItemComboTestSamples.*;
import static com.mycompany.myapp.domain.ProductoTestSamples.*;
import static com.mycompany.myapp.domain.VarianteProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ProductoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Producto.class);
        Producto producto1 = getProductoSample1();
        Producto producto2 = new Producto();
        assertThat(producto1).isNotEqualTo(producto2);

        producto2.setId(producto1.getId());
        assertThat(producto1).isEqualTo(producto2);

        producto2 = getProductoSample2();
        assertThat(producto1).isNotEqualTo(producto2);
    }

    @Test
    void itemsComboTest() {
        Producto producto = getProductoRandomSampleGenerator();
        ItemCombo itemComboBack = getItemComboRandomSampleGenerator();

        producto.addItemsCombo(itemComboBack);
        assertThat(producto.getItemsCombos()).containsOnly(itemComboBack);
        assertThat(itemComboBack.getProductoPadre()).isEqualTo(producto);

        producto.removeItemsCombo(itemComboBack);
        assertThat(producto.getItemsCombos()).doesNotContain(itemComboBack);
        assertThat(itemComboBack.getProductoPadre()).isNull();

        producto.itemsCombos(new HashSet<>(Set.of(itemComboBack)));
        assertThat(producto.getItemsCombos()).containsOnly(itemComboBack);
        assertThat(itemComboBack.getProductoPadre()).isEqualTo(producto);

        producto.setItemsCombos(new HashSet<>());
        assertThat(producto.getItemsCombos()).doesNotContain(itemComboBack);
        assertThat(itemComboBack.getProductoPadre()).isNull();
    }

    @Test
    void variantesTest() {
        Producto producto = getProductoRandomSampleGenerator();
        VarianteProducto varianteProductoBack = getVarianteProductoRandomSampleGenerator();

        producto.addVariantes(varianteProductoBack);
        assertThat(producto.getVariantes()).containsOnly(varianteProductoBack);
        assertThat(varianteProductoBack.getProducto()).isEqualTo(producto);

        producto.removeVariantes(varianteProductoBack);
        assertThat(producto.getVariantes()).doesNotContain(varianteProductoBack);
        assertThat(varianteProductoBack.getProducto()).isNull();

        producto.variantes(new HashSet<>(Set.of(varianteProductoBack)));
        assertThat(producto.getVariantes()).containsOnly(varianteProductoBack);
        assertThat(varianteProductoBack.getProducto()).isEqualTo(producto);

        producto.setVariantes(new HashSet<>());
        assertThat(producto.getVariantes()).doesNotContain(varianteProductoBack);
        assertThat(varianteProductoBack.getProducto()).isNull();
    }

    @Test
    void categoriaTest() {
        Producto producto = getProductoRandomSampleGenerator();
        Categoria categoriaBack = getCategoriaRandomSampleGenerator();

        producto.setCategoria(categoriaBack);
        assertThat(producto.getCategoria()).isEqualTo(categoriaBack);

        producto.categoria(null);
        assertThat(producto.getCategoria()).isNull();
    }
}
