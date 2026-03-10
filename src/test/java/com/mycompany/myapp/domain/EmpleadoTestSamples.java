package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class EmpleadoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Empleado getEmpleadoSample1() {
        return new Empleado()
            .id(1L)
            .nombres("nombres1")
            .apellidos("apellidos1")
            .dni("dni1")
            .telefono("telefono1")
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Empleado getEmpleadoSample2() {
        return new Empleado()
            .id(2L)
            .nombres("nombres2")
            .apellidos("apellidos2")
            .dni("dni2")
            .telefono("telefono2")
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Empleado getEmpleadoRandomSampleGenerator() {
        return new Empleado()
            .id(longCount.incrementAndGet())
            .nombres(UUID.randomUUID().toString())
            .apellidos(UUID.randomUUID().toString())
            .dni(UUID.randomUUID().toString())
            .telefono(UUID.randomUUID().toString())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
