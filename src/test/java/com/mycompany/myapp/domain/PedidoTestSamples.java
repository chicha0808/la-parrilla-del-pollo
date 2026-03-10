package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PedidoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Pedido getPedidoSample1() {
        return new Pedido()
            .id(1L)
            .numeroPedido("numeroPedido1")
            .observaciones("observaciones1")
            .numeroPax(1)
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Pedido getPedidoSample2() {
        return new Pedido()
            .id(2L)
            .numeroPedido("numeroPedido2")
            .observaciones("observaciones2")
            .numeroPax(2)
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Pedido getPedidoRandomSampleGenerator() {
        return new Pedido()
            .id(longCount.incrementAndGet())
            .numeroPedido(UUID.randomUUID().toString())
            .observaciones(UUID.randomUUID().toString())
            .numeroPax(intCount.incrementAndGet())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
