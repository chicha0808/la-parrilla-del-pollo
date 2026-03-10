package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class InsumoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Insumo getInsumoSample1() {
        return new Insumo()
            .id(1L)
            .nombre("nombre1")
            .unidadMedida("unidadMedida1")
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Insumo getInsumoSample2() {
        return new Insumo()
            .id(2L)
            .nombre("nombre2")
            .unidadMedida("unidadMedida2")
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Insumo getInsumoRandomSampleGenerator() {
        return new Insumo()
            .id(longCount.incrementAndGet())
            .nombre(UUID.randomUUID().toString())
            .unidadMedida(UUID.randomUUID().toString())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
