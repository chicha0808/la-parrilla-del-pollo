package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.TurnoCajaAsserts.*;
import static com.mycompany.myapp.domain.TurnoCajaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TurnoCajaMapperTest {

    private TurnoCajaMapper turnoCajaMapper;

    @BeforeEach
    void setUp() {
        turnoCajaMapper = new TurnoCajaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTurnoCajaSample1();
        var actual = turnoCajaMapper.toEntity(turnoCajaMapper.toDto(expected));
        assertTurnoCajaAllPropertiesEquals(expected, actual);
    }
}
