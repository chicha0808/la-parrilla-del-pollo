package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.AmbienteAsserts.*;
import static com.mycompany.myapp.domain.AmbienteTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AmbienteMapperTest {

    private AmbienteMapper ambienteMapper;

    @BeforeEach
    void setUp() {
        ambienteMapper = new AmbienteMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAmbienteSample1();
        var actual = ambienteMapper.toEntity(ambienteMapper.toDto(expected));
        assertAmbienteAllPropertiesEquals(expected, actual);
    }
}
