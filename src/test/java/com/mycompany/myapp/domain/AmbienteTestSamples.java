package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AmbienteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Ambiente getAmbienteSample1() {
        return new Ambiente().id(1L).nombre("nombre1").descripcion("descripcion1");
    }

    public static Ambiente getAmbienteSample2() {
        return new Ambiente().id(2L).nombre("nombre2").descripcion("descripcion2");
    }

    public static Ambiente getAmbienteRandomSampleGenerator() {
        return new Ambiente()
            .id(longCount.incrementAndGet())
            .nombre(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString());
    }
}
