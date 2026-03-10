package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Producto;
import com.mycompany.myapp.domain.VarianteProducto;
import com.mycompany.myapp.service.dto.ProductoDTO;
import com.mycompany.myapp.service.dto.VarianteProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link VarianteProducto} and its DTO {@link VarianteProductoDTO}.
 */
@Mapper(componentModel = "spring")
public interface VarianteProductoMapper extends EntityMapper<VarianteProductoDTO, VarianteProducto> {
    @Mapping(target = "producto", source = "producto", qualifiedByName = "productoId")
    VarianteProductoDTO toDto(VarianteProducto s);

    @Named("productoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProductoDTO toDtoProductoId(Producto producto);
}
