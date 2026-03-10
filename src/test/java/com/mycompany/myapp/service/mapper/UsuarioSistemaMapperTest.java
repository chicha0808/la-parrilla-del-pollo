package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.UsuarioSistemaAsserts.*;
import static com.mycompany.myapp.domain.UsuarioSistemaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioSistemaMapperTest {

    private UsuarioSistemaMapper usuarioSistemaMapper;

    @BeforeEach
    void setUp() {
        usuarioSistemaMapper = new UsuarioSistemaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getUsuarioSistemaSample1();
        var actual = usuarioSistemaMapper.toEntity(usuarioSistemaMapper.toDto(expected));
        assertUsuarioSistemaAllPropertiesEquals(expected, actual);
    }
}
