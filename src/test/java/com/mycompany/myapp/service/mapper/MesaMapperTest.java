package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.MesaAsserts.*;
import static com.mycompany.myapp.domain.MesaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MesaMapperTest {

    private MesaMapper mesaMapper;

    @BeforeEach
    void setUp() {
        mesaMapper = new MesaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMesaSample1();
        var actual = mesaMapper.toEntity(mesaMapper.toDto(expected));
        assertMesaAllPropertiesEquals(expected, actual);
    }
}
