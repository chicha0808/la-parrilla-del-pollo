package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Ambiente;
import com.mycompany.myapp.service.dto.AmbienteDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Ambiente} and its DTO {@link AmbienteDTO}.
 */
@Mapper(componentModel = "spring")
public interface AmbienteMapper extends EntityMapper<AmbienteDTO, Ambiente> {}
