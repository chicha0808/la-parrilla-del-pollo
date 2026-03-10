package com.mycompany.myapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class UsuarioSistemaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static UsuarioSistema getUsuarioSistemaSample1() {
        return new UsuarioSistema()
            .id(1L)
            .nombreUsuario("nombreUsuario1")
            .contrasena("contrasena1")
            .creadoPor("creadoPor1")
            .actualizadoPor("actualizadoPor1");
    }

    public static UsuarioSistema getUsuarioSistemaSample2() {
        return new UsuarioSistema()
            .id(2L)
            .nombreUsuario("nombreUsuario2")
            .contrasena("contrasena2")
            .creadoPor("creadoPor2")
            .actualizadoPor("actualizadoPor2");
    }

    public static UsuarioSistema getUsuarioSistemaRandomSampleGenerator() {
        return new UsuarioSistema()
            .id(longCount.incrementAndGet())
            .nombreUsuario(UUID.randomUUID().toString())
            .contrasena(UUID.randomUUID().toString())
            .creadoPor(UUID.randomUUID().toString())
            .actualizadoPor(UUID.randomUUID().toString());
    }
}
