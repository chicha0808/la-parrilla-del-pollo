package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Empleado;
import com.mycompany.myapp.domain.UsuarioSistema;
import com.mycompany.myapp.service.dto.EmpleadoDTO;
import com.mycompany.myapp.service.dto.UsuarioSistemaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UsuarioSistema} and its DTO {@link UsuarioSistemaDTO}.
 */
@Mapper(componentModel = "spring")
public interface UsuarioSistemaMapper extends EntityMapper<UsuarioSistemaDTO, UsuarioSistema> {
    @Mapping(target = "empleado", source = "empleado", qualifiedByName = "empleadoId")
    UsuarioSistemaDTO toDto(UsuarioSistema s);

    @Named("empleadoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    EmpleadoDTO toDtoEmpleadoId(Empleado empleado);
}
