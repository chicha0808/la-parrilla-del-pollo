package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.DetallePedidoAsserts.*;
import static com.mycompany.myapp.domain.DetallePedidoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DetallePedidoMapperTest {

    private DetallePedidoMapper detallePedidoMapper;

    @BeforeEach
    void setUp() {
        detallePedidoMapper = new DetallePedidoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDetallePedidoSample1();
        var actual = detallePedidoMapper.toEntity(detallePedidoMapper.toDto(expected));
        assertDetallePedidoAllPropertiesEquals(expected, actual);
    }
}
