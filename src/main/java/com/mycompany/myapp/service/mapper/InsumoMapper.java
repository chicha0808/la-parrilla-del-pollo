package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Insumo;
import com.mycompany.myapp.service.dto.InsumoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Insumo} and its DTO {@link InsumoDTO}.
 */
@Mapper(componentModel = "spring")
public interface InsumoMapper extends EntityMapper<InsumoDTO, Insumo> {}
