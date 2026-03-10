package com.mycompany.myapp.service.impl;

import com.mycompany.myapp.domain.Ambiente;
import com.mycompany.myapp.repository.AmbienteRepository;
import com.mycompany.myapp.service.AmbienteService;
import com.mycompany.myapp.service.dto.AmbienteDTO;
import com.mycompany.myapp.service.mapper.AmbienteMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.mycompany.myapp.domain.Ambiente}.
 */
@Service
@Transactional
public class AmbienteServiceImpl implements AmbienteService {

    private static final Logger LOG = LoggerFactory.getLogger(AmbienteServiceImpl.class);

    private final AmbienteRepository ambienteRepository;

    private final AmbienteMapper ambienteMapper;

    public AmbienteServiceImpl(AmbienteRepository ambienteRepository, AmbienteMapper ambienteMapper) {
        this.ambienteRepository = ambienteRepository;
        this.ambienteMapper = ambienteMapper;
    }

    @Override
    public AmbienteDTO save(AmbienteDTO ambienteDTO) {
        LOG.debug("Request to save Ambiente : {}", ambienteDTO);
        Ambiente ambiente = ambienteMapper.toEntity(ambienteDTO);
        ambiente = ambienteRepository.save(ambiente);
        return ambienteMapper.toDto(ambiente);
    }

    @Override
    public AmbienteDTO update(AmbienteDTO ambienteDTO) {
        LOG.debug("Request to update Ambiente : {}", ambienteDTO);
        Ambiente ambiente = ambienteMapper.toEntity(ambienteDTO);
        ambiente = ambienteRepository.save(ambiente);
        return ambienteMapper.toDto(ambiente);
    }

    @Override
    public Optional<AmbienteDTO> partialUpdate(AmbienteDTO ambienteDTO) {
        LOG.debug("Request to partially update Ambiente : {}", ambienteDTO);

        return ambienteRepository
            .findById(ambienteDTO.getId())
            .map(existingAmbiente -> {
                ambienteMapper.partialUpdate(existingAmbiente, ambienteDTO);

                return existingAmbiente;
            })
            .map(ambienteRepository::save)
            .map(ambienteMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AmbienteDTO> findAll() {
        LOG.debug("Request to get all Ambientes");
        return ambienteRepository.findAll().stream().map(ambienteMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AmbienteDTO> findOne(Long id) {
        LOG.debug("Request to get Ambiente : {}", id);
        return ambienteRepository.findById(id).map(ambienteMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Ambiente : {}", id);
        ambienteRepository.deleteById(id);
    }
}
