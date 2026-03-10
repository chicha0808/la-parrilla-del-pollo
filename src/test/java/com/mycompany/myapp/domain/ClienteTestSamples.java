package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ClienteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Cliente getClienteSample1() {
        return new Cliente()
            .id(1L)
            .nombres("nombres1")
            .apellidos("apellidos1")
            .dni("dni1")
            .ruc("ruc1")
            .telefono("telefono1")
            .correo("correo1")
            .direccion("direccion1")
            .puntosFidelidad(1)
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Cliente getClienteSample2() {
        return new Cliente()
            .id(2L)
            .nombres("nombres2")
            .apellidos("apellidos2")
            .dni("dni2")
            .ruc("ruc2")
            .telefono("telefono2")
            .correo("correo2")
            .direccion("direccion2")
            .puntosFidelidad(2)
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Cliente getClienteRandomSampleGenerator() {
        return new Cliente()
            .id(longCount.incrementAndGet())
            .nombres(UUID.randomUUID().toString())
            .apellidos(UUID.randomUUID().toString())
            .dni(UUID.randomUUID().toString())
            .ruc(UUID.randomUUID().toString())
            .telefono(UUID.randomUUID().toString())
            .correo(UUID.randomUUID().toString())
            .direccion(UUID.randomUUID().toString())
            .puntosFidelidad(intCount.incrementAndGet())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
