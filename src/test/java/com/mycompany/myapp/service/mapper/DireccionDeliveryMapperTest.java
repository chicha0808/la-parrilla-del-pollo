package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.DireccionDeliveryAsserts.*;
import static com.mycompany.myapp.domain.DireccionDeliveryTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DireccionDeliveryMapperTest {

    private DireccionDeliveryMapper direccionDeliveryMapper;

    @BeforeEach
    void setUp() {
        direccionDeliveryMapper = new DireccionDeliveryMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDireccionDeliverySample1();
        var actual = direccionDeliveryMapper.toEntity(direccionDeliveryMapper.toDto(expected));
        assertDireccionDeliveryAllPropertiesEquals(expected, actual);
    }
}
