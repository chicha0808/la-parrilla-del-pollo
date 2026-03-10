package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class DireccionDeliveryTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static DireccionDelivery getDireccionDeliverySample1() {
        return new DireccionDelivery()
            .id(1L)
            .direccion("direccion1")
            .referencia("referencia1")
            .distrito("distrito1")
            .telefono("telefono1")
            .nombreReceptor("nombreReceptor1");
    }

    public static DireccionDelivery getDireccionDeliverySample2() {
        return new DireccionDelivery()
            .id(2L)
            .direccion("direccion2")
            .referencia("referencia2")
            .distrito("distrito2")
            .telefono("telefono2")
            .nombreReceptor("nombreReceptor2");
    }

    public static DireccionDelivery getDireccionDeliveryRandomSampleGenerator() {
        return new DireccionDelivery()
            .id(longCount.incrementAndGet())
            .direccion(UUID.randomUUID().toString())
            .referencia(UUID.randomUUID().toString())
            .distrito(UUID.randomUUID().toString())
            .telefono(UUID.randomUUID().toString())
            .nombreReceptor(UUID.randomUUID().toString());
    }
}
