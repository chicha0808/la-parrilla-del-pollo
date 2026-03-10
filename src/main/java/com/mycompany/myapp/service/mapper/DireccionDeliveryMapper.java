package com.mycompany.myapp.service.mapper;

import com.mycompany.myapp.domain.DireccionDelivery;
import com.mycompany.myapp.service.dto.DireccionDeliveryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DireccionDelivery} and its DTO {@link DireccionDeliveryDTO}.
 */
@Mapper(componentModel = "spring")
public interface DireccionDeliveryMapper extends EntityMapper<DireccionDeliveryDTO, DireccionDelivery> {}
