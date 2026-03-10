package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.DetallePedido;
import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.domain.Producto;
import com.mycompany.myapp.domain.VarianteProducto;
import com.mycompany.myapp.service.dto.DetallePedidoDTO;
import com.mycompany.myapp.service.dto.PedidoDTO;
import com.mycompany.myapp.service.dto.ProductoDTO;
import com.mycompany.myapp.service.dto.VarianteProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DetallePedido} and its DTO {@link DetallePedidoDTO}.
 */
@Mapper(componentModel = "spring")
public interface DetallePedidoMapper extends EntityMapper<DetallePedidoDTO, DetallePedido> {
    @Mapping(target = "producto", source = "producto", qualifiedByName = "productoId")
    @Mapping(target = "variante", source = "variante", qualifiedByName = "varianteProductoId")
    @Mapping(target = "pedido", source = "pedido", qualifiedByName = "pedidoId")
    DetallePedidoDTO toDto(DetallePedido s);

    @Named("productoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProductoDTO toDtoProductoId(Producto producto);

    @Named("varianteProductoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    VarianteProductoDTO toDtoVarianteProductoId(VarianteProducto varianteProducto);

    @Named("pedidoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PedidoDTO toDtoPedidoId(Pedido pedido);
}
