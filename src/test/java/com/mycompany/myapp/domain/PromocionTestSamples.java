package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PromocionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Promocion getPromocionSample1() {
        return new Promocion()
            .id(1L)
            .codigo("codigo1")
            .nombre("nombre1")
            .descripcion("descripcion1")
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Promocion getPromocionSample2() {
        return new Promocion()
            .id(2L)
            .codigo("codigo2")
            .nombre("nombre2")
            .descripcion("descripcion2")
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Promocion getPromocionRandomSampleGenerator() {
        return new Promocion()
            .id(longCount.incrementAndGet())
            .codigo(UUID.randomUUID().toString())
            .nombre(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
