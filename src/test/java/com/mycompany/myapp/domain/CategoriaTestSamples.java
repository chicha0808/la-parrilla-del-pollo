package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class CategoriaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Categoria getCategoriaSample1() {
        return new Categoria()
            .id(1L)
            .nombre("nombre1")
            .descripcion("descripcion1")
            .icono("icono1")
            .orden(1)
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Categoria getCategoriaSample2() {
        return new Categoria()
            .id(2L)
            .nombre("nombre2")
            .descripcion("descripcion2")
            .icono("icono2")
            .orden(2)
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Categoria getCategoriaRandomSampleGenerator() {
        return new Categoria()
            .id(longCount.incrementAndGet())
            .nombre(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString())
            .icono(UUID.randomUUID().toString())
            .orden(intCount.incrementAndGet())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
