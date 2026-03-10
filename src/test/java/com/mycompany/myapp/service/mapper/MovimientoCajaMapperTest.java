package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.MovimientoCajaAsserts.*;
import static com.mycompany.myapp.domain.MovimientoCajaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MovimientoCajaMapperTest {

    private MovimientoCajaMapper movimientoCajaMapper;

    @BeforeEach
    void setUp() {
        movimientoCajaMapper = new MovimientoCajaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMovimientoCajaSample1();
        var actual = movimientoCajaMapper.toEntity(movimientoCajaMapper.toDto(expected));
        assertMovimientoCajaAllPropertiesEquals(expected, actual);
    }
}
