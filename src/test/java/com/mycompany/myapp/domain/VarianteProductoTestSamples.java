package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class VarianteProductoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static VarianteProducto getVarianteProductoSample1() {
        return new VarianteProducto().id(1L).nombre("nombre1");
    }

    public static VarianteProducto getVarianteProductoSample2() {
        return new VarianteProducto().id(2L).nombre("nombre2");
    }

    public static VarianteProducto getVarianteProductoRandomSampleGenerator() {
        return new VarianteProducto().id(longCount.incrementAndGet()).nombre(UUID.randomUUID().toString());
    }
}
