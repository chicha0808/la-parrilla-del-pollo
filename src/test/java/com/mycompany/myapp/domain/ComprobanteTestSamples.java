package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ComprobanteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Comprobante getComprobanteSample1() {
        return new Comprobante()
            .id(1L)
            .serie("serie1")
            .correlativo(1)
            .rucEmisor("rucEmisor1")
            .razonSocialEmisor("razonSocialEmisor1")
            .hashSunat("hashSunat1")
            .xmlSunat("xmlSunat1")
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static Comprobante getComprobanteSample2() {
        return new Comprobante()
            .id(2L)
            .serie("serie2")
            .correlativo(2)
            .rucEmisor("rucEmisor2")
            .razonSocialEmisor("razonSocialEmisor2")
            .hashSunat("hashSunat2")
            .xmlSunat("xmlSunat2")
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static Comprobante getComprobanteRandomSampleGenerator() {
        return new Comprobante()
            .id(longCount.incrementAndGet())
            .serie(UUID.randomUUID().toString())
            .correlativo(intCount.incrementAndGet())
            .rucEmisor(UUID.randomUUID().toString())
            .razonSocialEmisor(UUID.randomUUID().toString())
            .hashSunat(UUID.randomUUID().toString())
            .xmlSunat(UUID.randomUUID().toString())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
