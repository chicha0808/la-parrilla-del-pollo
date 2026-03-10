package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.TurnoCaja;
import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.service.dto.TurnoCajaDTO;
import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TurnoCaja} and its DTO {@link TurnoCajaDTO}.
 */
@Mapper(componentModel = "spring")
public interface TurnoCajaMapper extends EntityMapper<TurnoCajaDTO, TurnoCaja> {
    @Mapping(target = "cajero", source = "cajero", qualifiedByName = "usuarioSistemaId")
    TurnoCajaDTO toDto(TurnoCaja s);

    @Named("usuarioSistemaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    UsuarioSistemaDTO toDtoUsuarioSistemaId(UsuarioSistema usuarioSistema);
}
