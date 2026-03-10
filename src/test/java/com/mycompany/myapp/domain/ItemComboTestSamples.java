package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ItemComboTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static ItemCombo getItemComboSample1() {
        return new ItemCombo().id(1L).cantidad(1).descripcionOpcional("descripcionOpcional1");
    }

    public static ItemCombo getItemComboSample2() {
        return new ItemCombo().id(2L).cantidad(2).descripcionOpcional("descripcionOpcional2");
    }

    public static ItemCombo getItemComboRandomSampleGenerator() {
        return new ItemCombo()
            .id(longCount.incrementAndGet())
            .cantidad(intCount.incrementAndGet())
            .descripcionOpcional(UUID.randomUUID().toString());
    }
}
