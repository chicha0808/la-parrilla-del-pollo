package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.MovimientoCaja;
import com.mycompany.myapp.domain.TurnoCaja;
import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.service.dto.MovimientoCajaDTO;
import com.mycompany.myapp.service.dto.TurnoCajaDTO;
import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MovimientoCaja} and its DTO {@link MovimientoCajaDTO}.
 */
@Mapper(componentModel = "spring")
public interface MovimientoCajaMapper extends EntityMapper<MovimientoCajaDTO, MovimientoCaja> {
    @Mapping(target = "cajero", source = "cajero", qualifiedByName = "usuarioSistemaId")
    @Mapping(target = "turnoCaja", source = "turnoCaja", qualifiedByName = "turnoCajaId")
    MovimientoCajaDTO toDto(MovimientoCaja s);

    @Named("usuarioSistemaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    UsuarioSistemaDTO toDtoUsuarioSistemaId(UsuarioSistema usuarioSistema);

    @Named("turnoCajaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    TurnoCajaDTO toDtoTurnoCajaId(TurnoCaja turnoCaja);
}
