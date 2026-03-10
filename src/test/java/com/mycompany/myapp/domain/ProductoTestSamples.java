package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProductoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Producto getProductoSample1() {
        return new Producto()
            .id(1L)
            .codigo("codigo1")
            .nombre("nombre1")
            .descripcion("descripcion1")
            .imagenUrl("imagenUrl1")
            .tiempoPreparacion(1)
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Producto getProductoSample2() {
        return new Producto()
            .id(2L)
            .codigo("codigo2")
            .nombre("nombre2")
            .descripcion("descripcion2")
            .imagenUrl("imagenUrl2")
            .tiempoPreparacion(2)
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Producto getProductoRandomSampleGenerator() {
        return new Producto()
            .id(longCount.incrementAndGet())
            .codigo(UUID.randomUUID().toString())
            .nombre(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString())
            .imagenUrl(UUID.randomUUID().toString())
            .tiempoPreparacion(intCount.incrementAndGet())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
