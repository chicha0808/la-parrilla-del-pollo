package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class DetallePedidoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static DetallePedido getDetallePedidoSample1() {
        return new DetallePedido().id(1L).cantidad(1).nota("nota1");
    }

    public static DetallePedido getDetallePedidoSample2() {
        return new DetallePedido().id(2L).cantidad(2).nota("nota2");
    }

    public static DetallePedido getDetallePedidoRandomSampleGenerator() {
        return new DetallePedido().id(longCount.incrementAndGet()).cantidad(intCount.incrementAndGet()).nota(UUID.randomUUID().toString());
    }
}
