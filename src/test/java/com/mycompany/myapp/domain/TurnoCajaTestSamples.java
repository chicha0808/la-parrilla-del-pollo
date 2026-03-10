package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TurnoCajaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static TurnoCaja getTurnoCajaSample1() {
        return new TurnoCaja().id(1L).observaciones("observaciones1").creadoPor("creadoPor1").actualizadoPor("actualizadoPor1");
    }

    public static TurnoCaja getTurnoCajaSample2() {
        return new TurnoCaja().id(2L).observaciones("observaciones2").creadoPor("creadoPor2").actualizadoPor("actualizadoPor2");
    }

    public static TurnoCaja getTurnoCajaRandomSampleGenerator() {
        return new TurnoCaja()
            .id(longCount.incrementAndGet())
            .observaciones(UUID.randomUUID().toString())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
