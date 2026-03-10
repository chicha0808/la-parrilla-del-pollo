package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Cliente;
import com.mycompany.myapp.domain.DireccionDelivery;
import com.mycompany.myapp.domain.Mesa;
import com.mycompany.myapp.domain.Pedido;
import com.mycompany.myapp.domain.Promocion;
import com.mycompany.myapp.domain.TurnoCaja;
import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.service.dto.ClienteDTO;
import com.mycompany.myapp.service.dto.DireccionDeliveryDTO;
import com.mycompany.myapp.service.dto.MesaDTO;
import com.mycompany.myapp.service.dto.PedidoDTO;
import com.mycompany.myapp.service.dto.PromocionDTO;
import com.mycompany.myapp.service.dto.TurnoCajaDTO;
import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Pedido} and its DTO {@link PedidoDTO}.
 */
@Mapper(componentModel = "spring")
public interface PedidoMapper extends EntityMapper<PedidoDTO, Pedido> {
    @Mapping(target = "direccionDelivery", source = "direccionDelivery", qualifiedByName = "direccionDeliveryId")
    @Mapping(target = "cajero", source = "cajero", qualifiedByName = "usuarioSistemaId")
    @Mapping(target = "mesa", source = "mesa", qualifiedByName = "mesaId")
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteId")
    @Mapping(target = "turnoCaja", source = "turnoCaja", qualifiedByName = "turnoCajaId")
    @Mapping(target = "promociones", source = "promociones", qualifiedByName = "promocionIdSet")
    PedidoDTO toDto(Pedido s);

    @Mapping(target = "removePromociones", ignore = true)
    Pedido toEntity(PedidoDTO pedidoDTO);

    @Named("direccionDeliveryId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    DireccionDeliveryDTO toDtoDireccionDeliveryId(DireccionDelivery direccionDelivery);

    @Named("usuarioSistemaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    UsuarioSistemaDTO toDtoUsuarioSistemaId(UsuarioSistema usuarioSistema);

    @Named("mesaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MesaDTO toDtoMesaId(Mesa mesa);

    @Named("clienteId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ClienteDTO toDtoClienteId(Cliente cliente);

    @Named("turnoCajaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TurnoCajaDTO toDtoTurnoCajaId(TurnoCaja turnoCaja);

    @Named("promocionId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    PromocionDTO toDtoPromocionId(Promocion promocion);

    @Named("promocionIdSet")
    default Set<PromocionDTO> toDtoPromocionIdSet(Set<Promocion> promocion) {
        return promocion.stream().map(this::toDtoPromocionId).collect(Collectors.toSet());
    }
}
