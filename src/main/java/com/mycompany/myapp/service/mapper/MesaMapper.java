package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.Ambiente;
import com.mycompany.myapp.domain.Mesa;
import com.mycompany.myapp.service.dto.AmbienteDTO;
import com.mycompany.myapp.service.dto.MesaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Mesa} and its DTO {@link MesaDTO}.
 */
@Mapper(componentModel = "spring")
public interface MesaMapper extends EntityMapper<MesaDTO, Mesa> {
    @Mapping(target = "ambiente", source = "ambiente", qualifiedByName = "ambienteId")
    MesaDTO toDto(Mesa s);

    @Named("ambienteId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AmbienteDTO toDtoAmbienteId(Ambiente ambiente);
}
