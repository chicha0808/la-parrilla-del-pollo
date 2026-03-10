package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MovimientoCajaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static MovimientoCaja getMovimientoCajaSample1() {
        return new MovimientoCaja()
            .id(1L)
            .descripcion("descripcion1")
            .comprobante("comprobante1")
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static MovimientoCaja getMovimientoCajaSample2() {
        return new MovimientoCaja()
            .id(2L)
            .descripcion("descripcion2")
            .comprobante("comprobante2")
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static MovimientoCaja getMovimientoCajaRandomSampleGenerator() {
        return new MovimientoCaja()
            .id(longCount.incrementAndGet())
            .descripcion(UUID.randomUUID().toString())
            .comprobante(UUID.randomUUID().toString())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
