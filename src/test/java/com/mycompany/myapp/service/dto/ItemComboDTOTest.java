package com.mycompany.myapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.mycompany.myapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ItemComboDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ItemComboDTO.class);
        ItemComboDTO itemComboDTO1 = new ItemComboDTO();
        itemComboDTO1.setId(1L);
        ItemComboDTO itemComboDTO2 = new ItemComboDTO();
        assertThat(itemComboDTO1).isNotEqualTo(itemComboDTO2);
        itemComboDTO2.setId(itemComboDTO1.getId());
        assertThat(itemComboDTO1).isEqualTo(itemComboDTO2);
        itemComboDTO2.setId(2L);
        assertThat(itemComboDTO1).isNotEqualTo(itemComboDTO2);
        itemComboDTO1.setId(null);
        assertThat(itemComboDTO1).isNotEqualTo(itemComboDTO2);
    }
}
