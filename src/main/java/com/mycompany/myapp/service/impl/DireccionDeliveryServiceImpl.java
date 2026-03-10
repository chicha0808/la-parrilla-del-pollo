package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.DireccionDelivery;
import com.mycompany.myapp.repository.DireccionDeliveryRepository;
import com.mycompany.myapp.service.DireccionDeliveryService;
import com.mycompany.myapp.service.dto.DireccionDeliveryDTO;
import com.mycompany.myapp.service.mapper.DireccionDeliveryMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.DireccionDelivery}.
 */
@Service
@Transactional
public class DireccionDeliveryServiceImpl implements DireccionDeliveryService {

    private static final Logger LOG = LoggerFactory.getLogger(DireccionDeliveryServiceImpl.class);

    private final DireccionDeliveryRepository direccionDeliveryRepository;

    private final DireccionDeliveryMapper direccionDeliveryMapper;

    public DireccionDeliveryServiceImpl(
        DireccionDeliveryRepository direccionDeliveryRepository,
        DireccionDeliveryMapper direccionDeliveryMapper
    ) {
        this.direccionDeliveryRepository = direccionDeliveryRepository;
        this.direccionDeliveryMapper = direccionDeliveryMapper;
    }

    @Override
    public DireccionDeliveryDTO save(DireccionDeliveryDTO direccionDeliveryDTO) {
        LOG.debug("Request to save DireccionDelivery : {}", direccionDeliveryDTO);
        DireccionDelivery direccionDelivery = direccionDeliveryMapper.toEntity(direccionDeliveryDTO);
        direccionDelivery = direccionDeliveryRepository.save(direccionDelivery);
        return direccionDeliveryMapper.toDto(direccionDelivery);
    }

    @Override
    public DireccionDeliveryDTO update(DireccionDeliveryDTO direccionDeliveryDTO) {
        LOG.debug("Request to update DireccionDelivery : {}", direccionDeliveryDTO);
        DireccionDelivery direccionDelivery = direccionDeliveryMapper.toEntity(direccionDeliveryDTO);
        direccionDelivery = direccionDeliveryRepository.save(direccionDelivery);
        return direccionDeliveryMapper.toDto(direccionDelivery);
    }

    @Override
    public Optional<DireccionDeliveryDTO> partialUpdate(DireccionDeliveryDTO direccionDeliveryDTO) {
        LOG.debug("Request to partially update DireccionDelivery : {}", direccionDeliveryDTO);

        return direccionDeliveryRepository
            .findById(direccionDeliveryDTO.getId())
            .map(existingDireccionDelivery -> {
                direccionDeliveryMapper.partialUpdate(existingDireccionDelivery, direccionDeliveryDTO);

                return existingDireccionDelivery;
            })
            .map(direccionDeliveryRepository::save)
            .map(direccionDeliveryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DireccionDeliveryDTO> findAll() {
        LOG.debug("Request to get all DireccionDeliveries");
        return direccionDeliveryRepository
            .findAll()
            .stream()
            .map(direccionDeliveryMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the direccionDeliveries where Pedido is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<DireccionDeliveryDTO> findAllWherePedidoIsNull() {
        LOG.debug("Request to get all direccionDeliveries where Pedido is null");
        return StreamSupport.stream(direccionDeliveryRepository.findAll().spliterator(), false)
            .filter(direccionDelivery -> direccionDelivery.getPedido() == null)
            .map(direccionDeliveryMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DireccionDeliveryDTO> findOne(Long id) {
        LOG.debug("Request to get DireccionDelivery : {}", id);
        return direccionDeliveryRepository.findById(id).map(direccionDeliveryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DireccionDelivery : {}", id);
        direccionDeliveryRepository.deleteById(id);
    }
}
