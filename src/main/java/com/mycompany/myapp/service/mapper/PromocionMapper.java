package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.domain.Promocion;
import com.mycompany.myapp.service.dto.PedidoDTO;
import com.mycompany.myapp.service.dto.PromocionDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Promocion} and its DTO {@link PromocionDTO}.
 */
@Mapper(componentModel = "spring")
public interface PromocionMapper extends EntityMapper<PromocionDTO, Promocion> {
    @Mapping(target = "pedidos", source = "pedidos", qualifiedByName = "pedidoIdSet")
    PromocionDTO toDto(Promocion s);

    @Mapping(target = "pedidos", ignore = true)
    @Mapping(target = "removePedidos", ignore = true)
    Promocion toEntity(PromocionDTO promocionDTO);

    @Named("pedidoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PedidoDTO toDtoPedidoId(Pedido pedido);

    @Named("pedidoIdSet")
    default Set<PedidoDTO> toDtoPedidoIdSet(Set<Pedido> pedido) {
        return pedido.stream().map(this::toDtoPedidoId).collect(Collectors.toSet());
    }
}
