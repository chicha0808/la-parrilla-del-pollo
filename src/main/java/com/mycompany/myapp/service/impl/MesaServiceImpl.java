package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.Mesa;
import com.mycompany.myapp.repository.MesaRepository;
import com.mycompany.myapp.service.MesaService;
import com.mycompany.myapp.service.dto.MesaDTO;
import com.mycompany.myapp.service.mapper.MesaMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.Mesa}.
 */
@Service
@Transactional
public class MesaServiceImpl implements MesaService {

    private static final Logger LOG = LoggerFactory.getLogger(MesaServiceImpl.class);

    private final MesaRepository mesaRepository;

    private final MesaMapper mesaMapper;

    public MesaServiceImpl(MesaRepository mesaRepository, MesaMapper mesaMapper) {
        this.mesaRepository = mesaRepository;
        this.mesaMapper = mesaMapper;
    }

    @Override
    public MesaDTO save(MesaDTO mesaDTO) {
        LOG.debug("Request to save Mesa : {}", mesaDTO);
        Mesa mesa = mesaMapper.toEntity(mesaDTO);
        mesa = mesaRepository.save(mesa);
        return mesaMapper.toDto(mesa);
    }

    @Override
    public MesaDTO update(MesaDTO mesaDTO) {
        LOG.debug("Request to update Mesa : {}", mesaDTO);
        Mesa mesa = mesaMapper.toEntity(mesaDTO);
        mesa = mesaRepository.save(mesa);
        return mesaMapper.toDto(mesa);
    }

    @Override
    public Optional<MesaDTO> partialUpdate(MesaDTO mesaDTO) {
        LOG.debug("Request to partially update Mesa : {}", mesaDTO);

        return mesaRepository
            .findById(mesaDTO.getId())
            .map(existingMesa -> {
                mesaMapper.partialUpdate(existingMesa, mesaDTO);

                return existingMesa;
            })
            .map(mesaRepository::save)
            .map(mesaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MesaDTO> findAll() {
        LOG.debug("Request to get all Mesas");
        return mesaRepository.findAll().stream().map(mesaMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MesaDTO> findOne(Long id) {
        LOG.debug("Request to get Mesa : {}", id);
        return mesaRepository.findById(id).map(mesaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Mesa : {}", id);
        mesaRepository.deleteById(id);
    }
}
