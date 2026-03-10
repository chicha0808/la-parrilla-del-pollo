package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.ItemCombo;
import com.mycompany.myapp.domain.Producto;
import com.mycompany.myapp.service.dto.ItemComboDTO;
import com.mycompany.myapp.service.dto.ProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ItemCombo} and its DTO {@link ItemComboDTO}.
 */
@Mapper(componentModel = "spring")
public interface ItemComboMapper extends EntityMapper<ItemComboDTO, ItemCombo> {
    @Mapping(target = "productoHijo", source = "productoHijo", qualifiedByName = "productoId")
    @Mapping(target = "productoPadre", source = "productoPadre", qualifiedByName = "productoId")
    ItemComboDTO toDto(ItemCombo s);

    @Named("productoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProductoDTO toDtoProductoId(Producto producto);
}
