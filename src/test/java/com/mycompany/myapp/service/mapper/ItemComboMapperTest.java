package com.mycompany.myapp.service.mapper;

import static com.mycompany.myapp.domain.ItemComboAsserts.*;
import static com.mycompany.myapp.domain.ItemComboTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ItemComboMapperTest {

    private ItemComboMapper itemComboMapper;

    @BeforeEach
    void setUp() {
        itemComboMapper = new ItemComboMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getItemComboSample1();
        var actual = itemComboMapper.toEntity(itemComboMapper.toDto(expected));
        assertItemComboAllPropertiesEquals(expected, actual);
    }
}
