package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Comprobante;
import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.service.dto.ComprobanteDTO;
import com.mycompany.myapp.service.dto.PedidoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Comprobante} and its DTO {@link ComprobanteDTO}.
 */
@Mapper(componentModel = "spring")
public interface ComprobanteMapper extends EntityMapper<ComprobanteDTO, Comprobante> {
    @Mapping(target = "pedido", source = "pedido", qualifiedByName = "pedidoId")
    ComprobanteDTO toDto(Comprobante s);

    @Named("pedidoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PedidoDTO toDtoPedidoId(Pedido pedido);
}
